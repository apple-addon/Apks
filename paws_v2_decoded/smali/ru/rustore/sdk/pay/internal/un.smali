.class public final Lru/rustore/sdk/pay/internal/un;
.super Lׅ/gb1;
.source "_"


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:Landroid/widget/FrameLayout;

.field public final c:Landroid/widget/LinearLayout;

.field public final d:Landroid/widget/ImageView;

.field public final e:Landroid/widget/TextView;

.field public final f:Landroid/widget/ImageView;

.field public final g:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/cc;)V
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
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_sbp_binding_item:I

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/un;->a:Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_sbp_binding_item_divider:I

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Landroid/widget/FrameLayout;

    .line 29
    .line 30
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/un;->b:Landroid/widget/FrameLayout;

    .line 31
    .line 32
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_sbp_binding_item_content_layout:I

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Landroid/widget/LinearLayout;

    .line 39
    .line 40
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/un;->c:Landroid/widget/LinearLayout;

    .line 41
    .line 42
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bank_logo:I

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Landroid/widget/ImageView;

    .line 49
    .line 50
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/un;->d:Landroid/widget/ImageView;

    .line 51
    .line 52
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bank_info:I

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Landroid/widget/TextView;

    .line 59
    .line 60
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/un;->e:Landroid/widget/TextView;

    .line 61
    .line 62
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_system_logo:I

    .line 63
    .line 64
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Landroid/widget/ImageView;

    .line 69
    .line 70
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/un;->f:Landroid/widget/ImageView;

    .line 71
    .line 72
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_selection_marker:I

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroid/widget/ImageView;

    .line 79
    .line 80
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/un;->g:Landroid/widget/ImageView;

    .line 81
    .line 82
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/un;Lru/rustore/sdk/pay/internal/qb$h;Landroid/view/View;)V
    .locals 0

    .line 22
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/un;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/qb$h;ZZ)V
    .locals 5

    const-string v0, "sbpBinding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/un;->b:Landroid/widget/FrameLayout;

    const/16 v1, 0x8

    const/4 v2, 0x0

    if-eqz p3, :cond_0

    const/4 p3, 0x0

    goto :goto_0

    :cond_0
    const/16 p3, 0x8

    .line 2
    :goto_0
    invoke-virtual {v0, p3}, Landroid/view/View;->setVisibility(I)V

    .line 3
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/un;->d:Landroid/widget/ImageView;

    .line 4
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/qb$h;->b:Lru/rustore/sdk/pay/model/Url;

    .line 5
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object v0

    sget v3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_bank_logo:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x4

    invoke-static {p3, v0, v3, v4}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    .line 6
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/un;->e:Landroid/widget/TextView;

    .line 7
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/qb$h;->c:Lru/rustore/sdk/pay/internal/vn;

    .line 8
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/vn;->a:Ljava/lang/String;

    .line 9
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/un;->f:Landroid/widget/ImageView;

    .line 11
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/qb$h;->d:Lru/rustore/sdk/pay/model/Url;

    .line 12
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {p3, v0, v3, v4}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    .line 13
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/un;->g:Landroid/widget/ImageView;

    if-eqz p2, :cond_1

    const/4 v1, 0x0

    .line 14
    :cond_1
    invoke-virtual {p3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/un;->c:Landroid/widget/LinearLayout;

    .line 16
    iget-object v0, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz p2, :cond_2

    .line 17
    sget p2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_selected_payment_method_item_background:I

    goto :goto_1

    .line 18
    :cond_2
    sget p2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_payment_method_item_background:I

    .line 19
    :goto_1
    invoke-virtual {v0, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    .line 20
    invoke-virtual {p3, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 21
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/un;->c:Landroid/widget/LinearLayout;

    new-instance p3, Lׅ/i10;

    const/16 v0, 0xc

    invoke-direct {p3, p0, v0, p1}, Lׅ/i10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
