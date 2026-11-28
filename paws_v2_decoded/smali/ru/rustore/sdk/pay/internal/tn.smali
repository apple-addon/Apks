.class public final Lru/rustore/sdk/pay/internal/tn;
.super Lׅ/gb1;
.source "_"


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "viewGroup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onClick"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_payment_method_sber_pay_item:I

    .line 12
    .line 13
    invoke-static {p1, v0}, Lru/rustore/sdk/pay/internal/zt;->a(Landroid/view/ViewGroup;I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {p0, p1}, Lׅ/gb1;-><init>(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/tn;->a:Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    new-instance p1, Lru/rustore/sdk/pay/internal/tn$a;

    .line 23
    .line 24
    invoke-direct {p1, p0}, Lru/rustore/sdk/pay/internal/tn$a;-><init>(Lru/rustore/sdk/pay/internal/tn;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/tn;->b:Lkotlin/Lazy;

    .line 32
    .line 33
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/tn;Lru/rustore/sdk/pay/internal/qb$f;Landroid/view/View;)V
    .locals 0

    .line 12
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/tn;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/qb$f;ZZ)V
    .locals 3

    const-string v0, "method"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    new-instance v1, Lׅ/i10;

    const/16 v2, 0xb

    invoke-direct {v1, p0, v2, p1}, Lׅ/i10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/tn;->b:Lkotlin/Lazy;

    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    if-eqz p3, :cond_0

    .line 3
    sget p3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_sber_pay_whitelabel:I

    goto :goto_0

    .line 4
    :cond_0
    sget p3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_illustration_sber_pay_logo:I

    .line 5
    :goto_0
    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 6
    iget-object p1, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    if-eqz p2, :cond_1

    .line 8
    sget p2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_selected_payment_method_background:I

    goto :goto_1

    .line 9
    :cond_1
    sget p2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_payment_method_background:I

    .line 10
    :goto_1
    invoke-virtual {p3, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method
