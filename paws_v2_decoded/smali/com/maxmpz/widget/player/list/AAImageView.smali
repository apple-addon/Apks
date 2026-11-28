.class public final Lcom/maxmpz/widget/player/list/AAImageView;
.super Landroid/view/View;
.source "_"

# interfaces
.implements Lׅ/fm1;
.implements Lׅ/hm1;
.implements Lׅ/yg0;
.implements Lׅ/t;
.implements Lׅ/vx1;


# static fields
.field public static final e0:I

.field public static final f0:Lׅ/у;


# instance fields
.field public A:Lׅ/ah;

.field public B:Landroid/graphics/Bitmap;

.field public C:I

.field public final D:Landroid/graphics/RectF;

.field public final E:Landroid/graphics/Paint;

.field public F:Lׅ/j;

.field public G:I

.field public H:I

.field public I:J

.field public J:I

.field public K:I

.field public L:Z

.field public M:I

.field public N:Z

.field public O:I

.field public P:I

.field public Q:I

.field public final R:Lׅ/sv1;

.field public S:[F

.field public T:[F

.field public final U:Landroid/graphics/PorterDuff$Mode;

.field public V:I

.field public W:Z

.field public a:Landroid/graphics/Matrix;

.field public a0:Ljava/lang/String;

.field public b:Landroid/graphics/Matrix;

.field public b0:I

.field public final c:Landroid/graphics/Paint;

.field public c0:Z

.field public d:Landroid/graphics/Matrix;

.field public final d0:Lׅ/К;

.field public e:[F

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:Lׅ/ep0;

.field public k:Landroid/graphics/LinearGradient;

.field public l:Z

.field public m:Landroid/graphics/LinearGradient;

.field public n:Landroid/graphics/Paint;

.field public o:I

.field public final p:Landroid/graphics/RectF;

.field public q:Landroid/graphics/ComposeShader;

.field public final r:I

.field public s:Landroid/graphics/PorterDuffColorFilter;

.field public t:I

.field public u:Lׅ/K;

.field public v:I

.field public w:I

.field public x:Lׅ/ah;

.field public y:I

.field public final z:Landroid/graphics/RectF;

.field public final О:Landroid/graphics/RectF;

.field public Р:[I

.field public С:Landroid/graphics/BitmapShader;

.field public о:I

.field public р:Z

.field public final с:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x3

    .line 10
    :goto_0
    sput v0, Lcom/maxmpz/widget/player/list/AAImageView;->e0:I

    .line 11
    .line 12
    new-instance v0, Lׅ/у;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, Lׅ/у;-><init>(I)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/maxmpz/widget/player/list/AAImageView;->f0:Lׅ/у;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/widget/player/list/AAImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/list/AAImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 5

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v0, 0x3

    .line 4
    new-array v1, v0, [I

    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    .line 5
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 6
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->О:Landroid/graphics/RectF;

    .line 7
    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    const/high16 v1, -0x40800000    # -1.0f

    .line 8
    iput v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->h:F

    .line 9
    iput v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->i:F

    .line 10
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->z:Landroid/graphics/RectF;

    .line 11
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->D:Landroid/graphics/RectF;

    .line 12
    new-instance v1, Lׅ/К;

    const/4 v2, 0x0

    invoke-direct {v1, v2, p0}, Lׅ/К;-><init>(ILjava/lang/Object;)V

    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->d0:Lׅ/К;

    .line 13
    sget-object v1, Lׅ/m91;->B:[I

    invoke-virtual {p1, p2, v1, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    .line 15
    sget p4, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->P:I

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p4

    .line 17
    instance-of v1, p4, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    if-nez v1, :cond_0

    .line 18
    const-class p4, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 19
    invoke-static {p1, p4}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    move-result-object p1

    .line 20
    check-cast p1, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    goto :goto_0

    .line 21
    :cond_0
    move-object p1, p4

    check-cast p1, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 22
    :goto_0
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 23
    iget-object p1, p1, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 24
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->R:Lׅ/sv1;

    .line 25
    iget-object p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    const/4 v1, 0x4

    invoke-static {p2, v1, p1, p3, v2}, Lcom/maxmpz/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/sv1;Landroid/util/DisplayMetrics;I)I

    move-result v1

    aput v1, p4, v2

    iput v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 26
    iget-object p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    const/4 v1, 0x5

    invoke-static {p2, v1, p1, p3, v2}, Lcom/maxmpz/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/sv1;Landroid/util/DisplayMetrics;I)I

    move-result v1

    const/4 v3, 0x1

    aput v1, p4, v3

    .line 27
    iget-object p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    const/4 v1, 0x6

    invoke-static {p2, v1, p1, p3, v2}, Lcom/maxmpz/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/sv1;Landroid/util/DisplayMetrics;I)I

    move-result p1

    const/4 p3, 0x2

    aput p1, p4, p3

    const/4 p1, 0x7

    .line 28
    invoke-virtual {p2, p1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->L:Z

    .line 29
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 30
    sget-object p4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 31
    invoke-virtual {p1, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 32
    invoke-virtual {p1, v3}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    const p4, 0x7fffffff

    .line 33
    invoke-virtual {p2, p3, p4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 34
    invoke-virtual {p2, v0, p4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    const/4 p3, -0x1

    .line 35
    invoke-virtual {p2, v3, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p3

    const/16 p4, 0x8

    packed-switch p3, :pswitch_data_0

    .line 36
    :pswitch_0
    sget-object p3, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    goto :goto_1

    .line 37
    :pswitch_1
    invoke-virtual {p0, p4}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    goto :goto_1

    .line 38
    :pswitch_2
    sget-object p3, Landroid/widget/ImageView$ScaleType;->CENTER_INSIDE:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    goto :goto_1

    .line 39
    :pswitch_3
    sget-object p3, Landroid/widget/ImageView$ScaleType;->CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    goto :goto_1

    .line 40
    :pswitch_4
    sget-object p3, Landroid/widget/ImageView$ScaleType;->FIT_END:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    goto :goto_1

    .line 41
    :pswitch_5
    sget-object p3, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    goto :goto_1

    .line 42
    :pswitch_6
    sget-object p3, Landroid/widget/ImageView$ScaleType;->FIT_START:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    goto :goto_1

    .line 43
    :pswitch_7
    sget-object p3, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    goto :goto_1

    .line 44
    :pswitch_8
    sget-object p3, Landroid/widget/ImageView$ScaleType;->MATRIX:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->y(I)V

    .line 45
    :goto_1
    invoke-virtual {p2, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_2

    .line 46
    invoke-virtual {p2, v2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    .line 47
    instance-of v0, p3, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v0, :cond_2

    .line 48
    check-cast p3, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p3}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object p3

    if-eqz p3, :cond_2

    .line 49
    new-instance v0, Lׅ/zg;

    const-string v1, ""

    const/4 v4, 0x0

    .line 50
    invoke-direct {v0, v4, v3, v1}, Lׅ/ah;-><init>(Lׅ/i;ZLjava/lang/String;)V

    .line 51
    iput-object p3, v0, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 52
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    if-ne v1, v0, :cond_1

    goto :goto_2

    .line 53
    :cond_1
    invoke-virtual {p0, p3, v0, v2}, Lcom/maxmpz/widget/player/list/AAImageView;->x(Landroid/graphics/Bitmap;Lׅ/ah;I)Z

    :cond_2
    :goto_2
    const/16 p3, 0xa

    .line 54
    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p3

    iput p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 55
    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p3

    sget-object p4, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-static {p3, p4}, Lcom/maxmpz/utils/AUtils;->r(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object p3

    iput-object p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->U:Landroid/graphics/PorterDuff$Mode;

    const/16 p4, 0x9

    .line 56
    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->r:I

    .line 57
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 58
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    if-eqz p2, :cond_3

    .line 59
    new-instance p2, Landroid/graphics/PorterDuffColorFilter;

    iget p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    invoke-direct {p2, p4, p3}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 60
    :cond_3
    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2, p1}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    iput-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->E:Landroid/graphics/Paint;

    .line 61
    invoke-virtual {p0, v3}, Landroid/view/View;->setWillNotCacheDrawing(Z)V

    .line 62
    sget-object p1, Lcom/maxmpz/widget/player/list/AAImageView;->f0:Lׅ/у;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static A(Z)Landroid/graphics/LinearGradient;
    .locals 9

    .line 1
    const/16 v0, 0x11

    .line 2
    .line 3
    new-array v6, v0, [I

    .line 4
    .line 5
    new-array v7, v0, [F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    int-to-float v3, v2

    .line 12
    const/high16 v4, 0x41800000    # 16.0f

    .line 13
    .line 14
    div-float/2addr v3, v4

    .line 15
    mul-float v4, v3, v3

    .line 16
    .line 17
    const/high16 v5, 0x40000000    # 2.0f

    .line 18
    .line 19
    mul-float v5, v5, v3

    .line 20
    .line 21
    const/high16 v8, 0x40400000    # 3.0f

    .line 22
    .line 23
    sub-float/2addr v8, v5

    .line 24
    mul-float v8, v8, v4

    .line 25
    .line 26
    aput v3, v7, v2

    .line 27
    .line 28
    const/high16 v3, 0x437f0000    # 255.0f

    .line 29
    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    mul-float v8, v8, v3

    .line 33
    .line 34
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-static {v3, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    const/high16 v4, 0x3f800000    # 1.0f

    .line 44
    .line 45
    sub-float/2addr v4, v8

    .line 46
    mul-float v4, v4, v3

    .line 47
    .line 48
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    const/16 v4, 0xff

    .line 53
    .line 54
    invoke-static {v3, v4, v4, v4}, Landroid/graphics/Color;->argb(IIII)I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    :goto_1
    aput v3, v6, v2

    .line 59
    .line 60
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    new-instance v1, Landroid/graphics/LinearGradient;

    .line 64
    .line 65
    const/high16 v5, 0x3f800000    # 1.0f

    .line 66
    .line 67
    sget-object v8, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    const/4 v3, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    invoke-direct/range {v1 .. v8}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 73
    .line 74
    .line 75
    return-object v1
.end method

.method public static H(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;FFIZ)V
    .locals 4

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    packed-switch p5, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    :pswitch_0
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 8
    .line 9
    const/high16 p6, 0x41800000    # 16.0f

    .line 10
    .line 11
    add-float/2addr p6, p5

    .line 12
    iget v2, p1, Landroid/graphics/RectF;->bottom:F

    .line 13
    .line 14
    cmpl-float p6, p6, v2

    .line 15
    .line 16
    if-ltz p6, :cond_1

    .line 17
    .line 18
    div-float/2addr p3, p5

    .line 19
    mul-float v2, v2, p3

    .line 20
    .line 21
    cmpl-float p1, v2, p4

    .line 22
    .line 23
    if-lez p1, :cond_0

    .line 24
    .line 25
    move p1, p4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move p1, v2

    .line 28
    :goto_0
    mul-float p5, p5, p3

    .line 29
    .line 30
    sub-float p6, p4, p1

    .line 31
    .line 32
    mul-float p6, p6, v0

    .line 33
    .line 34
    add-float/2addr p5, v1

    .line 35
    add-float/2addr p1, p6

    .line 36
    invoke-virtual {p0, v1, p6, p5, p1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, p3, p3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 40
    .line 41
    .line 42
    sub-float/2addr p4, v2

    .line 43
    mul-float p4, p4, v0

    .line 44
    .line 45
    invoke-virtual {p2, v1, p4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    invoke-virtual {p0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 50
    .line 51
    .line 52
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->CENTER:Landroid/graphics/Matrix$ScaleToFit;

    .line 53
    .line 54
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 61
    .line 62
    .line 63
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 64
    .line 65
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_1
    const/4 p6, 0x0

    .line 70
    goto :goto_2

    .line 71
    :pswitch_2
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 72
    .line 73
    cmpg-float p6, p5, p3

    .line 74
    .line 75
    if-gtz p6, :cond_2

    .line 76
    .line 77
    iget p6, p1, Landroid/graphics/RectF;->bottom:F

    .line 78
    .line 79
    cmpg-float p6, p6, p4

    .line 80
    .line 81
    if-gtz p6, :cond_2

    .line 82
    .line 83
    const/high16 p5, 0x3f800000    # 1.0f

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    div-float p5, p3, p5

    .line 87
    .line 88
    iget p6, p1, Landroid/graphics/RectF;->bottom:F

    .line 89
    .line 90
    div-float p6, p4, p6

    .line 91
    .line 92
    invoke-static {p5, p6}, Ljava/lang/Math;->min(FF)F

    .line 93
    .line 94
    .line 95
    move-result p5

    .line 96
    :goto_1
    iget p6, p1, Landroid/graphics/RectF;->right:F

    .line 97
    .line 98
    mul-float p6, p6, p5

    .line 99
    .line 100
    sub-float/2addr p3, p6

    .line 101
    mul-float p3, p3, v0

    .line 102
    .line 103
    add-float/2addr p3, v0

    .line 104
    float-to-int p3, p3

    .line 105
    int-to-float p3, p3

    .line 106
    iget p6, p1, Landroid/graphics/RectF;->bottom:F

    .line 107
    .line 108
    mul-float p6, p6, p5

    .line 109
    .line 110
    sub-float/2addr p4, p6

    .line 111
    mul-float p4, p4, v0

    .line 112
    .line 113
    add-float/2addr p4, v0

    .line 114
    float-to-int p4, p4

    .line 115
    int-to-float p4, p4

    .line 116
    invoke-virtual {p2, p5, p5}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 126
    .line 127
    .line 128
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 129
    .line 130
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :goto_2
    :pswitch_3
    if-eqz p6, :cond_4

    .line 135
    .line 136
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 137
    .line 138
    div-float/2addr p3, p5

    .line 139
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 140
    .line 141
    mul-float p1, p1, p3

    .line 142
    .line 143
    cmpl-float p6, p1, p4

    .line 144
    .line 145
    if-lez p6, :cond_3

    .line 146
    .line 147
    move p6, p4

    .line 148
    goto :goto_3

    .line 149
    :cond_3
    move p6, p1

    .line 150
    :goto_3
    mul-float p5, p5, p3

    .line 151
    .line 152
    const/4 v2, 0x0

    .line 153
    goto :goto_6

    .line 154
    :cond_4
    iget p5, p1, Landroid/graphics/RectF;->bottom:F

    .line 155
    .line 156
    iget p1, p1, Landroid/graphics/RectF;->right:F

    .line 157
    .line 158
    cmpl-float p6, p5, p1

    .line 159
    .line 160
    if-ltz p6, :cond_6

    .line 161
    .line 162
    div-float p6, p3, p1

    .line 163
    .line 164
    mul-float p5, p5, p6

    .line 165
    .line 166
    mul-float p1, p1, p6

    .line 167
    .line 168
    cmpl-float v1, p5, p4

    .line 169
    .line 170
    if-lez v1, :cond_5

    .line 171
    .line 172
    move v1, p1

    .line 173
    move v2, p4

    .line 174
    goto :goto_5

    .line 175
    :cond_5
    move v1, p1

    .line 176
    :goto_4
    move v2, p5

    .line 177
    goto :goto_5

    .line 178
    :cond_6
    div-float p6, p4, p5

    .line 179
    .line 180
    mul-float p5, p5, p6

    .line 181
    .line 182
    mul-float p1, p1, p6

    .line 183
    .line 184
    cmpl-float v1, p1, p3

    .line 185
    .line 186
    if-lez v1, :cond_5

    .line 187
    .line 188
    move v1, p3

    .line 189
    goto :goto_4

    .line 190
    :goto_5
    sub-float v3, p3, v1

    .line 191
    .line 192
    mul-float v3, v3, v0

    .line 193
    .line 194
    sub-float/2addr p3, p1

    .line 195
    mul-float p1, p3, v0

    .line 196
    .line 197
    move p3, p6

    .line 198
    move p6, v2

    .line 199
    move v2, p1

    .line 200
    move p1, p5

    .line 201
    move p5, v1

    .line 202
    move v1, v3

    .line 203
    :goto_6
    sub-float v3, p4, p6

    .line 204
    .line 205
    mul-float v3, v3, v0

    .line 206
    .line 207
    add-float/2addr p5, v1

    .line 208
    add-float/2addr p6, v3

    .line 209
    invoke-virtual {p0, v1, v3, p5, p6}, Landroid/graphics/RectF;->set(FFFF)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p2, p3, p3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 213
    .line 214
    .line 215
    sub-float/2addr p4, p1

    .line 216
    mul-float p4, p4, v0

    .line 217
    .line 218
    invoke-virtual {p2, v2, p4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :pswitch_4
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 223
    .line 224
    .line 225
    iget p5, p1, Landroid/graphics/RectF;->right:F

    .line 226
    .line 227
    sub-float/2addr p3, p5

    .line 228
    mul-float p3, p3, v0

    .line 229
    .line 230
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 231
    .line 232
    sub-float/2addr p4, p1

    .line 233
    mul-float p4, p4, v0

    .line 234
    .line 235
    invoke-virtual {p0, p3, p4}, Landroid/graphics/RectF;->offsetTo(FF)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :pswitch_5
    invoke-virtual {p0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 243
    .line 244
    .line 245
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->END:Landroid/graphics/Matrix$ScaleToFit;

    .line 246
    .line 247
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 254
    .line 255
    .line 256
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 257
    .line 258
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :pswitch_6
    invoke-virtual {p0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 263
    .line 264
    .line 265
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->START:Landroid/graphics/Matrix$ScaleToFit;

    .line 266
    .line 267
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p2, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 274
    .line 275
    .line 276
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 277
    .line 278
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    :pswitch_7
    invoke-virtual {p0, v1, v1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 283
    .line 284
    .line 285
    sget-object p3, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 286
    .line 287
    invoke-virtual {p2, p1, p0, p3}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static х(Landroid/content/res/TypedArray;ILׅ/sv1;Landroid/util/DisplayMetrics;I)I
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, -0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    sget-object v0, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 12
    .line 13
    iget-object v1, p2, Lׅ/sv1;->A:Landroid/content/res/Resources$Theme;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget p0, p0, Landroid/util/TypedValue;->data:I

    .line 20
    .line 21
    invoke-virtual {v1, p0, v0, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_5

    .line 26
    .line 27
    iget p0, v0, Landroid/util/TypedValue;->data:I

    .line 28
    .line 29
    if-eqz p0, :cond_5

    .line 30
    .line 31
    int-to-float p1, p4

    .line 32
    invoke-virtual {p2, p0, p1}, Lׅ/sv1;->B(IF)F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    cmpg-float p1, p0, v3

    .line 37
    .line 38
    if-gez p1, :cond_0

    .line 39
    .line 40
    return v2

    .line 41
    :cond_0
    iget p1, p3, Landroid/util/DisplayMetrics;->density:F

    .line 42
    .line 43
    mul-float p0, p0, p1

    .line 44
    .line 45
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_1
    const/4 v1, 0x1

    .line 51
    if-eq v0, v1, :cond_3

    .line 52
    .line 53
    const/16 v1, 0x12

    .line 54
    .line 55
    if-ne v0, v1, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    if-eqz v0, :cond_5

    .line 59
    .line 60
    invoke-virtual {p0, p1, p4}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    return p0

    .line 65
    :cond_3
    :goto_0
    invoke-virtual {p0, p1, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_5

    .line 70
    .line 71
    int-to-float p1, p4

    .line 72
    invoke-virtual {p2, p0, p1}, Lׅ/sv1;->B(IF)F

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    cmpg-float p1, p0, v3

    .line 77
    .line 78
    if-gez p1, :cond_4

    .line 79
    .line 80
    return v2

    .line 81
    :cond_4
    iget p1, p3, Landroid/util/DisplayMetrics;->density:F

    .line 82
    .line 83
    mul-float p0, p0, p1

    .line 84
    .line 85
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    return p0

    .line 90
    :cond_5
    return p4
.end method


# virtual methods
.method public final B()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->I:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final C()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->J:I

    .line 3
    .line 4
    return-void
.end method

.method public final F0(Landroid/graphics/Bitmap;IZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->J:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-eqz p2, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    instance-of p2, p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 19
    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object p1, v1

    .line 30
    :goto_0
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->H:I

    .line 31
    .line 32
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    .line 33
    .line 34
    aget p2, p2, v0

    .line 35
    .line 36
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 37
    .line 38
    const/4 v0, -0x1

    .line 39
    if-ne p2, v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    div-int/lit8 p2, p2, 0x2

    .line 46
    .line 47
    :cond_2
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 48
    .line 49
    invoke-virtual {p0, p1, v1, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->x(Landroid/graphics/Bitmap;Lׅ/ah;I)Z

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final I0(Lׅ/nm1;IZ)V
    .locals 7

    .line 1
    iget-object p1, p1, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/K;

    .line 4
    .line 5
    if-eqz p1, :cond_8

    .line 6
    .line 7
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->u:Lׅ/K;

    .line 8
    .line 9
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 10
    .line 11
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->g:F

    .line 12
    .line 13
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->h:F

    .line 14
    .line 15
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->i:F

    .line 16
    .line 17
    iget p2, p1, Lׅ/K;->х:F

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    cmpl-float p2, p2, v0

    .line 21
    .line 22
    if-ltz p2, :cond_0

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p2, 0x0

    .line 27
    :goto_0
    iget v1, p1, Lׅ/K;->A:F

    .line 28
    .line 29
    cmpl-float v1, v1, v0

    .line 30
    .line 31
    if-lez v1, :cond_1

    .line 32
    .line 33
    if-nez p2, :cond_1

    .line 34
    .line 35
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->j:Lׅ/ep0;

    .line 36
    .line 37
    if-nez p2, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const v1, 0x7f0d0207

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    instance-of v1, p2, Lׅ/fp0;

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    check-cast p2, Lׅ/fp0;

    .line 55
    .line 56
    check-cast p2, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 57
    .line 58
    iget-object p2, p2, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 59
    .line 60
    iput-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->j:Lׅ/ep0;

    .line 61
    .line 62
    :cond_1
    if-eqz p3, :cond_2

    .line 63
    .line 64
    iget p2, p1, Lׅ/K;->х:F

    .line 65
    .line 66
    iget v0, p1, Lׅ/K;->A:F

    .line 67
    .line 68
    invoke-virtual {p0, p2, v0}, Lcom/maxmpz/widget/player/list/AAImageView;->Х(FF)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    iget p2, p1, Lׅ/K;->A:F

    .line 73
    .line 74
    cmpl-float p2, p2, v0

    .line 75
    .line 76
    if-lez p2, :cond_3

    .line 77
    .line 78
    iget p2, p1, Lׅ/K;->х:F

    .line 79
    .line 80
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 81
    .line 82
    invoke-virtual {p0, p2, v0}, Lcom/maxmpz/widget/player/list/AAImageView;->Х(FF)V

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_1
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 86
    .line 87
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->w:I

    .line 88
    .line 89
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 90
    .line 91
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->v:I

    .line 92
    .line 93
    iget-object p2, p1, Lׅ/K;->В:[I

    .line 94
    .line 95
    iput-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    .line 96
    .line 97
    iget-boolean p2, p1, Lׅ/K;->B:Z

    .line 98
    .line 99
    if-nez p2, :cond_5

    .line 100
    .line 101
    if-eqz p3, :cond_4

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_4
    move-object v6, p0

    .line 105
    goto :goto_3

    .line 106
    :cond_5
    :goto_2
    iput-boolean p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->L:Z

    .line 107
    .line 108
    if-eqz p2, :cond_4

    .line 109
    .line 110
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->F:Lׅ/j;

    .line 111
    .line 112
    if-eqz v0, :cond_4

    .line 113
    .line 114
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 115
    .line 116
    if-eqz p2, :cond_4

    .line 117
    .line 118
    invoke-virtual {p2}, Lׅ/ah;->B()Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-eqz p2, :cond_4

    .line 123
    .line 124
    iget v4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->G:I

    .line 125
    .line 126
    iget-wide v2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->I:J

    .line 127
    .line 128
    const/4 v5, 0x0

    .line 129
    const/16 v1, 0x63

    .line 130
    .line 131
    move-object v6, p0

    .line 132
    invoke-virtual/range {v0 .. v6}, Lׅ/j;->B(IJIILׅ/t;)V

    .line 133
    .line 134
    .line 135
    :goto_3
    if-nez p3, :cond_9

    .line 136
    .line 137
    iget p2, p1, Lׅ/K;->Х:I

    .line 138
    .line 139
    iget p3, v6, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 140
    .line 141
    if-eq p2, p3, :cond_9

    .line 142
    .line 143
    iget-object p2, v6, Lcom/maxmpz/widget/player/list/AAImageView;->S:[F

    .line 144
    .line 145
    if-eqz p2, :cond_6

    .line 146
    .line 147
    iget-object p2, v6, Lcom/maxmpz/widget/player/list/AAImageView;->T:[F

    .line 148
    .line 149
    if-nez p2, :cond_7

    .line 150
    .line 151
    :cond_6
    const/4 p2, 0x4

    .line 152
    new-array v0, p2, [F

    .line 153
    .line 154
    iput-object v0, v6, Lcom/maxmpz/widget/player/list/AAImageView;->S:[F

    .line 155
    .line 156
    new-array p2, p2, [F

    .line 157
    .line 158
    iput-object p2, v6, Lcom/maxmpz/widget/player/list/AAImageView;->T:[F

    .line 159
    .line 160
    :cond_7
    iget-object p2, v6, Lcom/maxmpz/widget/player/list/AAImageView;->S:[F

    .line 161
    .line 162
    invoke-static {p3, p2}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 163
    .line 164
    .line 165
    iget p1, p1, Lׅ/K;->Х:I

    .line 166
    .line 167
    iget-object p2, v6, Lcom/maxmpz/widget/player/list/AAImageView;->T:[F

    .line 168
    .line 169
    invoke-static {p1, p2}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_8
    move-object v6, p0

    .line 174
    :cond_9
    return-void
.end method

.method public final K(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->M:I

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->d0:Lׅ/К;

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/e5;->B()Lׅ/e5;

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->E:Landroid/graphics/Paint;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->F:Lׅ/j;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p1, Lׅ/j;->B:Lׅ/i;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lׅ/i;->О(Lׅ/ah;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public final M()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->G:I

    .line 2
    .line 3
    return v0
.end method

.method public final N()V
    .locals 9

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->J:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_3

    .line 5
    .line 6
    iget v6, p0, Lcom/maxmpz/widget/player/list/AAImageView;->G:I

    .line 7
    .line 8
    iget-object v2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->F:Lׅ/j;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    iget-boolean v3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->L:Z

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x2

    .line 19
    :goto_0
    iget-object v3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    or-int/lit8 v1, v1, 0x20

    .line 24
    .line 25
    :cond_1
    move v3, v1

    .line 26
    iget-wide v4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->I:J

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    move-object v8, p0

    .line 30
    invoke-virtual/range {v2 .. v8}, Lׅ/j;->B(IJIILׅ/t;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    move-object v8, p0

    .line 35
    :goto_1
    iput v0, v8, Lcom/maxmpz/widget/player/list/AAImageView;->J:I

    .line 36
    .line 37
    return-void

    .line 38
    :cond_3
    move-object v8, p0

    .line 39
    return-void
.end method

.method public final P0(Lׅ/j;IJII)V
    .locals 3

    .line 1
    iput p5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Q:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->F:Lׅ/j;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/ah;->B:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->a0:Ljava/lang/String;

    .line 13
    .line 14
    iget p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->G:I

    .line 15
    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    iget-wide v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->I:J

    .line 19
    .line 20
    cmp-long p1, v1, p3

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->d0:Lׅ/К;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v0}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAImageView;->К()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAImageView;->В()V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 42
    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/list/AAImageView;->K(Z)V

    .line 46
    .line 47
    .line 48
    :cond_3
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->G:I

    .line 49
    .line 50
    iput-wide p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->I:J

    .line 51
    .line 52
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->J:I

    .line 53
    .line 54
    iput p6, p0, Lcom/maxmpz/widget/player/list/AAImageView;->H:I

    .line 55
    .line 56
    iput p5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Q:I

    .line 57
    .line 58
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    .line 59
    .line 60
    aget p1, p1, p6

    .line 61
    .line 62
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 63
    .line 64
    const/4 p2, -0x1

    .line 65
    if-ne p1, p2, :cond_4

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    div-int/lit8 p1, p1, 0x2

    .line 72
    .line 73
    :cond_4
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 74
    .line 75
    return-void
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 3

    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 3
    .line 4
    iget-object p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->u:Lׅ/K;

    .line 5
    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    if-eqz p2, :cond_2

    .line 10
    .line 11
    iget p4, p3, Lׅ/K;->A:F

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    cmpl-float v0, p4, v0

    .line 15
    .line 16
    if-lez v0, :cond_1

    .line 17
    .line 18
    iget v0, p3, Lׅ/K;->х:F

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/high16 v0, -0x40800000    # -1.0f

    .line 22
    .line 23
    :goto_0
    invoke-virtual {p0, v0, p4}, Lcom/maxmpz/widget/player/list/AAImageView;->Х(FF)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->i:F

    .line 28
    .line 29
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->g:F

    .line 30
    .line 31
    invoke-virtual {p0, p4, v0}, Lcom/maxmpz/widget/player/list/AAImageView;->Х(FF)V

    .line 32
    .line 33
    .line 34
    :goto_1
    iget-object p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->U:Landroid/graphics/PorterDuff$Mode;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 38
    .line 39
    if-eqz p2, :cond_5

    .line 40
    .line 41
    iget-object p2, p3, Lׅ/K;->В:[I

    .line 42
    .line 43
    iget v2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->H:I

    .line 44
    .line 45
    aget v2, p2, v2

    .line 46
    .line 47
    iput v2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 48
    .line 49
    iput-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    .line 50
    .line 51
    iget-boolean p2, p3, Lׅ/K;->B:Z

    .line 52
    .line 53
    if-nez p2, :cond_3

    .line 54
    .line 55
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->L:Z

    .line 56
    .line 57
    :cond_3
    iget-boolean p1, p3, Lׅ/K;->А:Z

    .line 58
    .line 59
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->W:Z

    .line 60
    .line 61
    iget p1, p3, Lׅ/K;->Х:I

    .line 62
    .line 63
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 64
    .line 65
    if-eq p1, p2, :cond_7

    .line 66
    .line 67
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 68
    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    new-instance p1, Landroid/graphics/PorterDuffColorFilter;

    .line 72
    .line 73
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 74
    .line 75
    invoke-direct {p1, p2, p4}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_5
    iget p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->w:I

    .line 87
    .line 88
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 89
    .line 90
    iget p1, p3, Lׅ/K;->Х:I

    .line 91
    .line 92
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 93
    .line 94
    if-eq p1, p2, :cond_7

    .line 95
    .line 96
    if-eqz p2, :cond_6

    .line 97
    .line 98
    new-instance p1, Landroid/graphics/PorterDuffColorFilter;

    .line 99
    .line 100
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 101
    .line 102
    invoke-direct {p1, p2, p4}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_6
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 110
    .line 111
    .line 112
    :cond_7
    :goto_2
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->р:Z

    .line 113
    .line 114
    if-eqz p1, :cond_9

    .line 115
    .line 116
    iget p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 117
    .line 118
    const/4 p2, -0x1

    .line 119
    if-ne p1, p2, :cond_8

    .line 120
    .line 121
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    div-int/lit8 p1, p1, 0x2

    .line 126
    .line 127
    :cond_8
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAImageView;->invalidateOutline()V

    .line 130
    .line 131
    .line 132
    :cond_9
    iput-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->u:Lׅ/K;

    .line 133
    .line 134
    return-void
.end method

.method public final W0(Lׅ/nm1;F)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->u:Lׅ/K;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_3

    .line 6
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->g:F

    .line 7
    .line 8
    iget v1, p1, Lׅ/K;->A:F

    .line 9
    .line 10
    sub-float/2addr v1, v0

    .line 11
    mul-float v1, v1, p2

    .line 12
    .line 13
    add-float/2addr v1, v0

    .line 14
    const/high16 v0, 0x3f800000    # 1.0f

    .line 15
    .line 16
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    cmpl-float v1, v1, v0

    .line 29
    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/player/list/AAImageView;->А(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object v0, p1, Lׅ/K;->В:[I

    .line 42
    .line 43
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->H:I

    .line 44
    .line 45
    aget v0, v0, v1

    .line 46
    .line 47
    const/4 v1, -0x1

    .line 48
    if-ne v0, v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    div-int/lit8 v0, v0, 0x2

    .line 55
    .line 56
    :cond_2
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->v:I

    .line 57
    .line 58
    if-eq v0, v1, :cond_3

    .line 59
    .line 60
    invoke-static {v1, v0, p2}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 65
    .line 66
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const/4 v0, 0x0

    .line 71
    :goto_1
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 72
    .line 73
    iget p1, p1, Lׅ/K;->Х:I

    .line 74
    .line 75
    if-eq v1, p1, :cond_4

    .line 76
    .line 77
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->S:[F

    .line 78
    .line 79
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->T:[F

    .line 80
    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    sget-object v0, Lׅ/kx1;->К:[F

    .line 86
    .line 87
    invoke-static {p1, v1, p2, v0}, Lcom/maxmpz/utils/AUtils;->l([F[FF[F)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    new-instance p2, Landroid/graphics/PorterDuffColorFilter;

    .line 92
    .line 93
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->U:Landroid/graphics/PorterDuff$Mode;

    .line 94
    .line 95
    invoke-direct {p2, p1, v0}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 99
    .line 100
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 101
    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_4
    move v2, v0

    .line 105
    :goto_2
    if-eqz v2, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 108
    .line 109
    .line 110
    :cond_5
    :goto_3
    return-void
.end method

.method public final X(ZJIILׅ/ah;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-boolean p5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->N:Z

    .line 2
    .line 3
    const/4 p7, 0x0

    .line 4
    if-nez p5, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 7
    .line 8
    .line 9
    move-result p5

    .line 10
    if-nez p5, :cond_0

    .line 11
    .line 12
    goto :goto_2

    .line 13
    :cond_0
    iget-wide v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->I:J

    .line 14
    .line 15
    cmp-long p5, v0, p2

    .line 16
    .line 17
    if-nez p5, :cond_9

    .line 18
    .line 19
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->G:I

    .line 20
    .line 21
    if-eq p2, p4, :cond_1

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_1
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 25
    .line 26
    const/4 p3, 0x1

    .line 27
    if-eqz p2, :cond_2

    .line 28
    .line 29
    instance-of p2, p2, Lׅ/zg;

    .line 30
    .line 31
    if-nez p2, :cond_2

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->W:Z

    .line 39
    .line 40
    if-eqz p1, :cond_6

    .line 41
    .line 42
    :cond_3
    if-eqz p2, :cond_4

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_4
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->W:Z

    .line 46
    .line 47
    if-eqz p1, :cond_5

    .line 48
    .line 49
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->a0:Ljava/lang/String;

    .line 50
    .line 51
    if-eqz p1, :cond_6

    .line 52
    .line 53
    :cond_5
    iget-object p1, p6, Lׅ/ah;->B:Ljava/lang/String;

    .line 54
    .line 55
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->a0:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_7

    .line 62
    .line 63
    :cond_6
    :goto_1
    const/4 p3, 0x0

    .line 64
    :cond_7
    const/4 p1, 0x0

    .line 65
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->a0:Ljava/lang/String;

    .line 66
    .line 67
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 68
    .line 69
    if-ne p1, p6, :cond_8

    .line 70
    .line 71
    return p7

    .line 72
    :cond_8
    iget-object p1, p6, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    invoke-virtual {p0, p1, p6, p3}, Lcom/maxmpz/widget/player/list/AAImageView;->x(Landroid/graphics/Bitmap;Lׅ/ah;I)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    return p1

    .line 79
    :cond_9
    :goto_2
    return p7
.end method

.method public final d0(Lׅ/pt0;Lׅ/a61;)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->I:J

    .line 2
    .line 3
    iput-wide v0, p1, Lׅ/pt0;->В:J

    .line 4
    .line 5
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->G:I

    .line 6
    .line 7
    iput p2, p1, Lׅ/pt0;->B:I

    .line 8
    .line 9
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Q:I

    .line 10
    .line 11
    iput p2, p1, Lׅ/pt0;->А:I

    .line 12
    .line 13
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final invalidateOutline()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->р:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Landroid/view/View;->invalidateOutline()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final l0(Lׅ/nm1;ILandroid/util/AttributeSet;IIILׅ/nm1;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p6

    .line 5
    iget-object v0, p1, Lׅ/nm1;->С:Lׅ/nm1;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/K;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lׅ/K;

    .line 14
    .line 15
    invoke-direct {v1}, Lׅ/K;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Р:[I

    .line 21
    .line 22
    iput-object v0, v1, Lׅ/K;->В:[I

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->L:Z

    .line 25
    .line 26
    iput-boolean v0, v1, Lׅ/K;->B:Z

    .line 27
    .line 28
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->V:I

    .line 29
    .line 30
    iput v0, v1, Lׅ/K;->Х:I

    .line 31
    .line 32
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->W:Z

    .line 33
    .line 34
    iput-boolean v0, v1, Lׅ/K;->А:Z

    .line 35
    .line 36
    :cond_0
    const v0, 0x7f0d0133

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    if-ne p2, v0, :cond_1

    .line 41
    .line 42
    iget p2, p1, Lׅ/nm1;->о:I

    .line 43
    .line 44
    if-nez p2, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    if-eqz p7, :cond_2

    .line 48
    .line 49
    iget-object p2, p7, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p2, Lׅ/K;

    .line 52
    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    new-instance p7, Lׅ/K;

    .line 56
    .line 57
    invoke-direct {p7}, Lׅ/K;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p2, Lׅ/K;->В:[I

    .line 61
    .line 62
    invoke-virtual {v0}, [I->clone()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, [I

    .line 67
    .line 68
    iput-object v0, p7, Lׅ/K;->В:[I

    .line 69
    .line 70
    iget-boolean v0, p2, Lׅ/K;->B:Z

    .line 71
    .line 72
    iput-boolean v0, p7, Lׅ/K;->B:Z

    .line 73
    .line 74
    iget v0, p2, Lׅ/K;->Х:I

    .line 75
    .line 76
    iput v0, p7, Lׅ/K;->Х:I

    .line 77
    .line 78
    iget-boolean v0, p2, Lׅ/K;->А:Z

    .line 79
    .line 80
    iput-boolean v0, p7, Lׅ/K;->А:Z

    .line 81
    .line 82
    iget v0, p2, Lׅ/K;->A:F

    .line 83
    .line 84
    iput v0, p7, Lׅ/K;->A:F

    .line 85
    .line 86
    iget p2, p2, Lׅ/K;->х:F

    .line 87
    .line 88
    iput p2, p7, Lׅ/K;->х:F

    .line 89
    .line 90
    move-object v1, p7

    .line 91
    goto :goto_0

    .line 92
    :cond_2
    const/4 p2, 0x0

    .line 93
    move-object v1, p2

    .line 94
    :goto_0
    if-nez v1, :cond_3

    .line 95
    .line 96
    new-instance v1, Lׅ/K;

    .line 97
    .line 98
    invoke-direct {v1}, Lׅ/K;-><init>()V

    .line 99
    .line 100
    .line 101
    new-array p2, v2, [I

    .line 102
    .line 103
    iput-object p2, v1, Lׅ/K;->В:[I

    .line 104
    .line 105
    :cond_3
    :goto_1
    iput-object v1, p1, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 106
    .line 107
    sget-object p1, Lׅ/m91;->А:[I

    .line 108
    .line 109
    invoke-virtual {p6, p3, p1, p4, p5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    iget-object p3, v1, Lׅ/K;->В:[I

    .line 122
    .line 123
    const/4 p4, 0x0

    .line 124
    aget p5, p3, p4

    .line 125
    .line 126
    const/4 p6, 0x1

    .line 127
    iget-object p7, p0, Lcom/maxmpz/widget/player/list/AAImageView;->R:Lׅ/sv1;

    .line 128
    .line 129
    invoke-static {p1, p6, p7, p2, p5}, Lcom/maxmpz/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/sv1;Landroid/util/DisplayMetrics;I)I

    .line 130
    .line 131
    .line 132
    move-result p5

    .line 133
    aput p5, p3, p4

    .line 134
    .line 135
    iget-object p3, v1, Lׅ/K;->В:[I

    .line 136
    .line 137
    aget p5, p3, p6

    .line 138
    .line 139
    const/4 v0, 0x2

    .line 140
    invoke-static {p1, v0, p7, p2, p5}, Lcom/maxmpz/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/sv1;Landroid/util/DisplayMetrics;I)I

    .line 141
    .line 142
    .line 143
    move-result p5

    .line 144
    aput p5, p3, p6

    .line 145
    .line 146
    iget-object p3, v1, Lׅ/K;->В:[I

    .line 147
    .line 148
    aget p5, p3, v0

    .line 149
    .line 150
    invoke-static {p1, v2, p7, p2, p5}, Lcom/maxmpz/widget/player/list/AAImageView;->х(Landroid/content/res/TypedArray;ILׅ/sv1;Landroid/util/DisplayMetrics;I)I

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    aput p2, p3, v0

    .line 155
    .line 156
    const/4 p2, 0x4

    .line 157
    iget-boolean p3, v1, Lׅ/K;->B:Z

    .line 158
    .line 159
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    iput-boolean p2, v1, Lׅ/K;->B:Z

    .line 164
    .line 165
    const/4 p2, 0x6

    .line 166
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    iput-boolean p2, v1, Lׅ/K;->А:Z

    .line 171
    .line 172
    const/16 p2, 0x9

    .line 173
    .line 174
    iget p3, v1, Lׅ/K;->A:F

    .line 175
    .line 176
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    iput p2, v1, Lׅ/K;->A:F

    .line 181
    .line 182
    const/4 p2, 0x7

    .line 183
    iget p3, v1, Lׅ/K;->х:F

    .line 184
    .line 185
    invoke-virtual {p1, p2, p6, p6, p3}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 186
    .line 187
    .line 188
    move-result p2

    .line 189
    iput p2, v1, Lׅ/K;->х:F

    .line 190
    .line 191
    const/16 p2, 0x8

    .line 192
    .line 193
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 194
    .line 195
    .line 196
    move-result p3

    .line 197
    if-eqz p3, :cond_4

    .line 198
    .line 199
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 200
    .line 201
    .line 202
    move-result p2

    .line 203
    iput p2, v1, Lׅ/K;->Х:I

    .line 204
    .line 205
    :cond_4
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 206
    .line 207
    .line 208
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->N:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->d0:Lׅ/К;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/e5;->A()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/list/AAImageView;->K(Z)V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAImageView;->К()V

    .line 25
    .line 26
    .line 27
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->J:I

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    if-ne v0, v2, :cond_2

    .line 31
    .line 32
    iput v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->J:I

    .line 33
    .line 34
    :cond_2
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->M:I

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    if-ne v0, v1, :cond_3

    .line 38
    .line 39
    const/high16 v0, 0x3f800000    # 1.0f

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/view/View;->setAlpha(F)V

    .line 42
    .line 43
    .line 44
    :cond_3
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 4
    .line 5
    iget-object v8, v1, Lcom/maxmpz/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 6
    .line 7
    iget-object v9, v1, Lcom/maxmpz/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 8
    .line 9
    iget-object v11, v1, Lcom/maxmpz/widget/player/list/AAImageView;->E:Landroid/graphics/Paint;

    .line 10
    .line 11
    iget-object v12, v1, Lcom/maxmpz/widget/player/list/AAImageView;->z:Landroid/graphics/RectF;

    .line 12
    .line 13
    iget-object v13, v1, Lcom/maxmpz/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    .line 14
    .line 15
    const/4 v14, 0x0

    .line 16
    cmpl-float v0, v0, v14

    .line 17
    .line 18
    if-lez v0, :cond_0

    .line 19
    .line 20
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->h:F

    .line 21
    .line 22
    cmpl-float v0, v0, v14

    .line 23
    .line 24
    if-gez v0, :cond_1

    .line 25
    .line 26
    iget-object v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->j:Lׅ/ep0;

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    iget-boolean v3, v3, Lׅ/ep0;->В:Z

    .line 31
    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object/from16 v2, p1

    .line 36
    .line 37
    move-object v3, v13

    .line 38
    const/high16 v17, 0x40000000    # 2.0f

    .line 39
    .line 40
    goto/16 :goto_1e

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 43
    .line 44
    if-lez v3, :cond_0

    .line 45
    .line 46
    iget v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 47
    .line 48
    if-lez v3, :cond_0

    .line 49
    .line 50
    iget-object v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 51
    .line 52
    if-eqz v3, :cond_0

    .line 53
    .line 54
    iget-object v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 55
    .line 56
    if-nez v3, :cond_2

    .line 57
    .line 58
    goto/16 :goto_20

    .line 59
    .line 60
    :cond_2
    const/4 v3, 0x1

    .line 61
    const/4 v4, 0x0

    .line 62
    if-ltz v0, :cond_3

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    const/4 v0, 0x0

    .line 67
    :goto_1
    iget-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->k:Landroid/graphics/LinearGradient;

    .line 68
    .line 69
    const/4 v6, 0x0

    .line 70
    if-eqz v5, :cond_4

    .line 71
    .line 72
    iget-boolean v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->l:Z

    .line 73
    .line 74
    if-eq v5, v0, :cond_9

    .line 75
    .line 76
    :cond_4
    iget-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 77
    .line 78
    if-nez v5, :cond_5

    .line 79
    .line 80
    new-instance v5, Landroid/graphics/Matrix;

    .line 81
    .line 82
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 86
    .line 87
    :cond_5
    if-eqz v0, :cond_6

    .line 88
    .line 89
    invoke-static {v4}, Lcom/maxmpz/widget/player/list/AAImageView;->A(Z)Landroid/graphics/LinearGradient;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    goto :goto_2

    .line 94
    :cond_6
    new-instance v15, Landroid/graphics/LinearGradient;

    .line 95
    .line 96
    const/16 v21, 0x0

    .line 97
    .line 98
    sget-object v22, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 99
    .line 100
    const/16 v16, 0x0

    .line 101
    .line 102
    const/16 v17, 0x0

    .line 103
    .line 104
    const/16 v18, 0x0

    .line 105
    .line 106
    const/high16 v19, 0x3f800000    # 1.0f

    .line 107
    .line 108
    const/16 v20, -0x1

    .line 109
    .line 110
    invoke-direct/range {v15 .. v22}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    .line 111
    .line 112
    .line 113
    move-object v5, v15

    .line 114
    :goto_2
    iput-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->k:Landroid/graphics/LinearGradient;

    .line 115
    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    invoke-static {v3}, Lcom/maxmpz/widget/player/list/AAImageView;->A(Z)Landroid/graphics/LinearGradient;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    goto :goto_3

    .line 123
    :cond_7
    new-instance v15, Landroid/graphics/LinearGradient;

    .line 124
    .line 125
    const/high16 v21, -0x1000000

    .line 126
    .line 127
    sget-object v22, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 128
    .line 129
    const/16 v16, 0x0

    .line 130
    .line 131
    const/16 v17, 0x0

    .line 132
    .line 133
    const/16 v18, 0x0

    .line 134
    .line 135
    const/high16 v19, 0x3f800000    # 1.0f

    .line 136
    .line 137
    const/16 v20, 0x0

    .line 138
    .line 139
    invoke-direct/range {v15 .. v22}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    .line 140
    .line 141
    .line 142
    move-object v5, v15

    .line 143
    :goto_3
    iput-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->m:Landroid/graphics/LinearGradient;

    .line 144
    .line 145
    iget-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->n:Landroid/graphics/Paint;

    .line 146
    .line 147
    if-nez v5, :cond_8

    .line 148
    .line 149
    new-instance v5, Landroid/graphics/Paint;

    .line 150
    .line 151
    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->n:Landroid/graphics/Paint;

    .line 155
    .line 156
    new-instance v7, Landroid/graphics/PorterDuffXfermode;

    .line 157
    .line 158
    sget-object v15, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    .line 159
    .line 160
    invoke-direct {v7, v15}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v5, v7}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 164
    .line 165
    .line 166
    :cond_8
    iget-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->n:Landroid/graphics/Paint;

    .line 167
    .line 168
    iget-object v7, v1, Lcom/maxmpz/widget/player/list/AAImageView;->m:Landroid/graphics/LinearGradient;

    .line 169
    .line 170
    invoke-virtual {v5, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 171
    .line 172
    .line 173
    iput-object v6, v1, Lcom/maxmpz/widget/player/list/AAImageView;->q:Landroid/graphics/ComposeShader;

    .line 174
    .line 175
    iput-boolean v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->l:Z

    .line 176
    .line 177
    :cond_9
    const/high16 v15, 0x437f0000    # 255.0f

    .line 178
    .line 179
    const/high16 v5, 0x3f800000    # 1.0f

    .line 180
    .line 181
    if-eqz v0, :cond_a

    .line 182
    .line 183
    iget v7, v8, Landroid/graphics/RectF;->top:F

    .line 184
    .line 185
    invoke-virtual {v8}, Landroid/graphics/RectF;->height()F

    .line 186
    .line 187
    .line 188
    move-result v16

    .line 189
    const/high16 v17, 0x40000000    # 2.0f

    .line 190
    .line 191
    iget v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->h:F

    .line 192
    .line 193
    mul-float v16, v16, v2

    .line 194
    .line 195
    add-float v16, v16, v7

    .line 196
    .line 197
    iget v2, v8, Landroid/graphics/RectF;->bottom:F

    .line 198
    .line 199
    iget-object v7, v1, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 200
    .line 201
    if-eqz v7, :cond_d

    .line 202
    .line 203
    invoke-virtual {v9}, Landroid/graphics/Paint;->getAlpha()I

    .line 204
    .line 205
    .line 206
    move-result v7

    .line 207
    int-to-float v7, v7

    .line 208
    div-float/2addr v7, v15

    .line 209
    sub-float v7, v5, v7

    .line 210
    .line 211
    iget v3, v12, Landroid/graphics/RectF;->top:F

    .line 212
    .line 213
    invoke-virtual {v12}, Landroid/graphics/RectF;->height()F

    .line 214
    .line 215
    .line 216
    move-result v19

    .line 217
    iget v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->h:F

    .line 218
    .line 219
    mul-float v19, v19, v4

    .line 220
    .line 221
    add-float v19, v19, v3

    .line 222
    .line 223
    sub-float v19, v19, v16

    .line 224
    .line 225
    mul-float v19, v19, v7

    .line 226
    .line 227
    add-float v16, v19, v16

    .line 228
    .line 229
    iget v3, v12, Landroid/graphics/RectF;->bottom:F

    .line 230
    .line 231
    invoke-static {v3, v2, v7, v2}, Lׅ/hw1;->X(FFFF)F

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    goto :goto_5

    .line 236
    :cond_a
    const/high16 v17, 0x40000000    # 2.0f

    .line 237
    .line 238
    iget-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->j:Lׅ/ep0;

    .line 239
    .line 240
    iget v3, v2, Lׅ/ep0;->х:I

    .line 241
    .line 242
    if-lez v3, :cond_b

    .line 243
    .line 244
    iget v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 245
    .line 246
    int-to-float v4, v4

    .line 247
    iget v7, v2, Lׅ/ep0;->X:F

    .line 248
    .line 249
    mul-float v4, v4, v7

    .line 250
    .line 251
    int-to-float v7, v3

    .line 252
    div-float/2addr v4, v7

    .line 253
    move/from16 v16, v4

    .line 254
    .line 255
    goto :goto_4

    .line 256
    :cond_b
    const/16 v16, 0x0

    .line 257
    .line 258
    :goto_4
    if-lez v3, :cond_c

    .line 259
    .line 260
    iget v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 261
    .line 262
    int-to-float v4, v4

    .line 263
    iget v2, v2, Lׅ/ep0;->A:I

    .line 264
    .line 265
    int-to-float v2, v2

    .line 266
    mul-float v4, v4, v2

    .line 267
    .line 268
    int-to-float v2, v3

    .line 269
    div-float/2addr v4, v2

    .line 270
    move v2, v4

    .line 271
    goto :goto_5

    .line 272
    :cond_c
    iget v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 273
    .line 274
    int-to-float v2, v2

    .line 275
    :cond_d
    :goto_5
    const v3, 0x3a83126f    # 0.001f

    .line 276
    .line 277
    .line 278
    sub-float v2, v2, v16

    .line 279
    .line 280
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    iget v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 285
    .line 286
    if-gez v3, :cond_e

    .line 287
    .line 288
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    int-to-float v3, v3

    .line 293
    div-float v3, v3, v17

    .line 294
    .line 295
    :goto_6
    move v7, v3

    .line 296
    goto :goto_7

    .line 297
    :cond_e
    int-to-float v3, v3

    .line 298
    goto :goto_6

    .line 299
    :goto_7
    iget v3, v8, Landroid/graphics/RectF;->top:F

    .line 300
    .line 301
    iget v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 302
    .line 303
    int-to-float v5, v4

    .line 304
    sub-float/2addr v3, v5

    .line 305
    if-eqz v4, :cond_10

    .line 306
    .line 307
    iget-object v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 308
    .line 309
    if-nez v4, :cond_f

    .line 310
    .line 311
    new-instance v4, Landroid/graphics/Matrix;

    .line 312
    .line 313
    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    .line 314
    .line 315
    .line 316
    iput-object v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 317
    .line 318
    :cond_f
    iget-object v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 319
    .line 320
    invoke-virtual {v4, v13}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 321
    .line 322
    .line 323
    iget-object v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 324
    .line 325
    iget v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 326
    .line 327
    neg-int v5, v5

    .line 328
    int-to-float v5, v5

    .line 329
    div-float v5, v5, v17

    .line 330
    .line 331
    invoke-virtual {v4, v14, v5}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 332
    .line 333
    .line 334
    iget-object v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 335
    .line 336
    iget-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 337
    .line 338
    invoke-virtual {v4, v5}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 339
    .line 340
    .line 341
    :cond_10
    iget v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->r:I

    .line 342
    .line 343
    if-eqz v0, :cond_11

    .line 344
    .line 345
    const/4 v5, 0x0

    .line 346
    goto :goto_8

    .line 347
    :cond_11
    move v5, v4

    .line 348
    :goto_8
    if-eqz v5, :cond_12

    .line 349
    .line 350
    iget-object v6, v1, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 351
    .line 352
    if-eqz v6, :cond_12

    .line 353
    .line 354
    invoke-virtual {v6}, Lׅ/ah;->Х()Z

    .line 355
    .line 356
    .line 357
    move-result v6

    .line 358
    if-eqz v6, :cond_12

    .line 359
    .line 360
    const/16 v17, 0x1

    .line 361
    .line 362
    goto :goto_9

    .line 363
    :cond_12
    const/16 v17, 0x0

    .line 364
    .line 365
    :goto_9
    if-eqz v5, :cond_13

    .line 366
    .line 367
    iget-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 368
    .line 369
    if-eqz v5, :cond_13

    .line 370
    .line 371
    invoke-virtual {v5}, Lׅ/ah;->Х()Z

    .line 372
    .line 373
    .line 374
    move-result v5

    .line 375
    if-eqz v5, :cond_13

    .line 376
    .line 377
    const/16 v18, 0x1

    .line 378
    .line 379
    goto :goto_a

    .line 380
    :cond_13
    const/16 v18, 0x0

    .line 381
    .line 382
    :goto_a
    if-nez v17, :cond_15

    .line 383
    .line 384
    if-eqz v18, :cond_14

    .line 385
    .line 386
    goto :goto_b

    .line 387
    :cond_14
    const/4 v6, 0x0

    .line 388
    const/high16 v20, 0x437f0000    # 255.0f

    .line 389
    .line 390
    goto :goto_c

    .line 391
    :cond_15
    :goto_b
    invoke-static {v4}, Landroid/graphics/Color;->alpha(I)I

    .line 392
    .line 393
    .line 394
    move-result v5

    .line 395
    int-to-float v5, v5

    .line 396
    iget v6, v1, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 397
    .line 398
    mul-float v5, v5, v6

    .line 399
    .line 400
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 401
    .line 402
    .line 403
    move-result v5

    .line 404
    iget-object v6, v1, Lcom/maxmpz/widget/player/list/AAImageView;->s:Landroid/graphics/PorterDuffColorFilter;

    .line 405
    .line 406
    const/high16 v20, 0x437f0000    # 255.0f

    .line 407
    .line 408
    if-eqz v6, :cond_16

    .line 409
    .line 410
    iget v15, v1, Lcom/maxmpz/widget/player/list/AAImageView;->t:I

    .line 411
    .line 412
    if-eq v5, v15, :cond_17

    .line 413
    .line 414
    :cond_16
    new-instance v6, Landroid/graphics/PorterDuffColorFilter;

    .line 415
    .line 416
    const v15, 0xffffff

    .line 417
    .line 418
    .line 419
    and-int/2addr v4, v15

    .line 420
    shl-int/lit8 v15, v5, 0x18

    .line 421
    .line 422
    or-int/2addr v4, v15

    .line 423
    sget-object v15, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 424
    .line 425
    invoke-direct {v6, v4, v15}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 426
    .line 427
    .line 428
    iput-object v6, v1, Lcom/maxmpz/widget/player/list/AAImageView;->s:Landroid/graphics/PorterDuffColorFilter;

    .line 429
    .line 430
    iput v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->t:I

    .line 431
    .line 432
    :cond_17
    :goto_c
    invoke-virtual {v9}, Landroid/graphics/Paint;->getColorFilter()Landroid/graphics/ColorFilter;

    .line 433
    .line 434
    .line 435
    move-result-object v15

    .line 436
    invoke-virtual {v11}, Landroid/graphics/Paint;->getColorFilter()Landroid/graphics/ColorFilter;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    if-eqz v17, :cond_18

    .line 441
    .line 442
    invoke-virtual {v9, v6}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 443
    .line 444
    .line 445
    :cond_18
    if-eqz v18, :cond_19

    .line 446
    .line 447
    invoke-virtual {v11, v6}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 448
    .line 449
    .line 450
    :cond_19
    :try_start_0
    iget-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_8
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 451
    .line 452
    if-eqz v5, :cond_1b

    .line 453
    .line 454
    move-object v5, v4

    .line 455
    :try_start_1
    invoke-static {v14, v3}, Ljava/lang/Math;->min(FF)F

    .line 456
    .line 457
    .line 458
    move-result v4

    .line 459
    iget v6, v1, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 460
    .line 461
    int-to-float v6, v6

    .line 462
    iget v10, v8, Landroid/graphics/RectF;->bottom:F

    .line 463
    .line 464
    iget v14, v12, Landroid/graphics/RectF;->bottom:F

    .line 465
    .line 466
    invoke-static {v10, v14}, Ljava/lang/Math;->max(FF)F

    .line 467
    .line 468
    .line 469
    move-result v10
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 470
    move v14, v7

    .line 471
    const/4 v7, 0x0

    .line 472
    move/from16 v23, v3

    .line 473
    .line 474
    const/4 v3, 0x0

    .line 475
    move/from16 v24, v0

    .line 476
    .line 477
    move-object/from16 v19, v13

    .line 478
    .line 479
    const/high16 v0, 0x3f800000    # 1.0f

    .line 480
    .line 481
    move-object v13, v5

    .line 482
    move v5, v6

    .line 483
    move v6, v10

    .line 484
    move/from16 v10, v16

    .line 485
    .line 486
    move-object/from16 v16, v9

    .line 487
    .line 488
    move v9, v14

    .line 489
    move v14, v2

    .line 490
    move-object/from16 v2, p1

    .line 491
    .line 492
    :try_start_2
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    .line 493
    .line 494
    .line 495
    move-result v21
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 496
    :try_start_3
    invoke-virtual {v2, v12, v9, v9, v11}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 497
    .line 498
    .line 499
    iget v3, v8, Landroid/graphics/RectF;->left:F

    .line 500
    .line 501
    iget v5, v8, Landroid/graphics/RectF;->right:F

    .line 502
    .line 503
    iget v6, v8, Landroid/graphics/RectF;->bottom:F
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 504
    .line 505
    move v8, v9

    .line 506
    move v7, v9

    .line 507
    move-object/from16 v9, v16

    .line 508
    .line 509
    move/from16 v4, v23

    .line 510
    .line 511
    :try_start_4
    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 512
    .line 513
    .line 514
    move-object v12, v9

    .line 515
    move v9, v7

    .line 516
    if-eqz v24, :cond_1a

    .line 517
    .line 518
    :try_start_5
    iget-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 519
    .line 520
    iget v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 521
    .line 522
    div-float v3, v14, v3

    .line 523
    .line 524
    invoke-virtual {v2, v0, v3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 525
    .line 526
    .line 527
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->n:Landroid/graphics/Paint;

    .line 528
    .line 529
    const/16 v2, 0xff

    .line 530
    .line 531
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 532
    .line 533
    .line 534
    goto :goto_11

    .line 535
    :catchall_0
    move-exception v0

    .line 536
    :goto_d
    move-object/from16 v2, p1

    .line 537
    .line 538
    move v7, v9

    .line 539
    :goto_e
    move-object v9, v12

    .line 540
    move-object/from16 v3, v19

    .line 541
    .line 542
    move/from16 v10, v21

    .line 543
    .line 544
    goto/16 :goto_1c

    .line 545
    .line 546
    :catch_0
    :goto_f
    nop

    .line 547
    move-object/from16 v2, p1

    .line 548
    .line 549
    move v7, v9

    .line 550
    :goto_10
    move-object v9, v12

    .line 551
    move-object/from16 v3, v19

    .line 552
    .line 553
    move/from16 v10, v21

    .line 554
    .line 555
    goto/16 :goto_1d

    .line 556
    .line 557
    :cond_1a
    iget-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 558
    .line 559
    invoke-virtual {v2, v0, v14}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 560
    .line 561
    .line 562
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->n:Landroid/graphics/Paint;

    .line 563
    .line 564
    iget v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 565
    .line 566
    mul-float v2, v2, v20

    .line 567
    .line 568
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 569
    .line 570
    .line 571
    move-result v2

    .line 572
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 573
    .line 574
    .line 575
    :goto_11
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 576
    .line 577
    const/4 v2, 0x0

    .line 578
    invoke-virtual {v0, v2, v10}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 579
    .line 580
    .line 581
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->m:Landroid/graphics/LinearGradient;

    .line 582
    .line 583
    iget-object v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 584
    .line 585
    invoke-virtual {v0, v3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 586
    .line 587
    .line 588
    invoke-static {v2, v4}, Ljava/lang/Math;->min(FF)F

    .line 589
    .line 590
    .line 591
    move-result v4

    .line 592
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 593
    .line 594
    int-to-float v5, v0

    .line 595
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 596
    .line 597
    int-to-float v6, v0

    .line 598
    iget-object v7, v1, Lcom/maxmpz/widget/player/list/AAImageView;->n:Landroid/graphics/Paint;

    .line 599
    .line 600
    const/4 v3, 0x0

    .line 601
    move-object/from16 v2, p1

    .line 602
    .line 603
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    :try_end_5
    .catch Ljava/lang/IllegalArgumentException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 604
    .line 605
    .line 606
    move-object/from16 v2, p1

    .line 607
    .line 608
    move v7, v9

    .line 609
    move-object v9, v12

    .line 610
    move/from16 v10, v21

    .line 611
    .line 612
    goto/16 :goto_19

    .line 613
    .line 614
    :catchall_1
    move-exception v0

    .line 615
    move-object v12, v9

    .line 616
    move v9, v7

    .line 617
    move-object/from16 v2, p1

    .line 618
    .line 619
    goto :goto_e

    .line 620
    :catch_1
    move-object v12, v9

    .line 621
    move v9, v7

    .line 622
    nop

    .line 623
    move-object/from16 v2, p1

    .line 624
    .line 625
    goto :goto_10

    .line 626
    :catchall_2
    move-exception v0

    .line 627
    move-object/from16 v12, v16

    .line 628
    .line 629
    goto :goto_d

    .line 630
    :catch_2
    move-object/from16 v12, v16

    .line 631
    .line 632
    goto :goto_f

    .line 633
    :catchall_3
    move-exception v0

    .line 634
    move-object/from16 v12, v16

    .line 635
    .line 636
    :goto_12
    move-object/from16 v2, p1

    .line 637
    .line 638
    move v7, v9

    .line 639
    :goto_13
    move-object v9, v12

    .line 640
    :goto_14
    move-object/from16 v3, v19

    .line 641
    .line 642
    :goto_15
    const/4 v10, -0x1

    .line 643
    goto/16 :goto_1c

    .line 644
    .line 645
    :catch_3
    move-object/from16 v12, v16

    .line 646
    .line 647
    :catch_4
    nop

    .line 648
    move-object/from16 v2, p1

    .line 649
    .line 650
    move v7, v9

    .line 651
    :goto_16
    move-object v9, v12

    .line 652
    move-object/from16 v3, v19

    .line 653
    .line 654
    :goto_17
    const/4 v10, -0x1

    .line 655
    goto/16 :goto_1d

    .line 656
    .line 657
    :catchall_4
    move-exception v0

    .line 658
    move-object v12, v9

    .line 659
    move-object/from16 v19, v13

    .line 660
    .line 661
    move-object v13, v5

    .line 662
    move v9, v7

    .line 663
    move-object/from16 v2, p1

    .line 664
    .line 665
    goto :goto_13

    .line 666
    :catch_5
    move-object v12, v9

    .line 667
    move-object/from16 v19, v13

    .line 668
    .line 669
    move-object v13, v5

    .line 670
    move v9, v7

    .line 671
    nop

    .line 672
    move-object/from16 v2, p1

    .line 673
    .line 674
    goto :goto_16

    .line 675
    :cond_1b
    move v14, v2

    .line 676
    move-object v12, v9

    .line 677
    move-object/from16 v19, v13

    .line 678
    .line 679
    move/from16 v10, v16

    .line 680
    .line 681
    const/high16 v0, 0x3f800000    # 1.0f

    .line 682
    .line 683
    move-object v13, v4

    .line 684
    move v9, v7

    .line 685
    move v4, v3

    .line 686
    :try_start_6
    iget-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->q:Landroid/graphics/ComposeShader;
    :try_end_6
    .catch Ljava/lang/IllegalArgumentException; {:try_start_6 .. :try_end_6} :catch_7
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 687
    .line 688
    if-nez v2, :cond_1c

    .line 689
    .line 690
    :try_start_7
    new-instance v2, Landroid/graphics/ComposeShader;

    .line 691
    .line 692
    iget-object v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 693
    .line 694
    iget-object v5, v1, Lcom/maxmpz/widget/player/list/AAImageView;->k:Landroid/graphics/LinearGradient;

    .line 695
    .line 696
    sget-object v6, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    .line 697
    .line 698
    invoke-direct {v2, v3, v5, v6}, Landroid/graphics/ComposeShader;-><init>(Landroid/graphics/Shader;Landroid/graphics/Shader;Landroid/graphics/PorterDuff$Mode;)V

    .line 699
    .line 700
    .line 701
    iput-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->q:Landroid/graphics/ComposeShader;
    :try_end_7
    .catch Ljava/lang/IllegalArgumentException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 702
    .line 703
    goto :goto_18

    .line 704
    :catchall_5
    move-exception v0

    .line 705
    goto :goto_12

    .line 706
    :cond_1c
    :goto_18
    :try_start_8
    iget-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 707
    .line 708
    iget v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 709
    .line 710
    div-float v3, v14, v3

    .line 711
    .line 712
    invoke-virtual {v2, v0, v3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 713
    .line 714
    .line 715
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 716
    .line 717
    const/4 v2, 0x0

    .line 718
    invoke-virtual {v0, v2, v10}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 719
    .line 720
    .line 721
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->k:Landroid/graphics/LinearGradient;

    .line 722
    .line 723
    iget-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->d:Landroid/graphics/Matrix;

    .line 724
    .line 725
    invoke-virtual {v0, v2}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 726
    .line 727
    .line 728
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->q:Landroid/graphics/ComposeShader;

    .line 729
    .line 730
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 731
    .line 732
    .line 733
    iget v3, v8, Landroid/graphics/RectF;->left:F

    .line 734
    .line 735
    iget v5, v8, Landroid/graphics/RectF;->right:F

    .line 736
    .line 737
    iget v6, v8, Landroid/graphics/RectF;->bottom:F
    :try_end_8
    .catch Ljava/lang/IllegalArgumentException; {:try_start_8 .. :try_end_8} :catch_7
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 738
    .line 739
    move v8, v9

    .line 740
    move-object/from16 v2, p1

    .line 741
    .line 742
    move v7, v9

    .line 743
    move-object v9, v12

    .line 744
    :try_start_9
    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V
    :try_end_9
    .catch Ljava/lang/IllegalArgumentException; {:try_start_9 .. :try_end_9} :catch_6
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 745
    .line 746
    .line 747
    const/4 v10, -0x1

    .line 748
    :goto_19
    if-ltz v10, :cond_1d

    .line 749
    .line 750
    invoke-virtual {v2, v10}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 751
    .line 752
    .line 753
    :cond_1d
    if-eqz v17, :cond_1e

    .line 754
    .line 755
    invoke-virtual {v9, v15}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 756
    .line 757
    .line 758
    :cond_1e
    if-eqz v18, :cond_1f

    .line 759
    .line 760
    invoke-virtual {v11, v13}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 761
    .line 762
    .line 763
    :cond_1f
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 764
    .line 765
    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 766
    .line 767
    .line 768
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 769
    .line 770
    if-eqz v0, :cond_20

    .line 771
    .line 772
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 773
    .line 774
    move-object/from16 v3, v19

    .line 775
    .line 776
    invoke-virtual {v0, v3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 777
    .line 778
    .line 779
    :cond_20
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 780
    .line 781
    float-to-int v2, v7

    .line 782
    if-eq v0, v2, :cond_31

    .line 783
    .line 784
    iput v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 785
    .line 786
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/list/AAImageView;->invalidateOutline()V

    .line 787
    .line 788
    .line 789
    return-void

    .line 790
    :catchall_6
    move-exception v0

    .line 791
    goto/16 :goto_14

    .line 792
    .line 793
    :catch_6
    :goto_1a
    move-object/from16 v3, v19

    .line 794
    .line 795
    :goto_1b
    nop

    .line 796
    goto/16 :goto_17

    .line 797
    .line 798
    :catch_7
    move-object/from16 v2, p1

    .line 799
    .line 800
    move v7, v9

    .line 801
    move-object v9, v12

    .line 802
    goto :goto_1a

    .line 803
    :catchall_7
    move-exception v0

    .line 804
    move-object/from16 v2, p1

    .line 805
    .line 806
    move-object v3, v13

    .line 807
    move-object v13, v4

    .line 808
    goto/16 :goto_15

    .line 809
    .line 810
    :goto_1c
    if-ltz v10, :cond_21

    .line 811
    .line 812
    invoke-virtual {v2, v10}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 813
    .line 814
    .line 815
    :cond_21
    if-eqz v17, :cond_22

    .line 816
    .line 817
    invoke-virtual {v9, v15}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 818
    .line 819
    .line 820
    :cond_22
    if-eqz v18, :cond_23

    .line 821
    .line 822
    invoke-virtual {v11, v13}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 823
    .line 824
    .line 825
    :cond_23
    iget-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 826
    .line 827
    invoke-virtual {v9, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 828
    .line 829
    .line 830
    iget v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 831
    .line 832
    if-eqz v2, :cond_24

    .line 833
    .line 834
    iget-object v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 835
    .line 836
    invoke-virtual {v2, v3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 837
    .line 838
    .line 839
    :cond_24
    iget v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 840
    .line 841
    float-to-int v3, v7

    .line 842
    if-eq v2, v3, :cond_25

    .line 843
    .line 844
    iput v3, v1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 845
    .line 846
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/list/AAImageView;->invalidateOutline()V

    .line 847
    .line 848
    .line 849
    :cond_25
    throw v0

    .line 850
    :catch_8
    move-object/from16 v2, p1

    .line 851
    .line 852
    move-object v3, v13

    .line 853
    move-object v13, v4

    .line 854
    goto :goto_1b

    .line 855
    :goto_1d
    if-ltz v10, :cond_26

    .line 856
    .line 857
    invoke-virtual {v2, v10}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 858
    .line 859
    .line 860
    :cond_26
    if-eqz v17, :cond_27

    .line 861
    .line 862
    invoke-virtual {v9, v15}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 863
    .line 864
    .line 865
    :cond_27
    if-eqz v18, :cond_28

    .line 866
    .line 867
    invoke-virtual {v11, v13}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 868
    .line 869
    .line 870
    :cond_28
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 871
    .line 872
    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 873
    .line 874
    .line 875
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 876
    .line 877
    if-eqz v0, :cond_29

    .line 878
    .line 879
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 880
    .line 881
    invoke-virtual {v0, v3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 882
    .line 883
    .line 884
    :cond_29
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 885
    .line 886
    float-to-int v2, v7

    .line 887
    if-eq v0, v2, :cond_31

    .line 888
    .line 889
    iput v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 890
    .line 891
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/list/AAImageView;->invalidateOutline()V

    .line 892
    .line 893
    .line 894
    goto/16 :goto_20

    .line 895
    .line 896
    :goto_1e
    iget v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 897
    .line 898
    int-to-float v0, v0

    .line 899
    iget v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 900
    .line 901
    iget v5, v8, Landroid/graphics/RectF;->left:F

    .line 902
    .line 903
    iget v6, v8, Landroid/graphics/RectF;->top:F

    .line 904
    .line 905
    move v7, v5

    .line 906
    iget v5, v8, Landroid/graphics/RectF;->right:F

    .line 907
    .line 908
    iget v8, v8, Landroid/graphics/RectF;->bottom:F

    .line 909
    .line 910
    const/16 v22, 0x0

    .line 911
    .line 912
    cmpl-float v10, v0, v22

    .line 913
    .line 914
    if-eqz v10, :cond_2b

    .line 915
    .line 916
    sub-float/2addr v6, v0

    .line 917
    iget-object v10, v1, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 918
    .line 919
    if-nez v10, :cond_2a

    .line 920
    .line 921
    new-instance v10, Landroid/graphics/Matrix;

    .line 922
    .line 923
    invoke-direct {v10, v3}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 924
    .line 925
    .line 926
    iput-object v10, v1, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 927
    .line 928
    goto :goto_1f

    .line 929
    :cond_2a
    invoke-virtual {v10, v3}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 930
    .line 931
    .line 932
    :goto_1f
    neg-float v0, v0

    .line 933
    div-float v0, v0, v17

    .line 934
    .line 935
    const/4 v3, 0x0

    .line 936
    invoke-virtual {v10, v3, v0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 937
    .line 938
    .line 939
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 940
    .line 941
    if-eqz v0, :cond_2b

    .line 942
    .line 943
    invoke-virtual {v0, v10}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 944
    .line 945
    .line 946
    :cond_2b
    if-eqz v4, :cond_2f

    .line 947
    .line 948
    const/4 v3, -0x1

    .line 949
    if-ne v4, v3, :cond_2c

    .line 950
    .line 951
    :try_start_a
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 952
    .line 953
    .line 954
    move-result v0

    .line 955
    div-int/lit8 v4, v0, 0x2

    .line 956
    .line 957
    :cond_2c
    move v0, v4

    .line 958
    move v3, v7

    .line 959
    int-to-float v7, v0

    .line 960
    iget-object v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 961
    .line 962
    if-eqz v4, :cond_2d

    .line 963
    .line 964
    invoke-virtual {v2, v12, v7, v7, v11}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 965
    .line 966
    .line 967
    :cond_2d
    iget-object v4, v1, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 968
    .line 969
    if-eqz v4, :cond_2e

    .line 970
    .line 971
    move v4, v6

    .line 972
    move v6, v8

    .line 973
    move v8, v7

    .line 974
    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 975
    .line 976
    .line 977
    :cond_2e
    iget v2, v1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 978
    .line 979
    if-eq v0, v2, :cond_31

    .line 980
    .line 981
    iput v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 982
    .line 983
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/list/AAImageView;->invalidateOutline()V

    .line 984
    .line 985
    .line 986
    return-void

    .line 987
    :cond_2f
    move v4, v6

    .line 988
    move v3, v7

    .line 989
    move v6, v8

    .line 990
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 991
    .line 992
    if-eqz v0, :cond_30

    .line 993
    .line 994
    invoke-virtual {v2, v12, v11}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 995
    .line 996
    .line 997
    :cond_30
    iget-object v0, v1, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 998
    .line 999
    if-eqz v0, :cond_31

    .line 1000
    .line 1001
    move-object v7, v9

    .line 1002
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    :try_end_a
    .catch Ljava/lang/IllegalArgumentException; {:try_start_a .. :try_end_a} :catch_9

    .line 1003
    .line 1004
    .line 1005
    :catch_9
    :cond_31
    :goto_20
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onFinishTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->N:Z

    .line 6
    .line 7
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->р:Z

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-void

    .line 9
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->р:Z

    .line 11
    .line 12
    sub-int/2addr p4, p2

    .line 13
    iput p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 14
    .line 15
    sub-int/2addr p5, p3

    .line 16
    iput p5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 17
    .line 18
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 19
    .line 20
    const/4 p3, -0x1

    .line 21
    if-ne p2, p3, :cond_2

    .line 22
    .line 23
    div-int/lit8 p5, p5, 0x2

    .line 24
    .line 25
    iput p5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 26
    .line 27
    :cond_2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/list/AAImageView;->А(Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onMeasure(II)V
    .locals 7

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->o:I

    .line 14
    .line 15
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->C:I

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->o:I

    .line 21
    .line 22
    iget v2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->C:I

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    if-gtz v0, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    :cond_1
    if-gtz v2, :cond_2

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    add-int/2addr v3, v4

    .line 48
    add-int/2addr v3, v0

    .line 49
    add-int/2addr v5, v6

    .line 50
    add-int/2addr v5, v2

    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v0, p1, v1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-static {v2, p2, v1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onStartTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->N:Z

    .line 6
    .line 7
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/view/View;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " mBoundPos="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->Q:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " mBoundId="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->I:J

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, " mBoundType="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->G:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, " mCornerRadius="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->y:I

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, " mRadiusType="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->H:I

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, " mBitmapWrapper="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public final v0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->d0:Lׅ/К;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/e5;->A()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1, v1}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final x(Landroid/graphics/Bitmap;Lׅ/ah;I)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    sget v0, Lcom/maxmpz/widget/player/list/AAImageView;->e0:I

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    move p3, v0

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/player/list/AAImageView;->K(Z)V

    .line 20
    .line 21
    .line 22
    :cond_2
    const/16 v0, 0xff

    .line 23
    .line 24
    iget-object v3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->О:Landroid/graphics/RectF;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    iget-object v6, p0, Lcom/maxmpz/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 29
    .line 30
    if-eqz p3, :cond_6

    .line 31
    .line 32
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 33
    .line 34
    .line 35
    const/4 v7, 0x3

    .line 36
    if-ne p3, v7, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAImageView;->К()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    invoke-virtual {v6}, Landroid/graphics/Paint;->getAlpha()I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    iget-object v9, p0, Lcom/maxmpz/widget/player/list/AAImageView;->E:Landroid/graphics/Paint;

    .line 47
    .line 48
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 49
    .line 50
    .line 51
    iget-object v8, p0, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 52
    .line 53
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6}, Landroid/graphics/Paint;->getColorFilter()Landroid/graphics/ColorFilter;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 61
    .line 62
    .line 63
    iget-object v8, p0, Lcom/maxmpz/widget/player/list/AAImageView;->z:Landroid/graphics/RectF;

    .line 64
    .line 65
    iget-object v9, p0, Lcom/maxmpz/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 66
    .line 67
    invoke-virtual {v8, v9}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 68
    .line 69
    .line 70
    iget-object v8, p0, Lcom/maxmpz/widget/player/list/AAImageView;->D:Landroid/graphics/RectF;

    .line 71
    .line 72
    invoke-virtual {v8, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    iput-object v5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 76
    .line 77
    iget-object v8, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 78
    .line 79
    iput-object v8, p0, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 80
    .line 81
    if-ne p3, v7, :cond_4

    .line 82
    .line 83
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v4}, Landroid/view/View;->setAlpha(F)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 91
    .line 92
    .line 93
    :goto_1
    iput p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->M:I

    .line 94
    .line 95
    iget-boolean p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->W:Z

    .line 96
    .line 97
    if-eqz p3, :cond_5

    .line 98
    .line 99
    const-wide/16 v7, 0x12c

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    const-wide/16 v7, 0xc8

    .line 103
    .line 104
    :goto_2
    iget-object p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->d0:Lׅ/К;

    .line 105
    .line 106
    invoke-virtual {p3, v7, v8}, Lׅ/e5;->X(J)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_6
    iget-object p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 111
    .line 112
    if-eqz p3, :cond_7

    .line 113
    .line 114
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAImageView;->К()V

    .line 115
    .line 116
    .line 117
    :cond_7
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 118
    .line 119
    .line 120
    const/high16 p3, 0x3f800000    # 1.0f

    .line 121
    .line 122
    invoke-virtual {p0, p3}, Landroid/view/View;->setAlpha(F)V

    .line 123
    .line 124
    .line 125
    :goto_3
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 126
    .line 127
    iput-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 128
    .line 129
    if-eqz p1, :cond_8

    .line 130
    .line 131
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->o:I

    .line 136
    .line 137
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->C:I

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_8
    iput v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->o:I

    .line 145
    .line 146
    iput v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->C:I

    .line 147
    .line 148
    :goto_4
    iget p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->o:I

    .line 149
    .line 150
    int-to-float p1, p1

    .line 151
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->C:I

    .line 152
    .line 153
    int-to-float p2, p2

    .line 154
    invoke-virtual {v3, v4, v4, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 155
    .line 156
    .line 157
    iput-object v5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->q:Landroid/graphics/ComposeShader;

    .line 158
    .line 159
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 160
    .line 161
    if-eqz p1, :cond_a

    .line 162
    .line 163
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_9

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_9
    new-instance p1, Landroid/graphics/BitmapShader;

    .line 171
    .line 172
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 173
    .line 174
    sget-object p3, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 175
    .line 176
    invoke-direct {p1, p2, p3, p3}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 180
    .line 181
    .line 182
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 183
    .line 184
    goto :goto_6

    .line 185
    :cond_a
    :goto_5
    iput-object v5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 186
    .line 187
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 188
    .line 189
    .line 190
    :goto_6
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/list/AAImageView;->А(Z)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 194
    .line 195
    .line 196
    return v2
.end method

.method public final y(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->P:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->P:I

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/list/AAImageView;->А(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final А(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->р:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->О:Landroid/graphics/RectF;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 20
    .line 21
    iget-object v4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    .line 22
    .line 23
    invoke-virtual {p0, v3, v1, v4, v2}, Lcom/maxmpz/widget/player/list/AAImageView;->Н(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;Lׅ/ah;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v4}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 27
    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->b:Landroid/graphics/Matrix;

    .line 36
    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    new-instance p1, Landroid/graphics/Matrix;

    .line 40
    .line 41
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->b:Landroid/graphics/Matrix;

    .line 45
    .line 46
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->b:Landroid/graphics/Matrix;

    .line 47
    .line 48
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->x:Lׅ/ah;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->z:Landroid/graphics/RectF;

    .line 51
    .line 52
    iget-object v2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->D:Landroid/graphics/RectF;

    .line 53
    .line 54
    invoke-virtual {p0, v1, v2, p1, v0}, Lcom/maxmpz/widget/player/list/AAImageView;->Н(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;Lׅ/ah;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->E:Landroid/graphics/Paint;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/graphics/Paint;->getShader()Landroid/graphics/Shader;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->b:Landroid/graphics/Matrix;

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAImageView;->invalidateOutline()V

    .line 71
    .line 72
    .line 73
    :cond_4
    :goto_0
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->q:Landroid/graphics/ComposeShader;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->c:Landroid/graphics/Paint;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 13
    .line 14
    .line 15
    const/16 v2, 0xff

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 21
    .line 22
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->M:I

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->d0:Lׅ/К;

    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final К()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAImageView;->В()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->F:Lׅ/j;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, v1, Lׅ/j;->B:Lׅ/i;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lׅ/i;->О(Lׅ/ah;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->A:Lׅ/ah;

    .line 23
    .line 24
    :cond_2
    return-void
.end method

.method public final Н(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;Lׅ/ah;)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 6
    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/graphics/RectF;->width()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    cmpg-float v0, v0, v1

    .line 15
    .line 16
    if-lez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    cmpg-float v0, v0, v1

    .line 23
    .line 24
    if-gtz v0, :cond_1

    .line 25
    .line 26
    :cond_0
    move-object v2, p1

    .line 27
    move-object v4, p3

    .line 28
    goto/16 :goto_5

    .line 29
    .line 30
    :cond_1
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 31
    .line 32
    int-to-float v5, v0

    .line 33
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 34
    .line 35
    int-to-float v6, v0

    .line 36
    iget v7, p0, Lcom/maxmpz/widget/player/list/AAImageView;->P:I

    .line 37
    .line 38
    const/4 v8, 0x1

    .line 39
    move-object v2, p1

    .line 40
    move-object v3, p2

    .line 41
    move-object v4, p3

    .line 42
    invoke-static/range {v2 .. v8}, Lcom/maxmpz/widget/player/list/AAImageView;->H(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;FFIZ)V

    .line 43
    .line 44
    .line 45
    iget p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 46
    .line 47
    cmpl-float p2, p1, v1

    .line 48
    .line 49
    if-nez p2, :cond_2

    .line 50
    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :cond_2
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->h:F

    .line 54
    .line 55
    cmpl-float p2, p2, v1

    .line 56
    .line 57
    if-ltz p2, :cond_3

    .line 58
    .line 59
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 60
    .line 61
    int-to-float p2, p2

    .line 62
    iget p3, v2, Landroid/graphics/RectF;->bottom:F

    .line 63
    .line 64
    sub-float/2addr p2, p3

    .line 65
    mul-float p2, p2, p1

    .line 66
    .line 67
    cmpl-float p1, p2, v1

    .line 68
    .line 69
    if-lez p1, :cond_b

    .line 70
    .line 71
    invoke-virtual {v2, v1, p2}, Landroid/graphics/RectF;->offset(FF)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, v1, p2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->j:Lׅ/ep0;

    .line 79
    .line 80
    if-nez p1, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    const p2, 0x7f0d0207

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    instance-of p2, p1, Lׅ/fp0;

    .line 94
    .line 95
    if-eqz p2, :cond_4

    .line 96
    .line 97
    check-cast p1, Lׅ/fp0;

    .line 98
    .line 99
    check-cast p1, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 100
    .line 101
    iget-object p1, p1, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 102
    .line 103
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->j:Lׅ/ep0;

    .line 104
    .line 105
    :cond_4
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->j:Lׅ/ep0;

    .line 106
    .line 107
    if-eqz p1, :cond_b

    .line 108
    .line 109
    iget-boolean p2, p1, Lׅ/ep0;->В:Z

    .line 110
    .line 111
    if-nez p2, :cond_5

    .line 112
    .line 113
    goto/16 :goto_4

    .line 114
    .line 115
    :cond_5
    iget p2, p1, Lׅ/ep0;->х:I

    .line 116
    .line 117
    if-lez p2, :cond_6

    .line 118
    .line 119
    iget p3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->о:I

    .line 120
    .line 121
    int-to-float p3, p3

    .line 122
    iget p1, p1, Lׅ/ep0;->A:I

    .line 123
    .line 124
    int-to-float p1, p1

    .line 125
    mul-float p3, p3, p1

    .line 126
    .line 127
    int-to-float p1, p2

    .line 128
    div-float/2addr p3, p1

    .line 129
    goto :goto_0

    .line 130
    :cond_6
    const/4 p3, 0x0

    .line 131
    :goto_0
    const/high16 p1, 0x40000000    # 2.0f

    .line 132
    .line 133
    if-eqz p4, :cond_7

    .line 134
    .line 135
    invoke-virtual {p4}, Lׅ/ah;->Х()Z

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    if-eqz p2, :cond_7

    .line 140
    .line 141
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 142
    .line 143
    int-to-float p2, p2

    .line 144
    invoke-static {p2, p3}, Ljava/lang/Math;->min(FF)F

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 149
    .line 150
    .line 151
    move-result p4

    .line 152
    div-float p4, p2, p4

    .line 153
    .line 154
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    div-float/2addr p2, v0

    .line 159
    invoke-static {p4, p2}, Ljava/lang/Math;->min(FF)F

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    iget p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 164
    .line 165
    int-to-float p4, p4

    .line 166
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    mul-float v0, v0, p2

    .line 171
    .line 172
    sub-float/2addr p4, v0

    .line 173
    div-float v1, p4, p1

    .line 174
    .line 175
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 176
    .line 177
    .line 178
    move-result p4

    .line 179
    mul-float p4, p4, p2

    .line 180
    .line 181
    sub-float/2addr p3, p4

    .line 182
    div-float p1, p3, p1

    .line 183
    .line 184
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 185
    .line 186
    .line 187
    move-result p3

    .line 188
    mul-float p3, p3, p2

    .line 189
    .line 190
    add-float/2addr p3, v1

    .line 191
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 192
    .line 193
    .line 194
    move-result p4

    .line 195
    mul-float p4, p4, p2

    .line 196
    .line 197
    add-float/2addr p4, p1

    .line 198
    move v0, v1

    .line 199
    goto :goto_3

    .line 200
    :cond_7
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 201
    .line 202
    .line 203
    move-result p2

    .line 204
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 205
    .line 206
    .line 207
    move-result p4

    .line 208
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 209
    .line 210
    int-to-float v0, v0

    .line 211
    cmpg-float v5, p2, v1

    .line 212
    .line 213
    if-lez v5, :cond_9

    .line 214
    .line 215
    cmpg-float v5, p4, v1

    .line 216
    .line 217
    if-lez v5, :cond_9

    .line 218
    .line 219
    cmpg-float v5, v0, v1

    .line 220
    .line 221
    if-lez v5, :cond_9

    .line 222
    .line 223
    cmpg-float v5, p3, v1

    .line 224
    .line 225
    if-gtz v5, :cond_8

    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_8
    div-float/2addr v0, p2

    .line 229
    div-float p2, p3, p4

    .line 230
    .line 231
    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    .line 232
    .line 233
    .line 234
    move-result p2

    .line 235
    goto :goto_2

    .line 236
    :cond_9
    :goto_1
    const/4 p2, 0x0

    .line 237
    :goto_2
    iget p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 238
    .line 239
    int-to-float p4, p4

    .line 240
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    mul-float v0, v0, p2

    .line 245
    .line 246
    sub-float/2addr p4, v0

    .line 247
    div-float p1, p4, p1

    .line 248
    .line 249
    iget p4, p0, Lcom/maxmpz/widget/player/list/AAImageView;->O:I

    .line 250
    .line 251
    int-to-float p4, p4

    .line 252
    move v0, p4

    .line 253
    move p4, p3

    .line 254
    move p3, v0

    .line 255
    move v1, p1

    .line 256
    const/4 p1, 0x0

    .line 257
    const/4 v0, 0x0

    .line 258
    :goto_3
    iget v3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 259
    .line 260
    iget-object v5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->e:[F

    .line 261
    .line 262
    if-nez v5, :cond_a

    .line 263
    .line 264
    const/16 v5, 0x9

    .line 265
    .line 266
    new-array v5, v5, [F

    .line 267
    .line 268
    iput-object v5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->e:[F

    .line 269
    .line 270
    :cond_a
    iget-object v5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->e:[F

    .line 271
    .line 272
    invoke-virtual {v4, v5}, Landroid/graphics/Matrix;->getValues([F)V

    .line 273
    .line 274
    .line 275
    iget-object v5, p0, Lcom/maxmpz/widget/player/list/AAImageView;->e:[F

    .line 276
    .line 277
    const/4 v6, 0x0

    .line 278
    aget v7, v5, v6

    .line 279
    .line 280
    invoke-static {p2, v7, v3, v7}, Lׅ/hw1;->X(FFFF)F

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    aput v7, v5, v6

    .line 285
    .line 286
    const/4 v6, 0x4

    .line 287
    aget v7, v5, v6

    .line 288
    .line 289
    invoke-static {p2, v7, v3, v7}, Lׅ/hw1;->X(FFFF)F

    .line 290
    .line 291
    .line 292
    move-result p2

    .line 293
    aput p2, v5, v6

    .line 294
    .line 295
    const/4 p2, 0x2

    .line 296
    aget v6, v5, p2

    .line 297
    .line 298
    invoke-static {v1, v6, v3, v6}, Lׅ/hw1;->X(FFFF)F

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    aput v1, v5, p2

    .line 303
    .line 304
    const/4 p2, 0x5

    .line 305
    aget v1, v5, p2

    .line 306
    .line 307
    invoke-static {p1, v1, v3, v1}, Lׅ/hw1;->X(FFFF)F

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    aput v1, v5, p2

    .line 312
    .line 313
    invoke-virtual {v4, v5}, Landroid/graphics/Matrix;->setValues([F)V

    .line 314
    .line 315
    .line 316
    iget p2, v2, Landroid/graphics/RectF;->left:F

    .line 317
    .line 318
    invoke-static {v0, p2, v3, p2}, Lׅ/hw1;->X(FFFF)F

    .line 319
    .line 320
    .line 321
    move-result p2

    .line 322
    iget v0, v2, Landroid/graphics/RectF;->top:F

    .line 323
    .line 324
    invoke-static {p1, v0, v3, v0}, Lׅ/hw1;->X(FFFF)F

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    iget v0, v2, Landroid/graphics/RectF;->right:F

    .line 329
    .line 330
    invoke-static {p3, v0, v3, v0}, Lׅ/hw1;->X(FFFF)F

    .line 331
    .line 332
    .line 333
    move-result p3

    .line 334
    iget v0, v2, Landroid/graphics/RectF;->bottom:F

    .line 335
    .line 336
    invoke-static {p4, v0, v3, v0}, Lׅ/hw1;->X(FFFF)F

    .line 337
    .line 338
    .line 339
    move-result p4

    .line 340
    invoke-virtual {v2, p2, p1, p3, p4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 341
    .line 342
    .line 343
    :cond_b
    :goto_4
    return-void

    .line 344
    :goto_5
    invoke-virtual {v2}, Landroid/graphics/RectF;->setEmpty()V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v4}, Landroid/graphics/Matrix;->reset()V

    .line 348
    .line 349
    .line 350
    return-void
.end method

.method public final Х(FF)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->h:F

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    cmpl-float v0, v0, p1

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->h:F

    .line 12
    .line 13
    iget p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 14
    .line 15
    const/high16 v2, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-static {v2, p2}, Ljava/lang/Math;->min(FF)F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-static {v2, p2}, Ljava/lang/Math;->max(FF)F

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    iget v3, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 27
    .line 28
    cmpl-float v3, v3, p2

    .line 29
    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iput p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/list/AAImageView;->А(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 39
    .line 40
    .line 41
    :goto_1
    if-eqz v0, :cond_2

    .line 42
    .line 43
    cmpl-float p2, p1, v2

    .line 44
    .line 45
    if-lez p2, :cond_2

    .line 46
    .line 47
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 48
    .line 49
    cmpl-float p1, p1, p2

    .line 50
    .line 51
    if-nez p1, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/list/AAImageView;->А(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public final у(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->с:Landroid/graphics/Matrix;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 6
    .line 7
    if-nez v1, :cond_2

    .line 8
    .line 9
    new-instance v1, Landroid/graphics/Matrix;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->a:Landroid/graphics/Matrix;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->С:Landroid/graphics/BitmapShader;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->c0:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_0
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAImageView;->c0:Z

    .line 39
    .line 40
    return-void
.end method
