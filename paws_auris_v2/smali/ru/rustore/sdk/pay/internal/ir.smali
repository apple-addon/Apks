.class public final Lru/rustore/sdk/pay/internal/ir;
.super Landroidx/fragment/app/B;
.source "_"


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/view/View;

.field public d:Landroid/widget/LinearLayout;

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/FrameLayout;

.field public i:Landroid/widget/Button;

.field public j:Landroid/widget/FrameLayout;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/FrameLayout;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/FrameLayout;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/TextView;

.field public q:Landroid/widget/LinearLayout;

.field public r:Landroidx/recyclerview/widget/RecyclerView;

.field public s:Lru/rustore/sdk/pay/internal/wb;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_subscription_update_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/ir$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/ir$a;-><init>(Lru/rustore/sdk/pay/internal/ir;)V

    .line 9
    .line 10
    .line 11
    const-class v1, Lru/rustore/sdk/pay/internal/ur;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Lru/rustore/sdk/pay/internal/ir$b;

    .line 18
    .line 19
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/ir$b;-><init>(Lru/rustore/sdk/pay/internal/ir$a;)V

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
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/ir;->a:Lkotlin/Lazy;

    .line 28
    .line 29
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/ir;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ir;->a:Lkotlin/Lazy;

    .line 2
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/ur;

    .line 3
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ur;->a()V

    return-void
.end method

.method public static final b(Lru/rustore/sdk/pay/internal/ir;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ir;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/ur;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ur;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final c(Lru/rustore/sdk/pay/internal/ir;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ir;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/ur;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ur;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final d(Lru/rustore/sdk/pay/internal/ir;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ir;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/ur;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ur;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final e(Lru/rustore/sdk/pay/internal/ir;Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ir;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/ur;

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 12
    .line 13
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kr$a;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p1, Lru/rustore/sdk/pay/internal/kr$a;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kr$a;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 28
    .line 29
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const-string v0, "purchaseId"

    .line 35
    .line 36
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jr;->a:Lru/rustore/sdk/pay/internal/an;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    new-instance v1, Lru/rustore/sdk/pay/internal/dc;

    .line 45
    .line 46
    invoke-direct {v1}, Lru/rustore/sdk/pay/internal/dc;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v2, Lkotlin/Pair;

    .line 50
    .line 51
    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    new-array p1, p1, [Lkotlin/Pair;

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    aput-object v2, p1, v0

    .line 59
    .line 60
    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v1, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, Lru/rustore/sdk/pay/internal/bn;

    .line 68
    .line 69
    invoke-direct {p1, p0, v1}, Lru/rustore/sdk/pay/internal/bn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/dc;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ir;->i:Landroid/widget/Button;

    if-eqz v0, :cond_0

    new-instance v1, Lׅ/cc2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lׅ/cc2;-><init>(Lru/rustore/sdk/pay/internal/ir;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 5
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ir;->j:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_1

    new-instance v1, Lׅ/cc2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lׅ/cc2;-><init>(Lru/rustore/sdk/pay/internal/ir;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 6
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ir;->l:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_2

    new-instance v1, Lׅ/cc2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lׅ/cc2;-><init>(Lru/rustore/sdk/pay/internal/ir;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    :cond_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ir;->n:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_3

    new-instance v1, Lׅ/cc2;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, Lׅ/cc2;-><init>(Lru/rustore/sdk/pay/internal/ir;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 8
    :cond_3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ir;->q:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_4

    new-instance v1, Lׅ/cc2;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, Lׅ/cc2;-><init>(Lru/rustore/sdk/pay/internal/ir;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_4
    return-void
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/ir;->s:Lru/rustore/sdk/pay/internal/wb;

    .line 3
    .line 4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ir;->b:Lru/rustore/sdk/reactive/core/Disposable;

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
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 13
    .line 14
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 8

    .line 1
    const-string p2, "view"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_progress_indicator_layout:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->c:Landroid/view/View;

    .line 13
    .line 14
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_content_layout:I

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Landroid/widget/LinearLayout;

    .line 21
    .line 22
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->d:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_image:I

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Landroid/widget/ImageView;

    .line 31
    .line 32
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->e:Landroid/widget/ImageView;

    .line 33
    .line 34
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_title:I

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Landroid/widget/TextView;

    .line 41
    .line 42
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->f:Landroid/widget/TextView;

    .line 43
    .line 44
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_subtitle:I

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    check-cast p2, Landroid/widget/TextView;

    .line 51
    .line 52
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->g:Landroid/widget/TextView;

    .line 53
    .line 54
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_basic_purchase_button_layout:I

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Landroid/widget/FrameLayout;

    .line 61
    .line 62
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->h:Landroid/widget/FrameLayout;

    .line 63
    .line 64
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_purchase_button:I

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    check-cast p2, Landroid/widget/Button;

    .line 71
    .line 72
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->i:Landroid/widget/Button;

    .line 73
    .line 74
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_sbp_purchase_button:I

    .line 75
    .line 76
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    check-cast p2, Landroid/widget/FrameLayout;

    .line 81
    .line 82
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->j:Landroid/widget/FrameLayout;

    .line 83
    .line 84
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_sber_pay_purchase_button:I

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Landroid/widget/FrameLayout;

    .line 91
    .line 92
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->l:Landroid/widget/FrameLayout;

    .line 93
    .line 94
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_erip_purchase_button:I

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    check-cast p2, Landroid/widget/FrameLayout;

    .line 101
    .line 102
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->n:Landroid/widget/FrameLayout;

    .line 103
    .line 104
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->j:Landroid/widget/FrameLayout;

    .line 105
    .line 106
    const/4 v0, 0x0

    .line 107
    if-eqz p2, :cond_0

    .line 108
    .line 109
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_sbp_purchase_button_price:I

    .line 110
    .line 111
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    check-cast p2, Landroid/widget/TextView;

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_0
    move-object p2, v0

    .line 119
    :goto_0
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->k:Landroid/widget/TextView;

    .line 120
    .line 121
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->l:Landroid/widget/FrameLayout;

    .line 122
    .line 123
    if-eqz p2, :cond_1

    .line 124
    .line 125
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_sber_pay_purchase_button_price:I

    .line 126
    .line 127
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    check-cast p2, Landroid/widget/TextView;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_1
    move-object p2, v0

    .line 135
    :goto_1
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->m:Landroid/widget/TextView;

    .line 136
    .line 137
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->n:Landroid/widget/FrameLayout;

    .line 138
    .line 139
    if-eqz p2, :cond_2

    .line 140
    .line 141
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_erip_purchase_button_price:I

    .line 142
    .line 143
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    check-cast p2, Landroid/widget/TextView;

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_2
    move-object p2, v0

    .line 151
    :goto_2
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->o:Landroid/widget/TextView;

    .line 152
    .line 153
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_subscription_update_new_card_hint:I

    .line 154
    .line 155
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    check-cast p2, Landroid/widget/TextView;

    .line 160
    .line 161
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->p:Landroid/widget/TextView;

    .line 162
    .line 163
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_method_block:I

    .line 164
    .line 165
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    check-cast p2, Landroid/widget/LinearLayout;

    .line 170
    .line 171
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->q:Landroid/widget/LinearLayout;

    .line 172
    .line 173
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_methods:I

    .line 174
    .line 175
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 180
    .line 181
    new-instance p2, Lru/rustore/sdk/pay/internal/wb;

    .line 182
    .line 183
    new-instance v1, Lru/rustore/sdk/pay/internal/gr;

    .line 184
    .line 185
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/ir;->a:Lkotlin/Lazy;

    .line 186
    .line 187
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    check-cast v2, Lru/rustore/sdk/pay/internal/ur;

    .line 192
    .line 193
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/gr;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    .line 194
    .line 195
    .line 196
    invoke-direct {p2, v1}, Lru/rustore/sdk/pay/internal/wb;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 197
    .line 198
    .line 199
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ir;->s:Lru/rustore/sdk/pay/internal/wb;

    .line 200
    .line 201
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->G(Lׅ/ta1;)V

    .line 202
    .line 203
    .line 204
    new-instance p2, Lru/rustore/sdk/pay/internal/no;

    .line 205
    .line 206
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    sget v2, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_l:I

    .line 211
    .line 212
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    sget v3, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_xs:I

    .line 221
    .line 222
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    sget v4, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_l:I

    .line 231
    .line 232
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    invoke-direct {p2, v1, v2, v3}, Lru/rustore/sdk/pay/internal/no;-><init>(III)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->Х(Lׅ/wa1;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->I()V

    .line 243
    .line 244
    .line 245
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ir;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 246
    .line 247
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ir;->a()V

    .line 248
    .line 249
    .line 250
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ir;->a:Lkotlin/Lazy;

    .line 251
    .line 252
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    check-cast p1, Lru/rustore/sdk/pay/internal/ur;

    .line 257
    .line 258
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ur;->l:Lru/rustore/sdk/reactive/subject/Subject;

    .line 259
    .line 260
    const/4 p2, 0x1

    .line 261
    invoke-static {p1, v0, p2, v0}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 266
    .line 267
    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    const/4 v1, 0x2

    .line 272
    invoke-static {p1, p2, v0, v1, v0}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    new-instance v5, Lru/rustore/sdk/pay/internal/hr;

    .line 277
    .line 278
    invoke-direct {v5, p0}, Lru/rustore/sdk/pay/internal/hr;-><init>(Lru/rustore/sdk/pay/internal/ir;)V

    .line 279
    .line 280
    .line 281
    const/4 v6, 0x3

    .line 282
    const/4 v7, 0x0

    .line 283
    const/4 v3, 0x0

    .line 284
    const/4 v4, 0x0

    .line 285
    invoke-static/range {v2 .. v7}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ir;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 290
    .line 291
    return-void
.end method
