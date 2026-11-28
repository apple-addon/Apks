.class public final Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;
.super Landroid/view/View;
.source "_"


# static fields
.field public static final synthetic B:I


# instance fields
.field public a:Z

.field public b:Lkotlin/jvm/functions/Function1;

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:F

.field public final h:F

.field public final i:F

.field public final j:F

.field public final k:F

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Paint;

.field public final n:Landroid/graphics/Paint;

.field public final o:Landroid/animation/ArgbEvaluator;

.field public final p:Landroid/graphics/RectF;

.field public q:F

.field public r:F

.field public s:F

.field public t:F

.field public u:F

.field public v:F

.field public w:Z

.field public x:F

.field public final y:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView$a;

.field public z:Landroid/animation/ObjectAnimator;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    sget p2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_surface_accent:I

    invoke-static {p1, p2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;I)I

    move-result p2

    iput p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->c:I

    .line 6
    sget p2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_icon_tertiary:I

    invoke-static {p1, p2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;I)I

    move-result p2

    iput p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->d:I

    .line 7
    sget p2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_stroke_monochrome:I

    invoke-static {p1, p2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;I)I

    move-result p2

    iput p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->e:I

    .line 8
    sget p2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_icon_tertiary:I

    invoke-static {p1, p2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;I)I

    move-result p1

    iput p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->f:I

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 p2, 0x40000000    # 2.0f

    mul-float p1, p1, p2

    .line 10
    iput p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->g:F

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x40800000    # 4.0f

    mul-float p3, p3, v0

    .line 12
    iput p3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->h:F

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x41800000    # 16.0f

    mul-float p3, p3, v0

    div-float/2addr p3, p2

    .line 14
    iput p3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->i:F

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    const/high16 v1, 0x41a80000    # 21.0f

    mul-float v0, v0, v1

    div-float/2addr v0, p2

    .line 16
    iput v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->j:F

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x41000000    # 8.0f

    mul-float p2, p2, v0

    .line 18
    iput p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->k:F

    .line 19
    new-instance p2, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->l:Landroid/graphics/Paint;

    .line 20
    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 21
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 22
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 23
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->m:Landroid/graphics/Paint;

    .line 24
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->n:Landroid/graphics/Paint;

    .line 25
    new-instance p1, Landroid/animation/ArgbEvaluator;

    invoke-direct {p1}, Landroid/animation/ArgbEvaluator;-><init>()V

    iput-object p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->o:Landroid/animation/ArgbEvaluator;

    .line 26
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->p:Landroid/graphics/RectF;

    .line 27
    iput p3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->s:F

    .line 28
    new-instance p1, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView$a;

    invoke-direct {p1}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView$a;-><init>()V

    iput-object p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->y:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView$a;

    .line 29
    new-instance p1, Lׅ/bd;

    const/4 p2, 0x2

    invoke-direct {p1, p2, p0}, Lׅ/bd;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result p1

    if-eqz p1, :cond_0

    const/high16 p1, 0x3f800000    # 1.0f

    goto :goto_0

    :cond_0
    const p1, 0x3ecccccd    # 0.4f

    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static final synthetic a(Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->В(F)V

    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;Landroid/view/View;)V
    .locals 0

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->b:Lkotlin/jvm/functions/Function1;

    if-eqz p1, :cond_0

    iget-boolean p0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->a:Z

    xor-int/lit8 p0, p0, 0x1

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method


# virtual methods
.method public final a(IIF)I
    .locals 2

    .line 3
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    const/16 v1, 0xff

    if-nez v0, :cond_0

    int-to-float p1, v1

    mul-float p3, p3, p1

    float-to-int p1, p3

    invoke-static {p2, p1}, Lׅ/pm;->x(II)I

    move-result p1

    return p1

    .line 4
    :cond_0
    invoke-static {p2}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    if-nez v0, :cond_1

    const/4 p2, 0x1

    int-to-float p2, p2

    sub-float/2addr p2, p3

    int-to-float p3, v1

    mul-float p2, p2, p3

    float-to-int p2, p2

    invoke-static {p1, p2}, Lׅ/pm;->x(II)I

    move-result p1

    return p1

    .line 5
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->o:Landroid/animation/ArgbEvaluator;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p3, p1, p2}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type kotlin.Int"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1
.end method

.method public final getChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getListener()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->b:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->w:Z

    .line 6
    .line 7
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->z:Landroid/animation/ObjectAnimator;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->z:Landroid/animation/ObjectAnimator;

    .line 16
    .line 17
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    const-string v0, "canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->l:Landroid/graphics/Paint;

    .line 7
    .line 8
    iget v1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->c:I

    .line 9
    .line 10
    iget v2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->x:F

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {p0, v3, v1, v2}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->a(IIF)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->p:Landroid/graphics/RectF;

    .line 21
    .line 22
    iget v1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->t:F

    .line 23
    .line 24
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->l:Landroid/graphics/Paint;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->m:Landroid/graphics/Paint;

    .line 30
    .line 31
    iget v1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->d:I

    .line 32
    .line 33
    iget v2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->x:F

    .line 34
    .line 35
    invoke-virtual {p0, v1, v3, v2}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->a(IIF)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->p:Landroid/graphics/RectF;

    .line 43
    .line 44
    iget v1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->t:F

    .line 45
    .line 46
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->m:Landroid/graphics/Paint;

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->n:Landroid/graphics/Paint;

    .line 52
    .line 53
    iget v1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->f:I

    .line 54
    .line 55
    iget v2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->e:I

    .line 56
    .line 57
    iget v3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->x:F

    .line 58
    .line 59
    invoke-virtual {p0, v1, v2, v3}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->a(IIF)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 64
    .line 65
    .line 66
    iget v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->q:F

    .line 67
    .line 68
    iget v1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->r:F

    .line 69
    .line 70
    iget v2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->s:F

    .line 71
    .line 72
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->n:Landroid/graphics/Paint;

    .line 73
    .line 74
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    const/4 p2, 0x1

    .line 6
    iput-boolean p2, p1, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->w:Z

    .line 7
    .line 8
    return-void
.end method

.method public final onMeasure(II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_switch_width:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0, p1}, Landroid/view/View;->resolveSize(II)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget v1, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_switch_height:I

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {v0, p2}, Landroid/view/View;->resolveSize(II)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 2

    .line 1
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->p:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget p4, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->g:F

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    int-to-float v0, v0

    .line 7
    div-float/2addr p4, v0

    .line 8
    int-to-float p1, p1

    .line 9
    sub-float v0, p1, p4

    .line 10
    .line 11
    int-to-float p2, p2

    .line 12
    sub-float v1, p2, p4

    .line 13
    .line 14
    invoke-virtual {p3, p4, p4, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 15
    .line 16
    .line 17
    const/high16 p3, 0x40000000    # 2.0f

    .line 18
    .line 19
    div-float/2addr p2, p3

    .line 20
    iput p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->t:F

    .line 21
    .line 22
    iput p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->r:F

    .line 23
    .line 24
    iget p2, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->i:F

    .line 25
    .line 26
    iget p3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->k:F

    .line 27
    .line 28
    add-float/2addr p3, p2

    .line 29
    iput p3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->u:F

    .line 30
    .line 31
    iget p4, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->h:F

    .line 32
    .line 33
    iget v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->g:F

    .line 34
    .line 35
    add-float/2addr p4, v0

    .line 36
    iget v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->j:F

    .line 37
    .line 38
    add-float/2addr p4, v0

    .line 39
    sub-float/2addr p1, p4

    .line 40
    iput p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->v:F

    .line 41
    .line 42
    sub-float/2addr v0, p2

    .line 43
    iget p4, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->x:F

    .line 44
    .line 45
    mul-float v0, v0, p4

    .line 46
    .line 47
    add-float/2addr v0, p2

    .line 48
    iput v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->s:F

    .line 49
    .line 50
    invoke-static {p1, p3, p4, p3}, Lׅ/hw1;->X(FFFF)F

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    iput p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->q:F

    .line 55
    .line 56
    return-void
.end method

.method public final setChecked(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->a:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->a:Z

    .line 7
    .line 8
    iget-boolean v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->w:Z

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/high16 v2, 0x3f800000    # 1.0f

    .line 12
    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->z:Landroid/animation/ObjectAnimator;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->y:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView$a;

    .line 23
    .line 24
    iget v3, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->x:F

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    const/high16 v1, 0x3f800000    # 1.0f

    .line 29
    .line 30
    :cond_2
    const/4 p1, 0x2

    .line 31
    new-array p1, p1, [F

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    aput v3, p1, v2

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    aput v1, p1, v2

    .line 38
    .line 39
    invoke-static {p0, v0, p1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-wide/16 v0, 0xc8

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 46
    .line 47
    .line 48
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 49
    .line 50
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->z:Landroid/animation/ObjectAnimator;

    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->z:Landroid/animation/ObjectAnimator;

    .line 63
    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 67
    .line 68
    .line 69
    :cond_4
    const/4 v0, 0x0

    .line 70
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->z:Landroid/animation/ObjectAnimator;

    .line 71
    .line 72
    if-eqz p1, :cond_5

    .line 73
    .line 74
    const/high16 v1, 0x3f800000    # 1.0f

    .line 75
    .line 76
    :cond_5
    invoke-virtual {p0, v1}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->В(F)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final setEnabled(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/high16 p1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const p1, 0x3ecccccd    # 0.4f

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final setListener(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->b:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-void
.end method

.method public final synthetic В(F)V
    .locals 2

    .line 1
    iput p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->x:F

    .line 2
    .line 3
    iget v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->i:F

    .line 4
    .line 5
    iget v1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->j:F

    .line 6
    .line 7
    invoke-static {v1, v0, p1, v0}, Lׅ/hw1;->X(FFFF)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->s:F

    .line 12
    .line 13
    iget v0, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->u:F

    .line 14
    .line 15
    iget v1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->v:F

    .line 16
    .line 17
    invoke-static {v1, v0, p1, v0}, Lׅ/hw1;->X(FFFF)F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->q:F

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
