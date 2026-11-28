.class public final Lru/rustore/sdk/pay/internal/wr;
.super Landroidx/fragment/app/B;
.source "_"


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_success_receipt_sending_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/wr$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/wr$d;-><init>(Lru/rustore/sdk/pay/internal/wr;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lru/rustore/sdk/pay/internal/wr$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/wr$b;-><init>(Lru/rustore/sdk/pay/internal/wr;)V

    .line 14
    .line 15
    .line 16
    const-class v2, Lru/rustore/sdk/pay/internal/bs;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lru/rustore/sdk/pay/internal/wr$c;

    .line 23
    .line 24
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/wr$c;-><init>(Lru/rustore/sdk/pay/internal/wr$b;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v2, v3, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/wr;->a:Lkotlin/Lazy;

    .line 32
    .line 33
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/wr;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/wr;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/bs;

    .line 8
    .line 9
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/bs;->a:Lru/rustore/sdk/pay/internal/xr;

    .line 10
    .line 11
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/xr;->a:Lru/rustore/sdk/pay/internal/an;

    .line 12
    .line 13
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/an;->b:Lru/rustore/sdk/pay/internal/g8;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lׅ/qh;->dismissAllowingStateLoss()V

    .line 18
    .line 19
    .line 20
    :cond_0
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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wr;->b:Lru/rustore/sdk/reactive/core/Disposable;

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
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_rustore_logo:I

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/wr;->c:Landroid/widget/ImageView;

    .line 15
    .line 16
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_email_value_text:I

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/wr;->d:Landroid/widget/TextView;

    .line 25
    .line 26
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_close_button:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Landroid/widget/Button;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    new-instance p2, Lׅ/bd;

    .line 37
    .line 38
    const/4 v0, 0x5

    .line 39
    invoke-direct {p2, v0, p0}, Lׅ/bd;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/wr;->a:Lkotlin/Lazy;

    .line 46
    .line 47
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lru/rustore/sdk/pay/internal/bs;

    .line 52
    .line 53
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/bs;->b:Lru/rustore/sdk/reactive/subject/Subject;

    .line 54
    .line 55
    const/4 p2, 0x1

    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-static {p1, v0, p2, v0}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    new-instance v4, Lru/rustore/sdk/pay/internal/wr$a;

    .line 62
    .line 63
    invoke-direct {v4, p0}, Lru/rustore/sdk/pay/internal/wr$a;-><init>(Lru/rustore/sdk/pay/internal/wr;)V

    .line 64
    .line 65
    .line 66
    const/4 v5, 0x3

    .line 67
    const/4 v6, 0x0

    .line 68
    const/4 v2, 0x0

    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-static/range {v1 .. v6}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wr;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 75
    .line 76
    return-void
.end method
