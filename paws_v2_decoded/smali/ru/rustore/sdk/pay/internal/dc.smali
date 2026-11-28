.class public final Lru/rustore/sdk/pay/internal/dc;
.super Landroidx/fragment/app/B;
.source "_"


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/widget/LinearLayout;

.field public d:Landroid/widget/ImageView;

.field public e:Landroid/widget/TextView;

.field public f:Landroidx/recyclerview/widget/RecyclerView;

.field public g:Landroid/widget/FrameLayout;

.field public h:Landroid/widget/Button;

.field public i:Landroid/widget/FrameLayout;

.field public j:Landroid/widget/TextView;

.field public k:Landroid/widget/FrameLayout;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/FrameLayout;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/LinearLayout;

.field public p:Landroid/view/View;

.field public q:Landroid/widget/TextView;

.field public r:Lru/rustore/sdk/pay/internal/ub;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_payment_methods_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/dc$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/dc$d;-><init>(Lru/rustore/sdk/pay/internal/dc;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lru/rustore/sdk/pay/internal/dc$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/dc$b;-><init>(Lru/rustore/sdk/pay/internal/dc;)V

    .line 14
    .line 15
    .line 16
    const-class v2, Lru/rustore/sdk/pay/internal/jc;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lru/rustore/sdk/pay/internal/dc$c;

    .line 23
    .line 24
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/dc$c;-><init>(Lru/rustore/sdk/pay/internal/dc$b;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v2, v3, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 32
    .line 33
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/dc;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 2
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/jc;

    .line 3
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 4
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 5
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/fc;

    .line 6
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    .line 7
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/an;->a()Landroidx/fragment/app/A;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/A;->u()V

    :cond_0
    return-void
.end method

.method public static final b(Lru/rustore/sdk/pay/internal/dc;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/jc;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/jc;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final c(Lru/rustore/sdk/pay/internal/dc;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/jc;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/jc;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final d(Lru/rustore/sdk/pay/internal/dc;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/jc;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/jc;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final e(Lru/rustore/sdk/pay/internal/dc;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/jc;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/jc;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 9
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dc;->d:Landroid/widget/ImageView;

    if-eqz v0, :cond_0

    new-instance v1, Lׅ/yb2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lׅ/yb2;-><init>(Lru/rustore/sdk/pay/internal/dc;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 10
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dc;->h:Landroid/widget/Button;

    if-eqz v0, :cond_1

    new-instance v1, Lׅ/yb2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lׅ/yb2;-><init>(Lru/rustore/sdk/pay/internal/dc;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dc;->i:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_2

    new-instance v1, Lׅ/yb2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lׅ/yb2;-><init>(Lru/rustore/sdk/pay/internal/dc;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    :cond_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dc;->k:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_3

    new-instance v1, Lׅ/yb2;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, Lׅ/yb2;-><init>(Lru/rustore/sdk/pay/internal/dc;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    :cond_3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dc;->m:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_4

    new-instance v1, Lׅ/yb2;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, Lׅ/yb2;-><init>(Lru/rustore/sdk/pay/internal/dc;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_4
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
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/dc;->r:Lru/rustore/sdk/pay/internal/ub;

    .line 6
    .line 7
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dc;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 12
    .line 13
    .line 14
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
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_methods_toolbar:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Landroid/widget/LinearLayout;

    .line 13
    .line 14
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->c:Landroid/widget/LinearLayout;

    .line 15
    .line 16
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_toolbar_close_icon:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroid/widget/ImageView;

    .line 23
    .line 24
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->d:Landroid/widget/ImageView;

    .line 25
    .line 26
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_toolbar_title:I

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->e:Landroid/widget/TextView;

    .line 35
    .line 36
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_methods_list:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 43
    .line 44
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 45
    .line 46
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_basic_purchase_button_layout:I

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Landroid/widget/FrameLayout;

    .line 53
    .line 54
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->g:Landroid/widget/FrameLayout;

    .line 55
    .line 56
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_purchase_button:I

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    check-cast p2, Landroid/widget/Button;

    .line 63
    .line 64
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->h:Landroid/widget/Button;

    .line 65
    .line 66
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_sbp_purchase_button:I

    .line 67
    .line 68
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    check-cast p2, Landroid/widget/FrameLayout;

    .line 73
    .line 74
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->i:Landroid/widget/FrameLayout;

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    if-eqz p2, :cond_0

    .line 78
    .line 79
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_sbp_purchase_button_price:I

    .line 80
    .line 81
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    check-cast p2, Landroid/widget/TextView;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    move-object p2, v0

    .line 89
    :goto_0
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->j:Landroid/widget/TextView;

    .line 90
    .line 91
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_sber_pay_purchase_button:I

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    check-cast p2, Landroid/widget/FrameLayout;

    .line 98
    .line 99
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->k:Landroid/widget/FrameLayout;

    .line 100
    .line 101
    if-eqz p2, :cond_1

    .line 102
    .line 103
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_sber_pay_purchase_button_price:I

    .line 104
    .line 105
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    check-cast p2, Landroid/widget/TextView;

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_1
    move-object p2, v0

    .line 113
    :goto_1
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->l:Landroid/widget/TextView;

    .line 114
    .line 115
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_erip_purchase_button:I

    .line 116
    .line 117
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    check-cast p2, Landroid/widget/FrameLayout;

    .line 122
    .line 123
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->m:Landroid/widget/FrameLayout;

    .line 124
    .line 125
    if-eqz p2, :cond_2

    .line 126
    .line 127
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_erip_purchase_button_price:I

    .line 128
    .line 129
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    check-cast p2, Landroid/widget/TextView;

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_2
    move-object p2, v0

    .line 137
    :goto_2
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->n:Landroid/widget/TextView;

    .line 138
    .line 139
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_methods_progress_indicator_layout:I

    .line 140
    .line 141
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    check-cast p2, Landroid/widget/LinearLayout;

    .line 146
    .line 147
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->o:Landroid/widget/LinearLayout;

    .line 148
    .line 149
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_subscription_promo_tariff_purchase_content:I

    .line 150
    .line 151
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dc;->p:Landroid/view/View;

    .line 156
    .line 157
    if-eqz p1, :cond_3

    .line 158
    .line 159
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_subscription_promo_tariff_text:I

    .line 160
    .line 161
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    check-cast p1, Landroid/widget/TextView;

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_3
    move-object p1, v0

    .line 169
    :goto_3
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dc;->q:Landroid/widget/TextView;

    .line 170
    .line 171
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dc;->e:Landroid/widget/TextView;

    .line 172
    .line 173
    if-nez p1, :cond_4

    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_4
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_payment_method_title:I

    .line 177
    .line 178
    invoke-virtual {p0, p2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 183
    .line 184
    .line 185
    :goto_4
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dc;->q:Landroid/widget/TextView;

    .line 186
    .line 187
    if-nez p1, :cond_5

    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_5
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_promo_period_purchase_title:I

    .line 191
    .line 192
    invoke-virtual {p0, p2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 197
    .line 198
    .line 199
    :goto_5
    new-instance p1, Lru/rustore/sdk/pay/internal/ub;

    .line 200
    .line 201
    new-instance p2, Lru/rustore/sdk/pay/internal/bc;

    .line 202
    .line 203
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 204
    .line 205
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    check-cast v1, Lru/rustore/sdk/pay/internal/jc;

    .line 210
    .line 211
    invoke-direct {p2, v1}, Lru/rustore/sdk/pay/internal/bc;-><init>(Lru/rustore/sdk/pay/internal/jc;)V

    .line 212
    .line 213
    .line 214
    new-instance v1, Lru/rustore/sdk/pay/internal/cc;

    .line 215
    .line 216
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 217
    .line 218
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    check-cast v2, Lru/rustore/sdk/pay/internal/jc;

    .line 223
    .line 224
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/cc;-><init>(Lru/rustore/sdk/pay/internal/jc;)V

    .line 225
    .line 226
    .line 227
    invoke-direct {p1, p2, v1}, Lru/rustore/sdk/pay/internal/ub;-><init>(Lru/rustore/sdk/pay/internal/bc;Lru/rustore/sdk/pay/internal/cc;)V

    .line 228
    .line 229
    .line 230
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dc;->r:Lru/rustore/sdk/pay/internal/ub;

    .line 231
    .line 232
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/dc;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 233
    .line 234
    if-nez p2, :cond_6

    .line 235
    .line 236
    goto :goto_6

    .line 237
    :cond_6
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->G(Lׅ/ta1;)V

    .line 238
    .line 239
    .line 240
    :goto_6
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/dc;->a()V

    .line 241
    .line 242
    .line 243
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dc;->a:Lkotlin/Lazy;

    .line 244
    .line 245
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    check-cast p1, Lru/rustore/sdk/pay/internal/jc;

    .line 250
    .line 251
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/jc;->d:Lru/rustore/sdk/reactive/subject/Subject;

    .line 252
    .line 253
    const/4 p2, 0x1

    .line 254
    invoke-static {p1, v0, p2, v0}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    new-instance v4, Lru/rustore/sdk/pay/internal/dc$a;

    .line 259
    .line 260
    invoke-direct {v4, p0}, Lru/rustore/sdk/pay/internal/dc$a;-><init>(Lru/rustore/sdk/pay/internal/dc;)V

    .line 261
    .line 262
    .line 263
    const/4 v5, 0x3

    .line 264
    const/4 v6, 0x0

    .line 265
    const/4 v2, 0x0

    .line 266
    const/4 v3, 0x0

    .line 267
    invoke-static/range {v1 .. v6}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dc;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 272
    .line 273
    return-void
.end method
