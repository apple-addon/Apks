.class public final Lru/rustore/sdk/pay/internal/je;
.super Landroidx/fragment/app/B;
.source "_"


# static fields
.field public static final synthetic k:I


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/Button;

.field public f:Landroid/widget/Button;

.field public g:Landroid/widget/Button;

.field public h:Landroid/widget/Button;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_psp_consent_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/je$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/je$d;-><init>(Lru/rustore/sdk/pay/internal/je;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lru/rustore/sdk/pay/internal/je$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/je$b;-><init>(Lru/rustore/sdk/pay/internal/je;)V

    .line 14
    .line 15
    .line 16
    const-class v2, Lru/rustore/sdk/pay/internal/ve;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lru/rustore/sdk/pay/internal/je$c;

    .line 23
    .line 24
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/je$c;-><init>(Lru/rustore/sdk/pay/internal/je$b;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v2, v3, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/je;->a:Lkotlin/Lazy;

    .line 32
    .line 33
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/je;Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/je;->a:Lkotlin/Lazy;

    .line 2
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/ve;

    .line 3
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->g:Lru/rustore/sdk/pay/internal/fe;

    .line 4
    sget-object v0, Lru/rustore/sdk/pay/internal/ue;->a:Lru/rustore/sdk/pay/internal/ue;

    .line 5
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ve;->a()Lru/rustore/sdk/pay/internal/t;

    move-result-object v1

    .line 6
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/ve;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 7
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 8
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 9
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    if-eqz v2, :cond_0

    .line 10
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 11
    :goto_0
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/ve;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 12
    invoke-virtual {p1, v0, v1, v2, v3}, Lru/rustore/sdk/pay/internal/fe;->a(Lru/rustore/sdk/pay/internal/ue;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 13
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/ve;->a(Lru/rustore/sdk/pay/internal/ue;)V

    return-void
.end method

.method public static final b(Lru/rustore/sdk/pay/internal/je;Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/je;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/ve;

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->g:Lru/rustore/sdk/pay/internal/fe;

    .line 10
    .line 11
    sget-object v0, Lru/rustore/sdk/pay/internal/ue;->b:Lru/rustore/sdk/pay/internal/ue;

    .line 12
    .line 13
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ve;->a()Lru/rustore/sdk/pay/internal/t;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/ve;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 18
    .line 19
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 20
    .line 21
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 22
    .line 23
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v2, 0x0

    .line 31
    :goto_0
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/ve;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1, v2, v3}, Lru/rustore/sdk/pay/internal/fe;->a(Lru/rustore/sdk/pay/internal/ue;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->a:Lru/rustore/sdk/pay/internal/ue;

    .line 37
    .line 38
    if-ne p1, v0, :cond_2

    .line 39
    .line 40
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ve;->f:Lru/rustore/sdk/pay/internal/se;

    .line 41
    .line 42
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/se;->a:Lru/rustore/sdk/pay/internal/an;

    .line 43
    .line 44
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/an;->a()Landroidx/fragment/app/A;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/A;->u()V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void

    .line 54
    :cond_2
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/ve;->a(Lru/rustore/sdk/pay/internal/ue;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public static final c(Lru/rustore/sdk/pay/internal/je;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/je;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/ve;

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lru/rustore/sdk/pay/internal/te;

    .line 14
    .line 15
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/te$b;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    check-cast p1, Lru/rustore/sdk/pay/internal/te$b;

    .line 20
    .line 21
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/te$b;->a:Lru/rustore/sdk/pay/internal/ue;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/ve;->a(Lru/rustore/sdk/pay/internal/ue;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public static final d(Lru/rustore/sdk/pay/internal/je;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/je;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/ve;

    .line 8
    .line 9
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ve;->f:Lru/rustore/sdk/pay/internal/se;

    .line 10
    .line 11
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/se;->a:Lru/rustore/sdk/pay/internal/an;

    .line 12
    .line 13
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/an;->a()Landroidx/fragment/app/A;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/A;->u()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 14
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/je;->e:Landroid/widget/Button;

    if-eqz v0, :cond_0

    new-instance v1, Lׅ/dc2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lׅ/dc2;-><init>(Lru/rustore/sdk/pay/internal/je;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 15
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/je;->f:Landroid/widget/Button;

    if-eqz v0, :cond_1

    new-instance v1, Lׅ/dc2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lׅ/dc2;-><init>(Lru/rustore/sdk/pay/internal/je;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/je;->g:Landroid/widget/Button;

    if-eqz v0, :cond_2

    new-instance v1, Lׅ/dc2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lׅ/dc2;-><init>(Lru/rustore/sdk/pay/internal/je;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 17
    :cond_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/je;->h:Landroid/widget/Button;

    if-eqz v0, :cond_3

    new-instance v1, Lׅ/dc2;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, Lׅ/dc2;-><init>(Lru/rustore/sdk/pay/internal/je;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_3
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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/je;->b:Lru/rustore/sdk/reactive/core/Disposable;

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
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_psp_consent_content:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/je;->c:Landroid/view/View;

    .line 13
    .line 14
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_psp_consent_error_content:I

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/je;->d:Landroid/view/View;

    .line 21
    .line 22
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_psp_consent_grant_button:I

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Landroid/widget/Button;

    .line 29
    .line 30
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/je;->e:Landroid/widget/Button;

    .line 31
    .line 32
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_psp_consent_deny_button:I

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Landroid/widget/Button;

    .line 39
    .line 40
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/je;->f:Landroid/widget/Button;

    .line 41
    .line 42
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_psp_consent_retry_button:I

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Landroid/widget/Button;

    .line 49
    .line 50
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/je;->g:Landroid/widget/Button;

    .line 51
    .line 52
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_psp_consent_payment_methods_button:I

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Landroid/widget/Button;

    .line 59
    .line 60
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/je;->h:Landroid/widget/Button;

    .line 61
    .line 62
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_psp_consent_offer_text:I

    .line 63
    .line 64
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Landroid/widget/TextView;

    .line 69
    .line 70
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/je;->i:Landroid/widget/TextView;

    .line 71
    .line 72
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_psp_consent_progress_indicator:I

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/je;->j:Landroid/view/View;

    .line 79
    .line 80
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/je;->i:Landroid/widget/TextView;

    .line 81
    .line 82
    if-eqz p1, :cond_0

    .line 83
    .line 84
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_offer_consent:I

    .line 85
    .line 86
    invoke-virtual {p0, p2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    sget v0, Lru/rustore/sdk/pay/R$string;->sdk_pay_offer_link_text:I

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v1, Lru/rustore/sdk/pay/internal/ie;

    .line 97
    .line 98
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/ie;-><init>(Lru/rustore/sdk/pay/internal/je;)V

    .line 99
    .line 100
    .line 101
    invoke-static {p1, p2, v0, v1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 102
    .line 103
    .line 104
    :cond_0
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/je;->a()V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/je;->a:Lkotlin/Lazy;

    .line 108
    .line 109
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Lru/rustore/sdk/pay/internal/ve;

    .line 114
    .line 115
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ve;->i:Lru/rustore/sdk/reactive/subject/Subject;

    .line 116
    .line 117
    const/4 p2, 0x1

    .line 118
    const/4 v0, 0x0

    .line 119
    invoke-static {p1, v0, p2, v0}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    new-instance v4, Lru/rustore/sdk/pay/internal/je$a;

    .line 124
    .line 125
    invoke-direct {v4, p0}, Lru/rustore/sdk/pay/internal/je$a;-><init>(Lru/rustore/sdk/pay/internal/je;)V

    .line 126
    .line 127
    .line 128
    const/4 v5, 0x3

    .line 129
    const/4 v6, 0x0

    .line 130
    const/4 v2, 0x0

    .line 131
    const/4 v3, 0x0

    .line 132
    invoke-static/range {v1 .. v6}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/je;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 137
    .line 138
    return-void
.end method
