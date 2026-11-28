.class public final Lru/rustore/sdk/pay/internal/g8;
.super Lׅ/qh;
.source "_"


# instance fields
.field public final a:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lׅ/qh;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lru/rustore/sdk/pay/internal/g8$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/g8$a;-><init>(Lru/rustore/sdk/pay/internal/g8;)V

    .line 7
    .line 8
    .line 9
    const-class v1, Lru/rustore/sdk/pay/internal/l8;

    .line 10
    .line 11
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lru/rustore/sdk/pay/internal/g8$b;

    .line 16
    .line 17
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/g8$b;-><init>(Lru/rustore/sdk/pay/internal/g8$a;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-static {p0, v1, v2, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/g8;->a:Lkotlin/Lazy;

    .line 26
    .line 27
    return-void
.end method

.method public static a(Landroid/view/View;)I
    .locals 2

    .line 20
    new-instance v0, Lkotlin/jvm/internal/Ref$IntRef;

    .line 21
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    new-instance v1, Lׅ/zb2;

    invoke-direct {v1, v0, p0}, Lׅ/zb2;-><init>(Lkotlin/jvm/internal/Ref$IntRef;Landroid/view/View;)V

    invoke-virtual {p0, v1}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    .line 24
    iget p0, v0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    return p0
.end method

.method public static final a(Lkotlin/jvm/internal/Ref$IntRef;Landroid/view/View;Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    const-string v0, "<anonymous parameter 0>"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "insets"

    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-lt p2, v0, :cond_0

    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object p1

    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, Lׅ/jc;->Н(Landroid/graphics/Insets;)I

    move-result p1

    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/view/WindowInsets;->getStableInsetTop()I

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 28
    :goto_0
    iput p1, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    return-object p3
.end method

.method public static a()Lru/rustore/sdk/pay/internal/an;
    .locals 4

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->o:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/an;

    return-object v0

    .line 3
    :cond_0
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    const-string v1, "To get an instance of the RuStorePayClient, you must first initialize it"

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/g8;Landroid/content/DialogInterface;)V
    .locals 5

    .line 4
    instance-of v0, p1, Lׅ/ph;

    if-eqz v0, :cond_0

    check-cast p1, Lׅ/ph;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_root_bottom_sheet:I

    invoke-virtual {p1, v0}, Lׅ/w6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 6
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/g8;->a(Landroid/view/View;)I

    move-result v0

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    sub-int/2addr v1, v0

    int-to-double v0, v1

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double v0, v0, v2

    double-to-int v0, v0

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget v1, v1, Landroid/content/res/Configuration;->orientation:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-double v1, p0

    const-wide v3, 0x3fe6666666666666L    # 0.7

    mul-double v1, v1, v3

    double-to-int p0, v1

    goto :goto_1

    .line 10
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 11
    :goto_1
    iget-object v1, p1, Lׅ/ph;->K:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-nez v1, :cond_2

    .line 12
    invoke-virtual {p1}, Lׅ/ph;->х()V

    .line 13
    :cond_2
    iget-object p1, p1, Lׅ/ph;->K:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->a(I)V

    const/4 v1, 0x1

    .line 15
    invoke-virtual {p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->с(Z)V

    .line 16
    iput p0, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->у:I

    .line 17
    iput v0, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->К:I

    const/4 p0, 0x3

    .line 18
    invoke-virtual {p1, p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b(I)V

    .line 19
    iput-boolean v1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f:Z

    :cond_3
    return-void
.end method

.method public static final b(Lru/rustore/sdk/pay/internal/g8;Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/g8;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lru/rustore/sdk/pay/internal/l8;

    .line 8
    .line 9
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 10
    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->s3:Lkotlin/Lazy;

    .line 12
    .line 13
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lru/rustore/sdk/pay/internal/n;

    .line 18
    .line 19
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 20
    .line 21
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/m$a;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 27
    .line 28
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 35
    .line 36
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 37
    .line 38
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 39
    .line 40
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 41
    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 45
    .line 46
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 47
    .line 48
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lru/rustore/sdk/pay/internal/r9;

    .line 53
    .line 54
    const/4 v0, 0x3

    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-static {v1, v1, v0, v1, p1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 61
    .line 62
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    new-instance v0, Lru/rustore/sdk/pay/internal/j8;

    .line 67
    .line 68
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/j8;-><init>(Lru/rustore/sdk/pay/internal/l8;)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lru/rustore/sdk/pay/internal/k8;

    .line 72
    .line 73
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/k8;-><init>(Lru/rustore/sdk/pay/internal/l8;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0, v1}, Lru/rustore/sdk/pay/internal/l8;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    sget-object v0, Lru/rustore/sdk/pay/internal/h8;->a:Lru/rustore/sdk/pay/internal/h8;

    .line 80
    .line 81
    sget-object v1, Lru/rustore/sdk/pay/internal/i8;->a:Lru/rustore/sdk/pay/internal/i8;

    .line 82
    .line 83
    invoke-virtual {p1, v0, v1}, Lru/rustore/sdk/pay/internal/l8;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lru/rustore/sdk/pay/internal/ej;

    .line 88
    .line 89
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 90
    .line 91
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->s3:Lkotlin/Lazy;

    .line 92
    .line 93
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lru/rustore/sdk/pay/internal/n;

    .line 98
    .line 99
    new-instance v1, Lru/rustore/sdk/pay/internal/m$a;

    .line 100
    .line 101
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/m$a;-><init>(Lru/rustore/sdk/pay/internal/ej;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iput-object v1, p1, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 108
    .line 109
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireActivity()Lׅ/f60;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 114
    .line 115
    .line 116
    return-void
.end method


# virtual methods
.method public final getTheme()I
    .locals 1

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$style;->SdkPayBottomSheetDialogTheme:I

    .line 2
    .line 3
    return v0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Lru/rustore/sdk/pay/R$layout;->sdk_pay_initial_bottom_sheet_layout:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 3
    .line 4
    invoke-static {}, Lru/rustore/sdk/pay/internal/g8;->a()Lru/rustore/sdk/pay/internal/an;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/an;->b:Lru/rustore/sdk/pay/internal/g8;

    .line 10
    .line 11
    return-void
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lׅ/mt;->onDismiss(Landroid/content/DialogInterface;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/g8;->a:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lru/rustore/sdk/pay/internal/l8;

    .line 16
    .line 17
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 18
    .line 19
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->s3:Lkotlin/Lazy;

    .line 20
    .line 21
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lru/rustore/sdk/pay/internal/n;

    .line 26
    .line 27
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 28
    .line 29
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/m$a;

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    check-cast v0, Lru/rustore/sdk/pay/internal/m$a;

    .line 34
    .line 35
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/m$a;->a:Lru/rustore/sdk/pay/internal/ej;

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lru/rustore/sdk/pay/internal/l8;->a(Lru/rustore/sdk/pay/internal/ej;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/m$b;

    .line 42
    .line 43
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 44
    .line 45
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->r3:Lkotlin/Lazy;

    .line 46
    .line 47
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lru/rustore/sdk/pay/internal/xc;

    .line 52
    .line 53
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/xc;->a:Lru/rustore/sdk/pay/internal/wc;

    .line 54
    .line 55
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/wc;->a:Lru/rustore/sdk/pay/internal/vc;

    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    instance-of v0, v1, Lru/rustore/sdk/pay/internal/vc$f;

    .line 60
    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    instance-of v0, v1, Lru/rustore/sdk/pay/internal/vc$e;

    .line 64
    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 69
    .line 70
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 71
    .line 72
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 77
    .line 78
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 79
    .line 80
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 81
    .line 82
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 83
    .line 84
    if-nez v0, :cond_2

    .line 85
    .line 86
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 87
    .line 88
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 89
    .line 90
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lru/rustore/sdk/pay/internal/r9;

    .line 95
    .line 96
    const/4 v0, 0x3

    .line 97
    const/4 v1, 0x0

    .line 98
    invoke-static {v1, v1, v0, v1, p1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 103
    .line 104
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    sget-object v0, Lru/rustore/sdk/pay/internal/h8;->a:Lru/rustore/sdk/pay/internal/h8;

    .line 109
    .line 110
    sget-object v1, Lru/rustore/sdk/pay/internal/i8;->a:Lru/rustore/sdk/pay/internal/i8;

    .line 111
    .line 112
    invoke-virtual {p1, v0, v1}, Lru/rustore/sdk/pay/internal/l8;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Lru/rustore/sdk/pay/internal/ej;

    .line 117
    .line 118
    invoke-virtual {p1, v0}, Lru/rustore/sdk/pay/internal/l8;->a(Lru/rustore/sdk/pay/internal/ej;)V

    .line 119
    .line 120
    .line 121
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireActivity()Lׅ/f60;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_9

    .line 7
    .line 8
    invoke-static {}, Lru/rustore/sdk/pay/internal/g8;->a()Lru/rustore/sdk/pay/internal/an;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iput-object p0, p1, Lru/rustore/sdk/pay/internal/an;->b:Lru/rustore/sdk/pay/internal/g8;

    .line 16
    .line 17
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 p2, 0x21

    .line 20
    .line 21
    const-string v0, "PAYMENT_TYPE_TAG"

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-lt p1, p2, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    const-class p2, Lru/rustore/sdk/pay/internal/vc;

    .line 31
    .line 32
    invoke-virtual {p1, v0, p2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lru/rustore/sdk/pay/internal/vc;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    iget-object p1, p0, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move-object p1, v1

    .line 49
    :goto_0
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc;

    .line 50
    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    check-cast p1, Lru/rustore/sdk/pay/internal/vc;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move-object p1, v1

    .line 57
    :goto_1
    iget-object p2, p0, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 58
    .line 59
    if-eqz p2, :cond_3

    .line 60
    .line 61
    const-string v0, "START_DESTINATION_TAG"

    .line 62
    .line 63
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    :cond_3
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$c;

    .line 68
    .line 69
    if-nez p2, :cond_5

    .line 70
    .line 71
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$d;

    .line 72
    .line 73
    if-nez p2, :cond_5

    .line 74
    .line 75
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$g;

    .line 76
    .line 77
    if-nez p2, :cond_5

    .line 78
    .line 79
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$b;

    .line 80
    .line 81
    if-nez p2, :cond_5

    .line 82
    .line 83
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/vc$a;

    .line 84
    .line 85
    if-nez p2, :cond_5

    .line 86
    .line 87
    if-nez p1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    const/4 p2, 0x0

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    :goto_2
    const/4 p2, 0x1

    .line 93
    :goto_3
    const-string v0, "START_DESTINATION_SUBSCRIPTION_UPDATE"

    .line 94
    .line 95
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_6

    .line 100
    .line 101
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/g8;->a:Lkotlin/Lazy;

    .line 102
    .line 103
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Lru/rustore/sdk/pay/internal/l8;

    .line 108
    .line 109
    invoke-virtual {p1}, Lru/rustore/sdk/pay/internal/l8;->a()V

    .line 110
    .line 111
    .line 112
    invoke-static {}, Lru/rustore/sdk/pay/internal/g8;->a()Lru/rustore/sdk/pay/internal/an;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    new-instance p2, Lru/rustore/sdk/pay/internal/ir;

    .line 120
    .line 121
    invoke-direct {p2}, Lru/rustore/sdk/pay/internal/ir;-><init>()V

    .line 122
    .line 123
    .line 124
    new-instance v0, Lru/rustore/sdk/pay/internal/in;

    .line 125
    .line 126
    invoke-direct {v0, p2}, Lru/rustore/sdk/pay/internal/in;-><init>(Lru/rustore/sdk/pay/internal/ir;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, p2, v0}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_6
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/vc$f;

    .line 134
    .line 135
    if-eqz v0, :cond_7

    .line 136
    .line 137
    invoke-static {}, Lru/rustore/sdk/pay/internal/g8;->a()Lru/rustore/sdk/pay/internal/an;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    check-cast p1, Lru/rustore/sdk/pay/internal/vc$f;

    .line 142
    .line 143
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/vc$f;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 144
    .line 145
    invoke-virtual {p2, p1}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 146
    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_7
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/vc$e;

    .line 150
    .line 151
    if-eqz v0, :cond_8

    .line 152
    .line 153
    invoke-static {}, Lru/rustore/sdk/pay/internal/g8;->a()Lru/rustore/sdk/pay/internal/an;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    check-cast p1, Lru/rustore/sdk/pay/internal/vc$e;

    .line 158
    .line 159
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/vc$e;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 160
    .line 161
    invoke-virtual {p2, p1}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 162
    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_8
    if-eqz p2, :cond_9

    .line 166
    .line 167
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/g8;->a:Lkotlin/Lazy;

    .line 168
    .line 169
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    check-cast p1, Lru/rustore/sdk/pay/internal/l8;

    .line 174
    .line 175
    invoke-virtual {p1}, Lru/rustore/sdk/pay/internal/l8;->a()V

    .line 176
    .line 177
    .line 178
    invoke-static {}, Lru/rustore/sdk/pay/internal/g8;->a()Lru/rustore/sdk/pay/internal/an;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    new-instance p2, Lru/rustore/sdk/pay/internal/lg;

    .line 186
    .line 187
    invoke-direct {p2}, Lru/rustore/sdk/pay/internal/lg;-><init>()V

    .line 188
    .line 189
    .line 190
    new-instance v0, Lru/rustore/sdk/pay/internal/dn;

    .line 191
    .line 192
    invoke-direct {v0, p2}, Lru/rustore/sdk/pay/internal/dn;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1, p2, v0}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 196
    .line 197
    .line 198
    :cond_9
    :goto_4
    iget-object p1, p0, Lׅ/mt;->H1:Landroid/app/Dialog;

    .line 199
    .line 200
    if-eqz p1, :cond_a

    .line 201
    .line 202
    new-instance p2, Lׅ/wz1;

    .line 203
    .line 204
    const/4 v0, 0x1

    .line 205
    invoke-direct {p2, p0, v0}, Lׅ/wz1;-><init>(Landroid/content/DialogInterface$OnDismissListener;I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setOnShowListener(Landroid/content/DialogInterface$OnShowListener;)V

    .line 209
    .line 210
    .line 211
    :cond_a
    iget-object p1, p0, Lׅ/mt;->H1:Landroid/app/Dialog;

    .line 212
    .line 213
    if-eqz p1, :cond_b

    .line 214
    .line 215
    new-instance p2, Lׅ/oe;

    .line 216
    .line 217
    const/4 v0, 0x2

    .line 218
    invoke-direct {p2, v0, p0}, Lׅ/oe;-><init>(ILjava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    .line 222
    .line 223
    .line 224
    :cond_b
    return-void
.end method
