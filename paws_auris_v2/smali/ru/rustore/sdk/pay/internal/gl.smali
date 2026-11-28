.class public final Lru/rustore/sdk/pay/internal/gl;
.super Landroidx/fragment/app/B;
.source "_"


# static fields
.field public static final synthetic j:I


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/LinearLayout;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_purchase_with_sbp_binding_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/gl$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/gl$d;-><init>(Lru/rustore/sdk/pay/internal/gl;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lru/rustore/sdk/pay/internal/gl$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/gl$b;-><init>(Lru/rustore/sdk/pay/internal/gl;)V

    .line 14
    .line 15
    .line 16
    const-class v2, Lru/rustore/sdk/pay/internal/ml;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lru/rustore/sdk/pay/internal/gl$c;

    .line 23
    .line 24
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/gl$c;-><init>(Lru/rustore/sdk/pay/internal/gl$b;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v2, v3, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/gl;->a:Lkotlin/Lazy;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 3
    .line 4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gl;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const-string p2, "view"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_image:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Landroid/widget/ImageView;

    .line 13
    .line 14
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/gl;->c:Landroid/widget/ImageView;

    .line 15
    .line 16
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_title:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroid/widget/TextView;

    .line 23
    .line 24
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/gl;->d:Landroid/widget/TextView;

    .line 25
    .line 26
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_subtitle:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Landroid/widget/TextView;

    .line 33
    .line 34
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/gl;->e:Landroid/widget/TextView;

    .line 35
    .line 36
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_rustore_logo:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Landroid/widget/ImageView;

    .line 43
    .line 44
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/gl;->f:Landroid/widget/ImageView;

    .line 45
    .line 46
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_info:I

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Landroid/widget/LinearLayout;

    .line 53
    .line 54
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/gl;->g:Landroid/widget/LinearLayout;

    .line 55
    .line 56
    const/4 p2, 0x0

    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_name:I

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Landroid/widget/TextView;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    move-object p1, p2

    .line 69
    :goto_0
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/gl;->h:Landroid/widget/TextView;

    .line 70
    .line 71
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gl;->g:Landroid/widget/LinearLayout;

    .line 72
    .line 73
    if-eqz p1, :cond_1

    .line 74
    .line 75
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_avatar:I

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Landroid/widget/ImageView;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    move-object p1, p2

    .line 85
    :goto_1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/gl;->i:Landroid/widget/ImageView;

    .line 86
    .line 87
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gl;->a:Lkotlin/Lazy;

    .line 88
    .line 89
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lru/rustore/sdk/pay/internal/ml;

    .line 94
    .line 95
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ml;->h:Lru/rustore/sdk/reactive/subject/Subject;

    .line 96
    .line 97
    const/4 v0, 0x1

    .line 98
    invoke-static {p1, p2, v0, p2}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    new-instance v4, Lru/rustore/sdk/pay/internal/gl$a;

    .line 103
    .line 104
    invoke-direct {v4, p0}, Lru/rustore/sdk/pay/internal/gl$a;-><init>(Lru/rustore/sdk/pay/internal/gl;)V

    .line 105
    .line 106
    .line 107
    const/4 v5, 0x3

    .line 108
    const/4 v6, 0x0

    .line 109
    const/4 v2, 0x0

    .line 110
    const/4 v3, 0x0

    .line 111
    invoke-static/range {v1 .. v6}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/gl;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 116
    .line 117
    return-void
.end method
