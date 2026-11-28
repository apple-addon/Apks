.class public final Lru/rustore/sdk/pay/internal/rn;
.super Lׅ/gb1;
.source "_"


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:Lkotlin/Lazy;

.field public final c:Lkotlin/Lazy;

.field public final d:Lkotlin/Lazy;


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
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_payment_method_saved_card_item:I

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/rn;->a:Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    new-instance p1, Lru/rustore/sdk/pay/internal/rn$a;

    .line 23
    .line 24
    invoke-direct {p1, p0}, Lru/rustore/sdk/pay/internal/rn$a;-><init>(Lru/rustore/sdk/pay/internal/rn;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/rn;->b:Lkotlin/Lazy;

    .line 32
    .line 33
    new-instance p1, Lru/rustore/sdk/pay/internal/rn$b;

    .line 34
    .line 35
    invoke-direct {p1, p0}, Lru/rustore/sdk/pay/internal/rn$b;-><init>(Lru/rustore/sdk/pay/internal/rn;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/rn;->c:Lkotlin/Lazy;

    .line 43
    .line 44
    new-instance p1, Lru/rustore/sdk/pay/internal/rn$c;

    .line 45
    .line 46
    invoke-direct {p1, p0}, Lru/rustore/sdk/pay/internal/rn$c;-><init>(Lru/rustore/sdk/pay/internal/rn;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/rn;->d:Lkotlin/Lazy;

    .line 54
    .line 55
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/rn;Lru/rustore/sdk/pay/internal/qb$e;Landroid/view/View;)V
    .locals 0

    .line 20
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/rn;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/qb$e;Z)V
    .locals 3

    const-string v0, "method"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 2
    new-instance v1, Lׅ/i10;

    const/16 v2, 0x8

    invoke-direct {v1, p0, v2, p1}, Lׅ/i10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 3
    iget-object v1, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    if-eqz p2, :cond_0

    .line 4
    sget p2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_selected_payment_method_background:I

    goto :goto_0

    .line 5
    :cond_0
    sget p2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_payment_method_background:I

    .line 6
    :goto_0
    invoke-virtual {v1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    .line 7
    invoke-virtual {v0, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 8
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/rn;->b:Lkotlin/Lazy;

    invoke-interface {p2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/widget/ImageView;

    .line 9
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/qb$e;->b:Lru/rustore/sdk/pay/model/Url;

    .line 10
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object v0

    .line 11
    sget v1, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_bank_logo:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x4

    .line 12
    invoke-static {p2, v0, v1, v2}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    .line 13
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/rn;->c:Lkotlin/Lazy;

    invoke-interface {p2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    .line 14
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/qb$e;->c:Ljava/lang/String;

    .line 15
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/rn;->d:Lkotlin/Lazy;

    invoke-interface {p2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/widget/ImageView;

    .line 17
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qb$e;->d:Lru/rustore/sdk/pay/model/Url;

    .line 18
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v1, 0x6

    .line 19
    invoke-static {p2, p1, v0, v1}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    return-void
.end method
