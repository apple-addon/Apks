.class public final Lru/rustore/sdk/pay/internal/hj;
.super Landroidx/fragment/app/B;
.source "_"


# static fields
.field public static final synthetic t:I


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/view/View;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/LinearLayout;

.field public j:Landroid/widget/ImageView;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/LinearLayout;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/Button;

.field public o:Landroid/widget/Button;

.field public p:Landroid/widget/LinearLayout;

.field public q:Landroid/widget/TextView;

.field public r:Landroid/widget/ImageView;

.field public s:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_purchase_result_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/hj$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/hj$d;-><init>(Lru/rustore/sdk/pay/internal/hj;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lru/rustore/sdk/pay/internal/hj$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/hj$b;-><init>(Lru/rustore/sdk/pay/internal/hj;)V

    .line 14
    .line 15
    .line 16
    const-class v2, Lru/rustore/sdk/pay/internal/mj;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lru/rustore/sdk/pay/internal/hj$c;

    .line 23
    .line 24
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/hj$c;-><init>(Lru/rustore/sdk/pay/internal/hj$b;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v2, v3, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->a:Lkotlin/Lazy;

    .line 32
    .line 33
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/hj;Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hj;->a:Lkotlin/Lazy;

    .line 2
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/mj;

    .line 3
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/mj;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 4
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 5
    check-cast p1, Lru/rustore/sdk/pay/internal/kj;

    .line 6
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$b;

    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 8
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 9
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/fj;

    .line 10
    sget-object v1, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 11
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$b;

    .line 12
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$b;->a:Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 13
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ej$a$b;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 14
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$a$b;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 15
    invoke-virtual {v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/fj;->b(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    goto :goto_1

    .line 16
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$e;

    if-eqz v0, :cond_2

    .line 17
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 18
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 19
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 20
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 21
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 22
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 23
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 24
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 25
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/pay/internal/fj;

    if-eqz v0, :cond_1

    .line 26
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    if-eqz v0, :cond_1

    .line 27
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 28
    :goto_0
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$e;

    .line 29
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$e;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 30
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 31
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 32
    invoke-virtual {v1, v0, v2, p1}, Lru/rustore/sdk/pay/internal/fj;->b(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    goto :goto_1

    .line 33
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$g;

    if-eqz v0, :cond_3

    .line 34
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 35
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 36
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/fj;

    .line 37
    sget-object v1, Lru/rustore/sdk/pay/internal/t;->e:Lru/rustore/sdk/pay/internal/t;

    .line 38
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$g;

    .line 39
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$g;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 40
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 41
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 42
    invoke-virtual {v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/fj;->b(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 43
    :cond_3
    :goto_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 44
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->s3:Lkotlin/Lazy;

    .line 45
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/n;

    .line 46
    sget-object v0, Lru/rustore/sdk/pay/internal/m$c;->a:Lru/rustore/sdk/pay/internal/m$c;

    .line 47
    iput-object v0, p1, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 48
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 49
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H2:Lkotlin/Lazy;

    .line 50
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/jj;

    .line 51
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jj;->a:Lru/rustore/sdk/pay/internal/an;

    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    new-instance p1, Lru/rustore/sdk/pay/internal/lg;

    invoke-direct {p1}, Lru/rustore/sdk/pay/internal/lg;-><init>()V

    .line 54
    new-instance v0, Lru/rustore/sdk/pay/internal/dn;

    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/dn;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    invoke-virtual {p0, p1, v0}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static final b(Lru/rustore/sdk/pay/internal/hj;Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hj;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/mj;

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/mj;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 12
    .line 13
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$f;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$f;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$f;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 25
    .line 26
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 27
    .line 28
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lru/rustore/sdk/pay/internal/fj;

    .line 35
    .line 36
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 37
    .line 38
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 43
    .line 44
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    const-string v4, "analyticsProductType"

    .line 50
    .line 51
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v4, "invoiceId"

    .line 55
    .line 56
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v5, "purchaseId"

    .line 60
    .line 61
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    new-instance v6, Lkotlin/collections/builders/MapBuilder;

    .line 65
    .line 66
    invoke-direct {v6}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/fj;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 70
    .line 71
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {v6, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 79
    .line 80
    const-string v7, "rustore_payment"

    .line 81
    .line 82
    invoke-static {v6, v7, v1, v2, v4}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v6, v5, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v6}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fj;->b:Lru/rustore/sdk/pay/internal/v;

    .line 97
    .line 98
    const-string v2, "PaySheetGetReceipt.clicked"

    .line 99
    .line 100
    invoke-virtual {v0, v2, v1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 101
    .line 102
    .line 103
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 104
    .line 105
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H2:Lkotlin/Lazy;

    .line 106
    .line 107
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    check-cast p0, Lru/rustore/sdk/pay/internal/jj;

    .line 112
    .line 113
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 114
    .line 115
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jj;->a:Lru/rustore/sdk/pay/internal/an;

    .line 122
    .line 123
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    new-instance v0, Lru/rustore/sdk/pay/internal/ul;

    .line 127
    .line 128
    invoke-direct {v0}, Lru/rustore/sdk/pay/internal/ul;-><init>()V

    .line 129
    .line 130
    .line 131
    new-instance v1, Lkotlin/Pair;

    .line 132
    .line 133
    invoke-direct {v1, v5, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    const/4 p1, 0x1

    .line 137
    new-array p1, p1, [Lkotlin/Pair;

    .line 138
    .line 139
    const/4 v2, 0x0

    .line 140
    aput-object v1, p1, v2

    .line 141
    .line 142
    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {v0, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 147
    .line 148
    .line 149
    new-instance p1, Lru/rustore/sdk/pay/internal/en;

    .line 150
    .line 151
    invoke-direct {p1, p0, v0}, Lru/rustore/sdk/pay/internal/en;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/ul;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 155
    .line 156
    .line 157
    return-void
.end method

.method public static final c(Lru/rustore/sdk/pay/internal/hj;Landroid/view/View;)V
    .locals 12

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hj;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/mj;

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/mj;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lru/rustore/sdk/pay/internal/kj;

    .line 14
    .line 15
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$e;

    .line 16
    .line 17
    const/16 v1, 0xff

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    const-string v3, "Auth url is null on purchase result screen"

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 26
    .line 27
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 28
    .line 29
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lru/rustore/sdk/pay/internal/fj;

    .line 34
    .line 35
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$e;

    .line 36
    .line 37
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/kj$e;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 38
    .line 39
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/ej$b$b;->g:Lru/rustore/sdk/pay/model/ProductType;

    .line 40
    .line 41
    if-eqz v5, :cond_0

    .line 42
    .line 43
    invoke-static {v5}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move-object v5, v4

    .line 49
    :goto_0
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/kj$e;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 50
    .line 51
    iget-object v7, v6, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 52
    .line 53
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 54
    .line 55
    invoke-virtual {v0, v5, v7, v6}, Lru/rustore/sdk/pay/internal/fj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 59
    .line 60
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->y3:Lkotlin/Lazy;

    .line 61
    .line 62
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Lru/rustore/sdk/pay/internal/b9;

    .line 67
    .line 68
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/b9;->a()Lru/rustore/sdk/pay/model/Url;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 75
    .line 76
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H2:Lkotlin/Lazy;

    .line 77
    .line 78
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Lru/rustore/sdk/pay/internal/jj;

    .line 83
    .line 84
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jj;->a:Lru/rustore/sdk/pay/internal/an;

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/Url;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/mj;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 94
    .line 95
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/kj$e;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 96
    .line 97
    new-instance v5, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 98
    .line 99
    invoke-direct {v5, v3, v4, v2, v4}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v0, v4, v5, v1}, Lru/rustore/sdk/pay/internal/ej$b$b;->a(Lru/rustore/sdk/pay/internal/ej$b$b;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;I)Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    iget-boolean v8, p1, Lru/rustore/sdk/pay/internal/kj$e;->b:Z

    .line 107
    .line 108
    iget-boolean v9, p1, Lru/rustore/sdk/pay/internal/kj$e;->c:Z

    .line 109
    .line 110
    iget-boolean v10, p1, Lru/rustore/sdk/pay/internal/kj$e;->d:Z

    .line 111
    .line 112
    iget-object v11, p1, Lru/rustore/sdk/pay/internal/kj$e;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 113
    .line 114
    new-instance v6, Lru/rustore/sdk/pay/internal/kj$e;

    .line 115
    .line 116
    invoke-direct/range {v6 .. v11}, Lru/rustore/sdk/pay/internal/kj$e;-><init>(Lru/rustore/sdk/pay/internal/ej$b$b;ZZZLru/rustore/sdk/pay/internal/nt;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v6}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$d;

    .line 124
    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 128
    .line 129
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 130
    .line 131
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Lru/rustore/sdk/pay/internal/fj;

    .line 136
    .line 137
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$d;

    .line 138
    .line 139
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/kj$d;->b:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 140
    .line 141
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/ej$b$b;->g:Lru/rustore/sdk/pay/model/ProductType;

    .line 142
    .line 143
    if-eqz v5, :cond_3

    .line 144
    .line 145
    invoke-static {v5}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    goto :goto_1

    .line 150
    :cond_3
    move-object v5, v4

    .line 151
    :goto_1
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/kj$d;->b:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 152
    .line 153
    iget-object v7, v6, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 154
    .line 155
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 156
    .line 157
    invoke-virtual {v0, v5, v7, v6}, Lru/rustore/sdk/pay/internal/fj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 161
    .line 162
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->y3:Lkotlin/Lazy;

    .line 163
    .line 164
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Lru/rustore/sdk/pay/internal/b9;

    .line 169
    .line 170
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/b9;->a()Lru/rustore/sdk/pay/model/Url;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    if-eqz v0, :cond_4

    .line 175
    .line 176
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 177
    .line 178
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->H2:Lkotlin/Lazy;

    .line 179
    .line 180
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    check-cast p0, Lru/rustore/sdk/pay/internal/jj;

    .line 185
    .line 186
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/jj;->a:Lru/rustore/sdk/pay/internal/an;

    .line 190
    .line 191
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/Url;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_4
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/mj;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 196
    .line 197
    iget-boolean v8, p1, Lru/rustore/sdk/pay/internal/kj$d;->a:Z

    .line 198
    .line 199
    iget-boolean v9, p1, Lru/rustore/sdk/pay/internal/kj$d;->d:Z

    .line 200
    .line 201
    iget-object v10, p1, Lru/rustore/sdk/pay/internal/kj$d;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 202
    .line 203
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$d;->b:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 204
    .line 205
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 206
    .line 207
    invoke-direct {v0, v3, v4, v2, v4}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 208
    .line 209
    .line 210
    invoke-static {p1, v4, v0, v1}, Lru/rustore/sdk/pay/internal/ej$b$b;->a(Lru/rustore/sdk/pay/internal/ej$b$b;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;I)Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 211
    .line 212
    .line 213
    move-result-object v6

    .line 214
    new-instance v5, Lru/rustore/sdk/pay/internal/kj$e;

    .line 215
    .line 216
    const/4 v7, 0x0

    .line 217
    invoke-direct/range {v5 .. v10}, Lru/rustore/sdk/pay/internal/kj$e;-><init>(Lru/rustore/sdk/pay/internal/ej$b$b;ZZZLru/rustore/sdk/pay/internal/nt;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p0, v5}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    :cond_5
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 55
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->n:Landroid/widget/Button;

    if-eqz v0, :cond_0

    new-instance v1, Lׅ/ac2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lׅ/ac2;-><init>(Lru/rustore/sdk/pay/internal/hj;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->o:Landroid/widget/Button;

    if-eqz v0, :cond_1

    new-instance v1, Lׅ/ac2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lׅ/ac2;-><init>(Lru/rustore/sdk/pay/internal/hj;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->p:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_2

    new-instance v1, Lׅ/ac2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lׅ/ac2;-><init>(Lru/rustore/sdk/pay/internal/hj;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_2
    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/nt;Z)V
    .locals 4

    const/16 v0, 0x8

    if-eqz p1, :cond_5

    .line 133
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hj;->q:Landroid/widget/TextView;

    if-nez v1, :cond_0

    goto :goto_0

    .line 134
    :cond_0
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/nt;->a:Ljava/lang/String;

    .line 135
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 136
    :goto_0
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nt;->b:Lru/rustore/sdk/pay/model/Url;

    if-eqz p1, :cond_1

    .line 137
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hj;->r:Landroid/widget/ImageView;

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object p1

    sget v2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_no_user_avatar:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x4

    invoke-static {v1, p1, v2, v3}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    .line 138
    :cond_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->p:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    if-nez p1, :cond_2

    goto :goto_1

    .line 139
    :cond_2
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 140
    :goto_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->s:Landroid/widget/ImageView;

    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    if-eqz p2, :cond_4

    const/4 v0, 0x0

    .line 141
    :cond_4
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void

    .line 142
    :cond_5
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->p:Landroid/widget/LinearLayout;

    if-nez p1, :cond_6

    :goto_2
    return-void

    .line 143
    :cond_6
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/zm;)V
    .locals 4

    .line 124
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/zm$b;

    if-eqz v0, :cond_2

    .line 125
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->l:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    .line 126
    :cond_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 127
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->m:Landroid/widget/TextView;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    sget v2, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_accrual_count:I

    check-cast p1, Lru/rustore/sdk/pay/internal/zm$b;

    .line 128
    iget p1, p1, Lru/rustore/sdk/pay/internal/zm$b;->a:I

    .line 129
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    aput-object p1, v3, v1

    invoke-virtual {p0, v2, v3}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    .line 130
    :cond_2
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/zm$a;

    if-eqz p1, :cond_4

    .line 131
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->l:Landroid/widget/LinearLayout;

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    const/16 v0, 0x8

    .line 132
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_4
    :goto_1
    return-void
.end method

.method public final a(ZLjava/lang/String;ZLru/rustore/sdk/pay/internal/nt;Z)V
    .locals 4

    .line 108
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->d:Landroid/widget/TextView;

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p1, :cond_1

    const/4 v3, 0x0

    goto :goto_0

    :cond_1
    const/16 v3, 0x8

    .line 109
    :goto_0
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 110
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->c:Landroid/widget/ImageView;

    if-nez v0, :cond_2

    goto :goto_3

    :cond_2
    if-nez p3, :cond_3

    const/4 p3, 0x0

    goto :goto_2

    :cond_3
    const/16 p3, 0x8

    .line 111
    :goto_2
    invoke-virtual {v0, p3}, Landroid/view/View;->setVisibility(I)V

    .line 112
    :goto_3
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/hj;->e:Landroid/view/View;

    if-nez p3, :cond_4

    goto :goto_5

    :cond_4
    if-eqz p4, :cond_5

    if-eqz p1, :cond_5

    const/4 p1, 0x0

    goto :goto_4

    :cond_5
    const/16 p1, 0x8

    .line 113
    :goto_4
    invoke-virtual {p3, p1}, Landroid/view/View;->setVisibility(I)V

    .line 114
    :goto_5
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->i:Landroid/widget/LinearLayout;

    if-nez p1, :cond_6

    goto :goto_6

    .line 115
    :cond_6
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 116
    :goto_6
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->o:Landroid/widget/Button;

    if-nez p1, :cond_7

    goto :goto_7

    .line 117
    :cond_7
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 118
    :goto_7
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->n:Landroid/widget/Button;

    if-nez p1, :cond_8

    goto :goto_8

    .line 119
    :cond_8
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 120
    :goto_8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->j:Landroid/widget/ImageView;

    if-eqz p1, :cond_9

    sget p3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_illustration_fail_result:I

    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 121
    :cond_9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->k:Landroid/widget/TextView;

    if-nez p1, :cond_a

    goto :goto_9

    :cond_a
    sget p3, Lru/rustore/sdk/pay/R$string;->sdk_pay_payment_result_bank_app_error_message:I

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    aput-object p2, v0, v1

    invoke-virtual {p0, p3, v0}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 122
    :goto_9
    sget-object p1, Lru/rustore/sdk/pay/internal/zm$a;->a:Lru/rustore/sdk/pay/internal/zm$a;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/hj;->a(Lru/rustore/sdk/pay/internal/zm;)V

    .line 123
    invoke-virtual {p0, p4, p5}, Lru/rustore/sdk/pay/internal/hj;->a(Lru/rustore/sdk/pay/internal/nt;Z)V

    return-void
.end method

.method public final a(ZLjava/lang/Throwable;ZLru/rustore/sdk/pay/internal/nt;ZZ)V
    .locals 4

    .line 58
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->d:Landroid/widget/TextView;

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p1, :cond_1

    const/4 v3, 0x0

    goto :goto_0

    :cond_1
    const/16 v3, 0x8

    .line 59
    :goto_0
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 60
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->c:Landroid/widget/ImageView;

    if-nez v0, :cond_2

    goto :goto_3

    :cond_2
    if-nez p6, :cond_3

    const/4 p6, 0x0

    goto :goto_2

    :cond_3
    const/16 p6, 0x8

    .line 61
    :goto_2
    invoke-virtual {v0, p6}, Landroid/view/View;->setVisibility(I)V

    .line 62
    :goto_3
    iget-object p6, p0, Lru/rustore/sdk/pay/internal/hj;->e:Landroid/view/View;

    if-nez p6, :cond_4

    goto :goto_5

    :cond_4
    if-eqz p4, :cond_5

    if-eqz p1, :cond_5

    const/4 p1, 0x0

    goto :goto_4

    :cond_5
    const/16 p1, 0x8

    .line 63
    :goto_4
    invoke-virtual {p6, p1}, Landroid/view/View;->setVisibility(I)V

    .line 64
    :goto_5
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->i:Landroid/widget/LinearLayout;

    if-nez p1, :cond_6

    goto :goto_6

    .line 65
    :cond_6
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 66
    :goto_6
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->o:Landroid/widget/Button;

    if-nez p1, :cond_7

    goto :goto_7

    .line 67
    :cond_7
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 68
    :goto_7
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->n:Landroid/widget/Button;

    if-nez p1, :cond_8

    goto :goto_9

    :cond_8
    if-eqz p3, :cond_9

    goto :goto_8

    :cond_9
    const/16 v1, 0x8

    .line 69
    :goto_8
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 70
    :goto_9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->j:Landroid/widget/ImageView;

    if-eqz p1, :cond_a

    sget p3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_illustration_fail_result:I

    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 71
    :cond_a
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->k:Landroid/widget/TextView;

    if-eqz p1, :cond_26

    .line 72
    sget-object p3, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    if-eqz p3, :cond_25

    .line 73
    iget-object p3, p3, Lru/rustore/sdk/pay/internal/hp;->T3:Lkotlin/Lazy;

    invoke-interface {p3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lru/rustore/sdk/pay/internal/mn;

    .line 74
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    const-string p3, "error"

    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    instance-of p3, p2, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    if-eqz p3, :cond_b

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_cant_pay:I

    goto/16 :goto_b

    .line 77
    :cond_b
    instance-of p3, p2, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    if-eqz p3, :cond_c

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_invalid_purchase:I

    goto/16 :goto_b

    .line 78
    :cond_c
    instance-of p3, p2, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidConsoleAppId;

    if-eqz p3, :cond_d

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_invalid_console_app_id:I

    goto/16 :goto_b

    .line 79
    :cond_d
    instance-of p3, p2, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaySignatureException;

    if-eqz p3, :cond_e

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_cant_pay:I

    goto/16 :goto_b

    .line 80
    :cond_e
    instance-of p3, p2, Lru/rustore/sdk/pay/model/RuStorePaymentException$EmptyPaymentTokenException;

    if-eqz p3, :cond_f

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_cant_pay:I

    goto/16 :goto_b

    .line 81
    :cond_f
    instance-of p3, p2, Lru/rustore/sdk/core/exception/RuStoreNotInstalledException;

    if-eqz p3, :cond_10

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_rustore_not_installed:I

    goto/16 :goto_b

    .line 82
    :cond_10
    instance-of p3, p2, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;

    if-eqz p3, :cond_11

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_rustore_outdated:I

    goto/16 :goto_b

    .line 83
    :cond_11
    instance-of p3, p2, Lru/rustore/sdk/core/exception/RuStoreUserUnauthorizedException;

    if-eqz p3, :cond_12

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_rustore_unauthorized:I

    goto/16 :goto_b

    .line 84
    :cond_12
    instance-of p3, p2, Lru/rustore/sdk/pay/internal/et;

    if-eqz p3, :cond_13

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_rustore_unauthorized:I

    goto/16 :goto_b

    .line 85
    :cond_13
    instance-of p3, p2, Lru/rustore/sdk/core/exception/RuStoreApplicationBannedException;

    if-eqz p3, :cond_14

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_common:I

    goto/16 :goto_b

    .line 86
    :cond_14
    instance-of p3, p2, Lru/rustore/sdk/core/exception/RuStoreUserBannedException;

    if-eqz p3, :cond_15

    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_common:I

    goto/16 :goto_b

    .line 87
    :cond_15
    instance-of p3, p2, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    if-eqz p3, :cond_24

    check-cast p2, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    invoke-virtual {p2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->getCode()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_23

    .line 88
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result p3

    const p6, 0x13679b35

    if-eq p3, p6, :cond_21

    const p6, 0x13679b36

    if-eq p3, p6, :cond_20

    const p6, 0x13679b72

    if-eq p3, p6, :cond_1e

    const p6, 0x13679b73

    if-eq p3, p6, :cond_1d

    const p6, 0x484dd677

    if-eq p3, p6, :cond_1c

    const p6, 0x484dd678    # 210777.88f

    if-eq p3, p6, :cond_1b

    packed-switch p3, :pswitch_data_0

    packed-switch p3, :pswitch_data_1

    sparse-switch p3, :sswitch_data_0

    packed-switch p3, :pswitch_data_2

    goto/16 :goto_a

    :pswitch_0
    const-string p3, "4040025"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto/16 :goto_a

    :pswitch_1
    const-string p3, "4040024"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto/16 :goto_a

    :pswitch_2
    const-string p3, "4040023"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto/16 :goto_a

    :pswitch_3
    const-string p3, "4040022"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto/16 :goto_a

    :sswitch_0
    const-string p3, "4040002"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto/16 :goto_a

    :sswitch_1
    const-string p3, "4030002"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto/16 :goto_a

    :sswitch_2
    const-string p3, "4010004"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_16

    goto/16 :goto_a

    .line 89
    :cond_16
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_unknown_purchase_status:I

    goto/16 :goto_b

    .line 90
    :sswitch_3
    const-string p3, "4000058"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_17

    goto/16 :goto_a

    .line 91
    :cond_17
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_cant_pay:I

    goto/16 :goto_b

    .line 92
    :sswitch_4
    const-string p3, "4000030"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_19

    goto/16 :goto_a

    :pswitch_4
    const-string p3, "4000019"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_18

    goto/16 :goto_a

    .line 93
    :cond_18
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_already_purchased_app:I

    goto/16 :goto_b

    .line 94
    :pswitch_5
    const-string p3, "4000018"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_19

    goto/16 :goto_a

    :pswitch_6
    const-string p3, "4000017"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_19

    goto/16 :goto_a

    :pswitch_7
    const-string p3, "4000016"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_19

    goto/16 :goto_a

    :pswitch_8
    const-string p3, "4000015"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_19

    goto/16 :goto_a

    :pswitch_9
    const-string p3, "4000014"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_19

    goto/16 :goto_a

    .line 95
    :cond_19
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_cannot_purchase_product:I

    goto/16 :goto_b

    .line 96
    :pswitch_a
    const-string p3, "4000013"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1a

    goto/16 :goto_a

    :pswitch_b
    const-string p3, "4000012"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1a

    goto/16 :goto_a

    :pswitch_c
    const-string p3, "4000011"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1a

    goto/16 :goto_a

    :pswitch_d
    const-string p3, "4000010"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1a

    goto/16 :goto_a

    :pswitch_e
    const-string p3, "4000009"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1a

    goto/16 :goto_a

    :pswitch_f
    const-string p3, "4000008"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1a

    goto/16 :goto_a

    .line 97
    :cond_1a
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_cannot_purchase_app:I

    goto/16 :goto_b

    .line 98
    :pswitch_10
    const-string p3, "4000007"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_a

    :pswitch_11
    const-string p3, "4000006"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_a

    :pswitch_12
    const-string p3, "4000005"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_a

    :pswitch_13
    const-string p3, "4000004"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_a

    :cond_1b
    const-string p3, "5000003"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_a

    :cond_1c
    const-string p3, "5000002"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_a

    :cond_1d
    const-string p3, "4000021"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1f

    goto :goto_a

    :cond_1e
    const-string p3, "4000020"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1f

    goto :goto_a

    .line 99
    :cond_1f
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_already_purchased_product:I

    goto :goto_b

    .line 100
    :cond_20
    const-string p3, "4000002"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_a

    :cond_21
    const-string p3, "4000001"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_a

    .line 101
    :cond_22
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_common:I

    goto :goto_b

    .line 102
    :cond_23
    :goto_a
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_common:I

    goto :goto_b

    .line 103
    :cond_24
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_error_common:I

    .line 104
    :goto_b
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    goto :goto_c

    .line 105
    :cond_25
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    const-string p2, "To get an instance of the RuStorePayClient, you must first initialize it"

    const/4 p3, 0x2

    const/4 p4, 0x0

    invoke-direct {p1, p2, p4, p3, p4}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw p1

    .line 106
    :cond_26
    :goto_c
    sget-object p1, Lru/rustore/sdk/pay/internal/zm$a;->a:Lru/rustore/sdk/pay/internal/zm$a;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/hj;->a(Lru/rustore/sdk/pay/internal/zm;)V

    .line 107
    invoke-virtual {p0, p4, p5}, Lru/rustore/sdk/pay/internal/hj;->a(Lru/rustore/sdk/pay/internal/nt;Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x13679b38
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x13679b53
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        0x13679b91 -> :sswitch_4
        0x13679bd7 -> :sswitch_3
        0x1375b2b9 -> :sswitch_2
        0x1391e1b9 -> :sswitch_1
        0x139ff93a -> :sswitch_0
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x139ff978
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 3
    .line 4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hj;->b:Lru/rustore/sdk/reactive/core/Disposable;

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
    .locals 8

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->c:Landroid/widget/ImageView;

    .line 15
    .line 16
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_test_mode_marker:I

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->d:Landroid/widget/TextView;

    .line 25
    .line 26
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_test_mode_marker_spaser:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->e:Landroid/view/View;

    .line 33
    .line 34
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_image:I

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Landroid/widget/ImageView;

    .line 41
    .line 42
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->f:Landroid/widget/ImageView;

    .line 43
    .line 44
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_title:I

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->g:Landroid/widget/TextView;

    .line 53
    .line 54
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_subtitle:I

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Landroid/widget/TextView;

    .line 61
    .line 62
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->h:Landroid/widget/TextView;

    .line 63
    .line 64
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_details:I

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    check-cast p2, Landroid/widget/LinearLayout;

    .line 71
    .line 72
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->i:Landroid/widget/LinearLayout;

    .line 73
    .line 74
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_result_image:I

    .line 75
    .line 76
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    check-cast p2, Landroid/widget/ImageView;

    .line 81
    .line 82
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->j:Landroid/widget/ImageView;

    .line 83
    .line 84
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_result_message:I

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Landroid/widget/TextView;

    .line 91
    .line 92
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->k:Landroid/widget/TextView;

    .line 93
    .line 94
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_accrual_view:I

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    check-cast p2, Landroid/widget/LinearLayout;

    .line 101
    .line 102
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->l:Landroid/widget/LinearLayout;

    .line 103
    .line 104
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_accrual_count:I

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    check-cast p2, Landroid/widget/TextView;

    .line 111
    .line 112
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->m:Landroid/widget/TextView;

    .line 113
    .line 114
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_methods_button:I

    .line 115
    .line 116
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    check-cast p2, Landroid/widget/Button;

    .line 121
    .line 122
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->n:Landroid/widget/Button;

    .line 123
    .line 124
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_send_receipt_button:I

    .line 125
    .line 126
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    check-cast p2, Landroid/widget/Button;

    .line 131
    .line 132
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hj;->o:Landroid/widget/Button;

    .line 133
    .line 134
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_info:I

    .line 135
    .line 136
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Landroid/widget/LinearLayout;

    .line 141
    .line 142
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->p:Landroid/widget/LinearLayout;

    .line 143
    .line 144
    const/4 p2, 0x0

    .line 145
    if-eqz p1, :cond_0

    .line 146
    .line 147
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_name:I

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p1, Landroid/widget/TextView;

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_0
    move-object p1, p2

    .line 157
    :goto_0
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->q:Landroid/widget/TextView;

    .line 158
    .line 159
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->p:Landroid/widget/LinearLayout;

    .line 160
    .line 161
    if-eqz p1, :cond_1

    .line 162
    .line 163
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_avatar:I

    .line 164
    .line 165
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    check-cast p1, Landroid/widget/ImageView;

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_1
    move-object p1, p2

    .line 173
    :goto_1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->r:Landroid/widget/ImageView;

    .line 174
    .line 175
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->p:Landroid/widget/LinearLayout;

    .line 176
    .line 177
    if-eqz p1, :cond_2

    .line 178
    .line 179
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_info_action_icon:I

    .line 180
    .line 181
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    check-cast p1, Landroid/widget/ImageView;

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_2
    move-object p1, p2

    .line 189
    :goto_2
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->s:Landroid/widget/ImageView;

    .line 190
    .line 191
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/hj;->a()V

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->a:Lkotlin/Lazy;

    .line 195
    .line 196
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    check-cast p1, Lru/rustore/sdk/pay/internal/mj;

    .line 201
    .line 202
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/mj;->d:Lru/rustore/sdk/reactive/subject/Subject;

    .line 203
    .line 204
    const/4 v0, 0x1

    .line 205
    invoke-static {p1, p2, v0, p2}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 210
    .line 211
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    const/4 v1, 0x2

    .line 216
    invoke-static {p1, v0, p2, v1, p2}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    new-instance v5, Lru/rustore/sdk/pay/internal/hj$a;

    .line 221
    .line 222
    invoke-direct {v5, p0}, Lru/rustore/sdk/pay/internal/hj$a;-><init>(Lru/rustore/sdk/pay/internal/hj;)V

    .line 223
    .line 224
    .line 225
    const/4 v6, 0x3

    .line 226
    const/4 v7, 0x0

    .line 227
    const/4 v3, 0x0

    .line 228
    const/4 v4, 0x0

    .line 229
    invoke-static/range {v2 .. v7}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hj;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 234
    .line 235
    return-void
.end method
