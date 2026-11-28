.class public final Lru/rustore/sdk/pay/internal/fs;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final a(Lru/rustore/sdk/pay/internal/br;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "resources"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/br$a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget p0, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_promo_period_purchase_button:I

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/br$c;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    const/4 v2, 0x1

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget v0, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_start_period_purchase_button:I

    .line 29
    .line 30
    check-cast p0, Lru/rustore/sdk/pay/internal/br$c;

    .line 31
    .line 32
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/br$c;->a:Ljava/lang/String;

    .line 33
    .line 34
    new-array v2, v2, [Ljava/lang/Object;

    .line 35
    .line 36
    aput-object p0, v2, v1

    .line 37
    .line 38
    invoke-virtual {p1, v0, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_1
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/br$b;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    sget v0, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_standard_period_purchase_button:I

    .line 48
    .line 49
    check-cast p0, Lru/rustore/sdk/pay/internal/br$b;

    .line 50
    .line 51
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/br$b;->a:Ljava/lang/String;

    .line 52
    .line 53
    new-array v2, v2, [Ljava/lang/Object;

    .line 54
    .line 55
    aput-object p0, v2, v1

    .line 56
    .line 57
    invoke-virtual {p1, v0, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_2
    new-instance p0, Lׅ/zm;

    .line 63
    .line 64
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p0
.end method
