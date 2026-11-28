.class public final Lru/rustore/sdk/pay/internal/fk;
.super Landroidx/fragment/app/B;
.source "_"


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/webkit/WebView;

.field public d:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_purchase_with_mobile_phone_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/fk$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/fk$d;-><init>(Lru/rustore/sdk/pay/internal/fk;)V

    .line 9
    .line 10
    .line 11
    const-class v1, Lru/rustore/sdk/pay/internal/mk;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Lru/rustore/sdk/pay/internal/fk$e;

    .line 18
    .line 19
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/fk$e;-><init>(Lru/rustore/sdk/pay/internal/fk$d;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p0, v1, v2, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/fk;->a:Lkotlin/Lazy;

    .line 28
    .line 29
    return-void
.end method

.method public static final a(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    const/4 v2, 0x2

    if-eq p1, v2, :cond_1

    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    invoke-interface {p0, v0}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    invoke-interface {p0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :goto_0
    return v0
.end method


# virtual methods
.method public final a(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fk;->c:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v1

    .line 3
    sget v2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_surface_primary:I

    .line 4
    sget v3, Lru/rustore/sdk/pay/R$color;->sdk_pay_surface_primary_light:I

    .line 5
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v1

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/Context;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    .line 7
    new-instance v1, Lru/rustore/sdk/pay/internal/bd;

    new-instance v2, Lru/rustore/sdk/pay/internal/fk$a;

    .line 8
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/fk;->a:Lkotlin/Lazy;

    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lru/rustore/sdk/pay/internal/mk;

    .line 9
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/internal/fk$a;-><init>(Lru/rustore/sdk/pay/internal/mk;)V

    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/bd;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 10
    const-string v2, "Android"

    invoke-virtual {v0, v1, v2}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v1, Lru/rustore/sdk/pay/internal/fk$b;

    invoke-direct {v1, v0, p0}, Lru/rustore/sdk/pay/internal/fk$b;-><init>(Landroid/webkit/WebView;Lru/rustore/sdk/pay/internal/fk;)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 12
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 13
    new-instance v1, Lׅ/xb2;

    invoke-direct {v1, v2}, Lׅ/xb2;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireArguments()Landroid/os/Bundle;

    move-result-object v1

    const-string v2, "paymentUrl"

    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fk;->a:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/mk;

    .line 17
    const-string v1, "Url for payment with mobile phone is null"

    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mk;->a(Ljava/lang/String;)V

    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 18
    const-string v0, "webViewState"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fk;->c:Landroid/webkit/WebView;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Landroid/webkit/WebView;->restoreState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;

    :cond_2
    return-void
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 3
    .line 4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fk;->b:Lru/rustore/sdk/reactive/core/Disposable;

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

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fk;->c:Landroid/webkit/WebView;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/webkit/WebView;->saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;

    .line 16
    .line 17
    .line 18
    :cond_0
    const-string v1, "webViewState"

    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 8

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_mobile_phone_payment_web_view:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/webkit/WebView;

    .line 13
    .line 14
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/fk;->c:Landroid/webkit/WebView;

    .line 15
    .line 16
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_progress_indicator:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/fk;->d:Landroid/view/View;

    .line 23
    .line 24
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk;->a:Lkotlin/Lazy;

    .line 25
    .line 26
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lru/rustore/sdk/pay/internal/mk;

    .line 31
    .line 32
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/mk;->l:Lru/rustore/sdk/reactive/subject/Subject;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-static {p1, v0, v1, v0}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v5, Lru/rustore/sdk/pay/internal/fk$c;

    .line 41
    .line 42
    invoke-direct {v5, p0, p2}, Lru/rustore/sdk/pay/internal/fk$c;-><init>(Lru/rustore/sdk/pay/internal/fk;Landroid/os/Bundle;)V

    .line 43
    .line 44
    .line 45
    const/4 v6, 0x3

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-static/range {v2 .. v7}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/fk;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 54
    .line 55
    return-void
.end method
