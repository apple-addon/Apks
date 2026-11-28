.class public final Lru/rustore/sdk/pay/internal/lg;
.super Landroidx/fragment/app/B;
.source "_"


# static fields
.field public static final synthetic y0:I


# instance fields
.field public A:Landroid/widget/TextView;

.field public B:Landroid/view/View;

.field public C:Landroid/view/View;

.field public D:Landroidx/recyclerview/widget/RecyclerView;

.field public E:Lru/rustore/sdk/pay/internal/f5;

.field public F:Landroid/widget/TextView;

.field public G:Landroid/view/View;

.field public H:Landroid/view/View;

.field public I:Landroid/widget/TextView;

.field public J:Landroid/view/View;

.field public K:Landroid/view/View;

.field public L:Landroid/view/View;

.field public M:Landroid/widget/TextView;

.field public N:Landroid/widget/TextView;

.field public O:Landroid/widget/TextView;

.field public P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

.field public Q:Landroid/view/View;

.field public R:Landroid/widget/TextView;

.field public S:Landroid/widget/LinearLayout;

.field public T:Landroidx/recyclerview/widget/RecyclerView;

.field public U:Landroid/widget/FrameLayout;

.field public V:Landroid/widget/Button;

.field public W:Landroid/widget/FrameLayout;

.field public X:Landroid/widget/TextView;

.field public Y:Landroid/widget/FrameLayout;

.field public Z:Landroid/widget/TextView;

.field public final a:Lkotlin/Lazy;

.field public a0:Landroid/widget/FrameLayout;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public b0:Landroid/widget/TextView;

.field public c:Lru/rustore/sdk/reactive/core/Disposable;

.field public c0:Lru/rustore/sdk/pay/internal/wb;

.field public d:Landroid/widget/ImageView;

.field public d0:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public e0:Landroid/widget/TextView;

.field public f:Landroid/view/View;

.field public f0:Landroid/widget/TextView;

.field public g:Landroid/view/View;

.field public g0:Landroid/view/View;

.field public h:Landroid/widget/LinearLayout;

.field public h0:Landroid/view/View;

.field public i:Landroid/widget/ImageView;

.field public i0:Landroid/widget/TextView;

.field public j:Landroid/widget/TextView;

.field public j0:Landroid/widget/TextView;

.field public k:Landroid/widget/TextView;

.field public k0:Landroid/view/View;

.field public l:Landroid/view/View;

.field public l0:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public m0:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public n0:Landroid/view/View;

.field public o:Landroid/widget/TextView;

.field public o0:Landroid/widget/TextView;

.field public p:Landroid/widget/ImageView;

.field public p0:Landroid/widget/TextView;

.field public q:Landroid/view/View;

.field public q0:Landroid/widget/TextView;

.field public r:Landroid/widget/TextView;

.field public r0:Landroid/view/View;

.field public s:Landroid/widget/TextView;

.field public s0:Landroid/view/View;

.field public t:Landroid/widget/TextView;

.field public t0:Landroid/widget/TextView;

.field public u:Landroid/view/View;

.field public u0:Landroid/widget/LinearLayout;

.field public v:Landroid/view/View;

.field public v0:Landroid/widget/TextView;

.field public w:Landroid/widget/TextView;

.field public w0:Landroid/widget/ImageView;

.field public x:Landroid/view/View;

.field public x0:Landroid/widget/ImageView;

.field public y:Landroid/widget/TextView;

.field public z:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_purchase_creation_layout:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/lg$c;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/lg$c;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 9
    .line 10
    .line 11
    const-class v1, Lru/rustore/sdk/pay/internal/gh;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Lru/rustore/sdk/pay/internal/lg$d;

    .line 18
    .line 19
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/lg$d;-><init>(Lru/rustore/sdk/pay/internal/lg$c;)V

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
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 28
    .line 29
    return-void
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 469
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type java.lang.String"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/4 v1, 0x1

    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :cond_0
    return-object p0
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 2
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 3
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 4
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 5
    check-cast p1, Lru/rustore/sdk/pay/internal/fh;

    .line 6
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$a;

    if-eqz v0, :cond_0

    check-cast p1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 7
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 8
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    .line 9
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$b;

    if-eqz v0, :cond_1

    check-cast p1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 11
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    .line 12
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$d;

    if-eqz v0, :cond_2

    check-cast p1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 13
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 14
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 15
    :goto_0
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 16
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 17
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lru/rustore/sdk/pay/internal/eh;

    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    const-string v0, "purchaseId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    new-instance v1, Lru/rustore/sdk/pay/internal/dc;

    invoke-direct {v1}, Lru/rustore/sdk/pay/internal/dc;-><init>()V

    .line 22
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 23
    new-array p1, p1, [Lkotlin/Pair;

    const/4 v0, 0x0

    aput-object v2, p1, v0

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 24
    new-instance p1, Lru/rustore/sdk/pay/internal/bn;

    invoke-direct {p1, p0, v1}, Lru/rustore/sdk/pay/internal/bn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/dc;)V

    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void

    .line 25
    :cond_2
    sget-object p0, Lru/rustore/sdk/pay/internal/fh$c;->a:Lru/rustore/sdk/pay/internal/fh$c;

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    return-void

    :cond_3
    new-instance p0, Lׅ/zm;

    .line 26
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 27
    throw p0
.end method

.method public static final b(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 9

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lru/rustore/sdk/pay/internal/fh;

    .line 14
    .line 15
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$c;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 22
    .line 23
    :goto_0
    if-nez v0, :cond_2

    .line 24
    .line 25
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 26
    .line 27
    const-string v1, "paySheetAccount.click"

    .line 28
    .line 29
    const-string v2, "rustore_payment"

    .line 30
    .line 31
    const-string v3, "analyticsProductType"

    .line 32
    .line 33
    const-string v4, "purchaseId"

    .line 34
    .line 35
    const-string v5, "invoiceId"

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 40
    .line 41
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 42
    .line 43
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lru/rustore/sdk/pay/internal/sf;

    .line 48
    .line 49
    check-cast p1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 50
    .line 51
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 52
    .line 53
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 54
    .line 55
    invoke-static {v6}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 60
    .line 61
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 62
    .line 63
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v3, Lkotlin/collections/builders/MapBuilder;

    .line 78
    .line 79
    invoke-direct {v3}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 83
    .line 84
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    invoke-virtual {v3, v8}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 89
    .line 90
    .line 91
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v3, v2, v6, v7, v5}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v3, v4, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    .line 108
    .line 109
    invoke-virtual {v0, v1, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/gh;->a()V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 117
    .line 118
    if-eqz v0, :cond_2

    .line 119
    .line 120
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 121
    .line 122
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 123
    .line 124
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Lru/rustore/sdk/pay/internal/sf;

    .line 129
    .line 130
    check-cast p1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 131
    .line 132
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 133
    .line 134
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 135
    .line 136
    invoke-static {v6}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 141
    .line 142
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 143
    .line 144
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    new-instance v3, Lkotlin/collections/builders/MapBuilder;

    .line 159
    .line 160
    invoke-direct {v3}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 164
    .line 165
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    invoke-virtual {v3, v8}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 170
    .line 171
    .line 172
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 173
    .line 174
    invoke-static {v3, v2, v6, v7, v5}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {v3, v4, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v3}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    .line 189
    .line 190
    invoke-virtual {v0, v1, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/gh;->a()V

    .line 194
    .line 195
    .line 196
    :cond_2
    return-void
.end method

.method public static final c(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/gh;->c()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final d(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/gh;->c()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final e(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/gh;->c()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final f(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 8
    .line 9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/gh;->c()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final g(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 10

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->C:Landroid/view/View;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getRotation()F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/high16 v1, 0x43340000    # 180.0f

    .line 14
    .line 15
    add-float/2addr p1, v1

    .line 16
    invoke-virtual {v0, p1}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 24
    .line 25
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 30
    .line 31
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 32
    .line 33
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->C3:Lkotlin/Lazy;

    .line 34
    .line 35
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lru/rustore/sdk/pay/internal/kg;

    .line 40
    .line 41
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 42
    .line 43
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lru/rustore/sdk/pay/internal/fh;

    .line 46
    .line 47
    new-instance v1, Lru/rustore/sdk/pay/internal/ai;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/ai;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    const-string p0, "state"

    .line 56
    .line 57
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    instance-of p0, v0, Lru/rustore/sdk/pay/internal/fh$a;

    .line 61
    .line 62
    if-eqz p0, :cond_1

    .line 63
    .line 64
    move-object v2, v0

    .line 65
    check-cast v2, Lru/rustore/sdk/pay/internal/fh$a;

    .line 66
    .line 67
    iget-object p0, v2, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 68
    .line 69
    invoke-static {p0}, Lru/rustore/sdk/pay/internal/kg;->b(Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    const/4 v7, 0x0

    .line 74
    const/16 v8, 0xfd

    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    const/4 v5, 0x0

    .line 78
    const/4 v6, 0x0

    .line 79
    invoke-static/range {v2 .. v8}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {v1, p0}, Lru/rustore/sdk/pay/internal/ai;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_1
    instance-of p0, v0, Lru/rustore/sdk/pay/internal/fh$b;

    .line 88
    .line 89
    if-eqz p0, :cond_2

    .line 90
    .line 91
    move-object v2, v0

    .line 92
    check-cast v2, Lru/rustore/sdk/pay/internal/fh$b;

    .line 93
    .line 94
    iget-object p0, v2, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 95
    .line 96
    invoke-static {p0}, Lru/rustore/sdk/pay/internal/kg;->b(Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    const/4 v8, 0x0

    .line 101
    const/16 v9, 0xffd

    .line 102
    .line 103
    const/4 v3, 0x0

    .line 104
    const/4 v5, 0x0

    .line 105
    const/4 v6, 0x0

    .line 106
    const/4 v7, 0x0

    .line 107
    invoke-static/range {v2 .. v9}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {v1, p0}, Lru/rustore/sdk/pay/internal/ai;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_2
    instance-of p0, v0, Lru/rustore/sdk/pay/internal/fh$d;

    .line 116
    .line 117
    if-eqz p0, :cond_3

    .line 118
    .line 119
    move-object v2, v0

    .line 120
    check-cast v2, Lru/rustore/sdk/pay/internal/fh$d;

    .line 121
    .line 122
    iget-object p0, v2, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 123
    .line 124
    invoke-static {p0}, Lru/rustore/sdk/pay/internal/kg;->b(Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    const/4 v8, 0x0

    .line 129
    const/16 v9, 0xffd

    .line 130
    .line 131
    const/4 v3, 0x0

    .line 132
    const/4 v5, 0x0

    .line 133
    const/4 v6, 0x0

    .line 134
    const/4 v7, 0x0

    .line 135
    invoke-static/range {v2 .. v9}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {v1, p0}, Lru/rustore/sdk/pay/internal/ai;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    :cond_3
    return-void
.end method

.method public static final h(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->C3:Lkotlin/Lazy;

    .line 12
    .line 13
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lru/rustore/sdk/pay/internal/kg;

    .line 18
    .line 19
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 20
    .line 21
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lru/rustore/sdk/pay/internal/fh;

    .line 24
    .line 25
    new-instance v1, Lru/rustore/sdk/pay/internal/bi;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/bi;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Lru/rustore/sdk/pay/internal/ci;

    .line 31
    .line 32
    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/ci;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 33
    .line 34
    .line 35
    new-instance v3, Lru/rustore/sdk/pay/internal/di;

    .line 36
    .line 37
    invoke-direct {v3, p0}, Lru/rustore/sdk/pay/internal/di;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0, v1, v2, v3}, Lru/rustore/sdk/pay/internal/kg;->a(Lru/rustore/sdk/pay/internal/fh;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static final i(Lru/rustore/sdk/pay/internal/lg;Landroid/view/View;)V
    .locals 9

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->p:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getRotation()F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/high16 v1, 0x43340000    # 180.0f

    .line 14
    .line 15
    add-float/2addr p1, v1

    .line 16
    invoke-virtual {v0, p1}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 24
    .line 25
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lru/rustore/sdk/pay/internal/gh;

    .line 30
    .line 31
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 32
    .line 33
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lru/rustore/sdk/pay/internal/fh;

    .line 36
    .line 37
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    move-object v1, p1

    .line 42
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 43
    .line 44
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/fh$a;->d:Lru/rustore/sdk/pay/internal/dd;

    .line 45
    .line 46
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/dd;->e:Z

    .line 47
    .line 48
    xor-int/lit8 v6, p1, 0x1

    .line 49
    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 53
    .line 54
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 55
    .line 56
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lru/rustore/sdk/pay/internal/sf;

    .line 61
    .line 62
    sget-object v0, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 63
    .line 64
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 65
    .line 66
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 67
    .line 68
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 69
    .line 70
    invoke-virtual {p1, v0, v3, v2}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 74
    .line 75
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$a;->d:Lru/rustore/sdk/pay/internal/dd;

    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    const/16 v7, 0xf

    .line 79
    .line 80
    const/4 v3, 0x0

    .line 81
    const/4 v4, 0x0

    .line 82
    invoke-static/range {v2 .. v7}, Lru/rustore/sdk/pay/internal/dd;->a(Lru/rustore/sdk/pay/internal/dd;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)Lru/rustore/sdk/pay/internal/dd;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    const/4 v6, 0x0

    .line 87
    const/16 v7, 0xf7

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    invoke-static/range {v1 .. v7}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p0, p1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 99
    .line 100
    if-eqz v0, :cond_4

    .line 101
    .line 102
    move-object v1, p1

    .line 103
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 104
    .line 105
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/fh$b;->d:Lru/rustore/sdk/pay/internal/dd;

    .line 106
    .line 107
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/dd;->e:Z

    .line 108
    .line 109
    xor-int/lit8 v6, p1, 0x1

    .line 110
    .line 111
    if-nez p1, :cond_3

    .line 112
    .line 113
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 114
    .line 115
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 116
    .line 117
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Lru/rustore/sdk/pay/internal/sf;

    .line 122
    .line 123
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 124
    .line 125
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 126
    .line 127
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 132
    .line 133
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 134
    .line 135
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 136
    .line 137
    invoke-virtual {p1, v0, v3, v2}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 138
    .line 139
    .line 140
    :cond_3
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 141
    .line 142
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->d:Lru/rustore/sdk/pay/internal/dd;

    .line 143
    .line 144
    const/4 v5, 0x0

    .line 145
    const/16 v7, 0xf

    .line 146
    .line 147
    const/4 v3, 0x0

    .line 148
    const/4 v4, 0x0

    .line 149
    invoke-static/range {v2 .. v7}, Lru/rustore/sdk/pay/internal/dd;->a(Lru/rustore/sdk/pay/internal/dd;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)Lru/rustore/sdk/pay/internal/dd;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    const/4 v7, 0x0

    .line 154
    const/16 v8, 0xff7

    .line 155
    .line 156
    const/4 v2, 0x0

    .line 157
    const/4 v6, 0x0

    .line 158
    invoke-static/range {v1 .. v8}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p0, p1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_4
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 167
    .line 168
    if-eqz v0, :cond_6

    .line 169
    .line 170
    move-object v1, p1

    .line 171
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 172
    .line 173
    iget-boolean p1, v1, Lru/rustore/sdk/pay/internal/fh$d;->j:Z

    .line 174
    .line 175
    xor-int/lit8 v6, p1, 0x1

    .line 176
    .line 177
    if-nez p1, :cond_5

    .line 178
    .line 179
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 180
    .line 181
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 182
    .line 183
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    check-cast p1, Lru/rustore/sdk/pay/internal/sf;

    .line 188
    .line 189
    sget-object v0, Lru/rustore/sdk/pay/internal/t;->e:Lru/rustore/sdk/pay/internal/t;

    .line 190
    .line 191
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 192
    .line 193
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 194
    .line 195
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 196
    .line 197
    invoke-virtual {p1, v0, v3, v2}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 198
    .line 199
    .line 200
    :cond_5
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 201
    .line 202
    const/4 v7, 0x0

    .line 203
    const/16 v8, 0xdff

    .line 204
    .line 205
    const/4 v2, 0x0

    .line 206
    const/4 v3, 0x0

    .line 207
    const/4 v4, 0x0

    .line 208
    const/4 v5, 0x0

    .line 209
    invoke-static/range {v1 .. v8}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {p0, p1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    :cond_6
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/vq;)Ljava/lang/String;
    .locals 5

    .line 455
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/vq$a;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    .line 456
    check-cast p1, Lru/rustore/sdk/pay/internal/vq$a;

    .line 457
    iget p1, p1, Lru/rustore/sdk/pay/internal/vq$a;->a:I

    .line 458
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v0

    sget v3, Lru/rustore/sdk/pay/R$plurals;->sdk_pay_days_count:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-array v2, v2, [Ljava/lang/Object;

    aput-object v4, v2, v1

    invoke-static {v0, v3, p1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 459
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/vq$b;

    if-eqz v0, :cond_1

    .line 460
    check-cast p1, Lru/rustore/sdk/pay/internal/vq$b;

    .line 461
    iget p1, p1, Lru/rustore/sdk/pay/internal/vq$b;->a:I

    .line 462
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v0

    sget v3, Lru/rustore/sdk/pay/R$plurals;->sdk_pay_months_count:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-array v2, v2, [Ljava/lang/Object;

    aput-object v4, v2, v1

    invoke-static {v0, v3, p1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 463
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/vq$c;

    if-eqz v0, :cond_2

    .line 464
    check-cast p1, Lru/rustore/sdk/pay/internal/vq$c;

    .line 465
    iget p1, p1, Lru/rustore/sdk/pay/internal/vq$c;->a:I

    .line 466
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v0

    sget v3, Lru/rustore/sdk/pay/R$plurals;->sdk_pay_years_count:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-array v2, v2, [Ljava/lang/Object;

    aput-object v4, v2, v1

    invoke-static {v0, v3, p1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    new-instance p1, Lׅ/zm;

    .line 467
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 468
    throw p1
.end method

.method public final a()V
    .locals 3

    .line 28
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->V:Landroid/widget/Button;

    if-eqz v0, :cond_0

    new-instance v1, Lׅ/fc2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->W:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_1

    new-instance v1, Lׅ/fc2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->Y:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_2

    new-instance v1, Lׅ/fc2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    :cond_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->a0:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_3

    new-instance v1, Lׅ/fc2;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    :cond_3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->v:Landroid/view/View;

    if-eqz v0, :cond_4

    new-instance v1, Lׅ/fc2;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 33
    :cond_4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    new-instance v1, Lru/rustore/sdk/pay/internal/lg$b;

    .line 34
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lru/rustore/sdk/pay/internal/gh;

    .line 35
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/lg$b;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 36
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->b:Lkotlin/jvm/functions/Function1;

    .line 37
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->z:Landroid/view/View;

    if-eqz v0, :cond_6

    new-instance v1, Lׅ/fc2;

    const/4 v2, 0x5

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 38
    :cond_6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->l:Landroid/view/View;

    if-eqz v0, :cond_7

    new-instance v1, Lׅ/fc2;

    const/4 v2, 0x6

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    :cond_7
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->S:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_8

    new-instance v1, Lׅ/fc2;

    const/4 v2, 0x7

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 40
    :cond_8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->u0:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_9

    new-instance v1, Lׅ/fc2;

    const/16 v2, 0x8

    invoke-direct {v1, p0, v2}, Lׅ/fc2;-><init>(Lru/rustore/sdk/pay/internal/lg;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_9
    return-void
.end method

.method public final a(I)V
    .locals 3

    if-eqz p1, :cond_2

    .line 413
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->Q:Landroid/view/View;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 414
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 415
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->R:Landroid/widget/TextView;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "+"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    .line 416
    :cond_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->Q:Landroid/view/View;

    if-nez p1, :cond_3

    :goto_1
    return-void

    :cond_3
    const/16 v0, 0x8

    .line 417
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final a(Landroid/widget/TextView;Z)V
    .locals 4

    if-eqz p2, :cond_0

    .line 422
    sget v0, Lru/rustore/sdk/pay/R$attr;->sdk_pay_text_negative:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget v1, Lru/rustore/sdk/pay/R$color;->sdk_pay_text_negative_light:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 423
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    .line 424
    :cond_0
    sget v0, Lru/rustore/sdk/pay/R$attr;->sdk_pay_text_secondary:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget v1, Lru/rustore/sdk/pay/R$color;->sdk_pay_text_secondary_light:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 425
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 426
    :goto_0
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    .line 427
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v2

    .line 428
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v0, v1}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v0

    .line 429
    invoke-static {v2, v0}, Lׅ/t8;->B(Landroid/content/Context;I)I

    move-result v0

    .line 430
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    if-eqz p2, :cond_1

    .line 431
    sget p2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_icon_negative:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    sget v0, Lru/rustore/sdk/pay/R$color;->sdk_pay_text_negative_light:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 432
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    .line 433
    :cond_1
    sget p2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_icon_accent:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    sget v0, Lru/rustore/sdk/pay/R$color;->sdk_pay_icon_accent_light:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 434
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 435
    :goto_1
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    .line 436
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v1

    .line 437
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, p2, v0}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result p2

    .line 438
    invoke-static {v1, p2}, Lׅ/t8;->B(Landroid/content/Context;I)I

    move-result p2

    .line 439
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    .line 440
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    if-lt v0, v1, :cond_2

    .line 441
    invoke-static {p1, p2}, Lׅ/i2;->h(Landroid/widget/TextView;Landroid/content/res/ColorStateList;)V

    return-void

    .line 442
    :cond_2
    instance-of v0, p1, Lׅ/m12;

    if-eqz v0, :cond_3

    .line 443
    check-cast p1, Lׅ/m12;

    invoke-interface {p1, p2}, Lׅ/m12;->А(Landroid/content/res/ColorStateList;)V

    :cond_3
    return-void
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 59
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->i:Landroid/widget/ImageView;

    if-eqz v0, :cond_0

    .line 60
    sget v1, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    .line 62
    invoke-static {v0, p1, v1, v2}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 63
    :cond_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->j:Landroid/widget/TextView;

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    :goto_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->k:Landroid/widget/TextView;

    if-nez p1, :cond_2

    return-void

    :cond_2
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;)V
    .locals 3

    .line 65
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->c0:Lru/rustore/sdk/pay/internal/wb;

    if-eqz v0, :cond_0

    .line 66
    const-string v1, "newMethods"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wb;->b:Lׅ/m9;

    invoke-virtual {v0, p1}, Lׅ/m9;->B(Ljava/util/List;)V

    .line 68
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 69
    check-cast v2, Lru/rustore/sdk/pay/internal/ct;

    .line 70
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 71
    invoke-static {v2, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const/4 v1, -0x1

    .line 72
    :goto_1
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    .line 73
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->T:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz p2, :cond_5

    .line 74
    iget-boolean v0, p2, Landroidx/recyclerview/widget/RecyclerView;->d:Z

    if-eqz v0, :cond_3

    goto :goto_2

    .line 75
    :cond_3
    iget-object v0, p2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    if-nez v0, :cond_4

    .line 76
    const-string p1, "RecyclerView"

    const-string p2, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument."

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 77
    :cond_4
    invoke-virtual {v0, p2, p1}, Lׅ/za1;->g0(Landroidx/recyclerview/widget/RecyclerView;I)V

    :cond_5
    :goto_2
    return-void
.end method

.method public final a(Ljava/util/List;ZZ)V
    .locals 2

    if-eqz p1, :cond_0

    .line 470
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 471
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/ct;

    .line 472
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 473
    sget-object v1, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_4

    .line 474
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->e0:Landroid/widget/TextView;

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    const/4 v1, 0x4

    .line 475
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_2

    .line 476
    :cond_4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->e0:Landroid/widget/TextView;

    if-nez v0, :cond_5

    goto :goto_2

    :cond_5
    const/16 v1, 0x8

    .line 477
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :goto_2
    if-eqz p1, :cond_7

    if-eqz p3, :cond_7

    .line 478
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->e0:Landroid/widget/TextView;

    if-nez p1, :cond_6

    goto :goto_3

    :cond_6
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_erip_guide_for_subscription_promo_period:I

    invoke-virtual {p0, p2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    :cond_7
    if-eqz p1, :cond_9

    if-nez p2, :cond_9

    .line 479
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->e0:Landroid/widget/TextView;

    if-nez p1, :cond_8

    goto :goto_3

    :cond_8
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_erip_guide:I

    invoke-virtual {p0, p2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    :cond_9
    if-eqz p1, :cond_a

    if-eqz p2, :cond_a

    .line 480
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->e0:Landroid/widget/TextView;

    if-eqz p1, :cond_a

    .line 481
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_erip_guide_for_unauthorized:I

    invoke-virtual {p0, p2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 482
    sget p3, Lru/rustore/sdk/pay/R$string;->sdk_pay_unauthorized_user_purchase_conditions_policy:I

    invoke-virtual {p0, p3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object p3

    .line 483
    new-instance v0, Lru/rustore/sdk/pay/internal/lg$a;

    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/lg$a;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    invoke-static {p1, p2, p3, v0}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    :cond_a
    :goto_3
    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)V
    .locals 4

    .line 91
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->r0:Landroid/view/View;

    const/16 v1, 0x8

    if-nez v0, :cond_0

    goto :goto_0

    .line 92
    :cond_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 93
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->o:Landroid/widget/TextView;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    sget v2, Lru/rustore/sdk/pay/R$string;->sdk_pay_one_time_purchase_title:I

    invoke-virtual {p0, v2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 94
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->q:Landroid/view/View;

    const/4 v2, 0x0

    if-nez v0, :cond_2

    goto :goto_3

    .line 95
    :cond_2
    iget-boolean v3, p1, Lru/rustore/sdk/pay/internal/dd;->e:Z

    if-eqz v3, :cond_3

    const/4 v3, 0x0

    goto :goto_2

    :cond_3
    const/16 v3, 0x8

    .line 96
    :goto_2
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 97
    :goto_3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->r:Landroid/widget/TextView;

    if-nez v0, :cond_4

    goto :goto_4

    .line 98
    :cond_4
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/dd;->a:Ljava/lang/String;

    .line 99
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    :goto_4
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/dd;->b:Ljava/lang/String;

    if-nez v0, :cond_a

    .line 101
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/dd;->c:Ljava/lang/String;

    if-eqz v0, :cond_5

    goto :goto_8

    .line 102
    :cond_5
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->m:Landroid/widget/TextView;

    if-nez v0, :cond_6

    goto :goto_5

    .line 103
    :cond_6
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/dd;->a:Ljava/lang/String;

    .line 104
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    :goto_5
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->n:Landroid/widget/TextView;

    if-nez v0, :cond_7

    goto :goto_6

    .line 106
    :cond_7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 107
    :goto_6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->G:Landroid/view/View;

    if-nez v0, :cond_8

    goto :goto_7

    .line 108
    :cond_8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 109
    :goto_7
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->H:Landroid/view/View;

    if-nez v0, :cond_9

    goto :goto_e

    .line 110
    :cond_9
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_e

    .line 111
    :cond_a
    :goto_8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->m:Landroid/widget/TextView;

    if-nez v0, :cond_b

    goto :goto_9

    .line 112
    :cond_b
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/dd;->d:Ljava/lang/String;

    .line 113
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    :goto_9
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->n:Landroid/widget/TextView;

    if-eqz v0, :cond_c

    .line 115
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 116
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v3

    or-int/lit8 v3, v3, 0x10

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setPaintFlags(I)V

    .line 117
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/dd;->a:Ljava/lang/String;

    .line 118
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 119
    :cond_c
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->G:Landroid/view/View;

    if-nez v0, :cond_d

    goto :goto_b

    .line 120
    :cond_d
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/dd;->b:Ljava/lang/String;

    if-eqz v3, :cond_e

    const/4 v3, 0x0

    goto :goto_a

    :cond_e
    const/16 v3, 0x8

    .line 121
    :goto_a
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 122
    :goto_b
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->s:Landroid/widget/TextView;

    if-nez v0, :cond_f

    goto :goto_c

    .line 123
    :cond_f
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/dd;->b:Ljava/lang/String;

    .line 124
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    :goto_c
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->H:Landroid/view/View;

    if-nez v0, :cond_10

    goto :goto_d

    .line 126
    :cond_10
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/dd;->c:Ljava/lang/String;

    if-eqz v3, :cond_11

    const/4 v1, 0x0

    .line 127
    :cond_11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 128
    :goto_d
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->I:Landroid/widget/TextView;

    if-nez v0, :cond_12

    goto :goto_e

    .line 129
    :cond_12
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/dd;->c:Ljava/lang/String;

    .line 130
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    :goto_e
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->t:Landroid/widget/TextView;

    if-nez v0, :cond_13

    goto :goto_f

    .line 132
    :cond_13
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/dd;->d:Ljava/lang/String;

    .line 133
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 134
    :goto_f
    invoke-virtual {p0, p2, p3}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;)V

    .line 135
    invoke-virtual {p0, p4, p5}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;)V

    .line 136
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/dd;->d:Ljava/lang/String;

    .line 137
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->V:Landroid/widget/Button;

    const/4 p3, 0x1

    if-nez p2, :cond_14

    goto :goto_11

    :cond_14
    if-eqz p6, :cond_15

    .line 138
    sget p4, Lru/rustore/sdk/pay/R$string;->sdk_pay_proceed_purchase_button:I

    new-array p6, p3, [Ljava/lang/Object;

    aput-object p1, p6, v2

    invoke-virtual {p0, p4, p6}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p4

    goto :goto_10

    .line 139
    :cond_15
    sget p4, Lru/rustore/sdk/pay/R$string;->sdk_pay_purchase_button:I

    new-array p6, p3, [Ljava/lang/Object;

    aput-object p1, p6, v2

    invoke-virtual {p0, p4, p6}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p4

    .line 140
    :goto_10
    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 141
    :goto_11
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->X:Landroid/widget/TextView;

    if-nez p2, :cond_16

    goto :goto_12

    :cond_16
    sget p4, Lru/rustore/sdk/pay/R$string;->sdk_pay_purchase_button:I

    new-array p6, p3, [Ljava/lang/Object;

    aput-object p1, p6, v2

    invoke-virtual {p0, p4, p6}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    :goto_12
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->Z:Landroid/widget/TextView;

    if-nez p2, :cond_17

    goto :goto_13

    :cond_17
    sget p4, Lru/rustore/sdk/pay/R$string;->sdk_pay_purchase_button:I

    new-array p6, p3, [Ljava/lang/Object;

    aput-object p1, p6, v2

    invoke-virtual {p0, p4, p6}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 143
    :goto_13
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->b0:Landroid/widget/TextView;

    if-nez p2, :cond_18

    goto :goto_14

    :cond_18
    sget p4, Lru/rustore/sdk/pay/R$string;->sdk_pay_purchase_button:I

    new-array p3, p3, [Ljava/lang/Object;

    aput-object p1, p3, v2

    invoke-virtual {p0, p4, p3}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    :goto_14
    invoke-virtual {p0, p5, p7}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/qb;Z)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/nt;)V
    .locals 3

    if-eqz p1, :cond_4

    .line 78
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->v0:Landroid/widget/TextView;

    if-nez v0, :cond_0

    goto :goto_0

    .line 79
    :cond_0
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/nt;->a:Ljava/lang/String;

    .line 80
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 81
    :goto_0
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nt;->b:Lru/rustore/sdk/pay/model/Url;

    if-eqz p1, :cond_1

    .line 82
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->w0:Landroid/widget/ImageView;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object p1

    sget v1, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_no_user_avatar:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x4

    invoke-static {v0, p1, v1, v2}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    .line 83
    :cond_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->u0:Landroid/widget/LinearLayout;

    const/4 v0, 0x0

    if-nez p1, :cond_2

    goto :goto_1

    .line 84
    :cond_2
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 85
    :goto_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->x0:Landroid/widget/ImageView;

    if-nez p1, :cond_3

    goto :goto_3

    .line 86
    :cond_3
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void

    .line 87
    :cond_4
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->u0:Landroid/widget/LinearLayout;

    const/16 v0, 0x8

    if-nez p1, :cond_5

    goto :goto_2

    .line 88
    :cond_5
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 89
    :goto_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->x0:Landroid/widget/ImageView;

    if-nez p1, :cond_6

    :goto_3
    return-void

    .line 90
    :cond_6
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/qb;Z)V
    .locals 5

    .line 444
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$c;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$e;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 445
    :goto_1
    sget-object v2, Lru/rustore/sdk/pay/internal/qb$f;->a:Lru/rustore/sdk/pay/internal/qb$f;

    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    .line 446
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/lg;->U:Landroid/widget/FrameLayout;

    const/16 v4, 0x8

    if-nez v3, :cond_2

    goto :goto_4

    :cond_2
    if-nez v0, :cond_4

    .line 447
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$b;

    if-nez v0, :cond_4

    if-eqz v2, :cond_3

    if-eqz p2, :cond_3

    goto :goto_2

    :cond_3
    const/16 v0, 0x8

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v0, 0x0

    .line 448
    :goto_3
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 449
    :goto_4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->W:Landroid/widget/FrameLayout;

    if-nez v0, :cond_5

    goto :goto_7

    :cond_5
    sget-object v3, Lru/rustore/sdk/pay/internal/qb$g;->a:Lru/rustore/sdk/pay/internal/qb$g;

    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    instance-of v3, p1, Lru/rustore/sdk/pay/internal/qb$h;

    if-eqz v3, :cond_6

    goto :goto_5

    :cond_6
    const/16 v3, 0x8

    goto :goto_6

    :cond_7
    :goto_5
    const/4 v3, 0x0

    .line 450
    :goto_6
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 451
    :goto_7
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->Y:Landroid/widget/FrameLayout;

    if-nez v0, :cond_8

    goto :goto_9

    :cond_8
    if-eqz v2, :cond_9

    if-nez p2, :cond_9

    const/4 p2, 0x0

    goto :goto_8

    :cond_9
    const/16 p2, 0x8

    .line 452
    :goto_8
    invoke-virtual {v0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 453
    :goto_9
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->a0:Landroid/widget/FrameLayout;

    if-nez p2, :cond_a

    return-void

    :cond_a
    sget-object v0, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    goto :goto_a

    :cond_b
    const/16 v1, 0x8

    .line 454
    :goto_a
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    .line 145
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/v4$a;

    const/4 v4, 0x1

    const/16 v5, 0x8

    const/4 v6, 0x0

    if-eqz v3, :cond_1

    .line 146
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->v:Landroid/view/View;

    if-nez v1, :cond_0

    goto/16 :goto_18

    .line 147
    :cond_0
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    goto/16 :goto_18

    .line 148
    :cond_1
    instance-of v7, v1, Lru/rustore/sdk/pay/internal/v4$b;

    const-string v8, "newCoupons"

    if-eqz v7, :cond_f

    check-cast v1, Lru/rustore/sdk/pay/internal/v4$b;

    .line 149
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->v:Landroid/view/View;

    if-nez v7, :cond_2

    goto :goto_0

    .line 150
    :cond_2
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 151
    :goto_0
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->x:Landroid/view/View;

    if-nez v7, :cond_3

    goto :goto_1

    .line 152
    :cond_3
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 153
    :goto_1
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->C:Landroid/view/View;

    if-nez v7, :cond_4

    goto :goto_2

    .line 154
    :cond_4
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 155
    :goto_2
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->z:Landroid/view/View;

    if-nez v7, :cond_5

    goto :goto_3

    .line 156
    :cond_5
    invoke-virtual {v7, v5}, Landroid/view/View;->setVisibility(I)V

    .line 157
    :goto_3
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->y:Landroid/widget/TextView;

    if-nez v7, :cond_6

    goto :goto_4

    .line 158
    :cond_6
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 159
    :goto_4
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->w:Landroid/widget/TextView;

    if-eqz v7, :cond_8

    .line 160
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 161
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/v4$b;->c:Ljava/util/List;

    .line 162
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v9

    if-le v9, v4, :cond_7

    .line 163
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v9

    sget v10, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_not_selected_title:I

    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    goto :goto_5

    .line 164
    :cond_7
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v9

    sget v10, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_single_not_selected_title:I

    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    .line 165
    :goto_5
    invoke-virtual {v7, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 166
    :cond_8
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->y:Landroid/widget/TextView;

    if-nez v7, :cond_9

    goto :goto_6

    .line 167
    :cond_9
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/v4$b;->c:Ljava/util/List;

    .line 168
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 169
    :goto_6
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->E:Lru/rustore/sdk/pay/internal/f5;

    if-eqz v7, :cond_a

    .line 170
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/v4$b;->c:Ljava/util/List;

    .line 171
    invoke-static {v9, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/f5;->b:Lׅ/m9;

    invoke-virtual {v7, v9}, Lׅ/m9;->B(Ljava/util/List;)V

    .line 173
    :cond_a
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->D:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v7, :cond_b

    goto :goto_8

    .line 174
    :cond_b
    iget-boolean v8, v1, Lru/rustore/sdk/pay/internal/v4$b;->a:Z

    if-eqz v8, :cond_c

    const/4 v8, 0x0

    goto :goto_7

    :cond_c
    const/16 v8, 0x8

    .line 175
    :goto_7
    invoke-virtual {v7, v8}, Landroid/view/View;->setVisibility(I)V

    .line 176
    :goto_8
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->F:Landroid/widget/TextView;

    if-nez v7, :cond_d

    goto/16 :goto_18

    .line 177
    :cond_d
    iget-boolean v1, v1, Lru/rustore/sdk/pay/internal/v4$b;->a:Z

    if-eqz v1, :cond_e

    const/4 v1, 0x0

    goto :goto_9

    :cond_e
    const/16 v1, 0x8

    .line 178
    :goto_9
    invoke-virtual {v7, v1}, Landroid/view/View;->setVisibility(I)V

    goto/16 :goto_18

    .line 179
    :cond_f
    instance-of v7, v1, Lru/rustore/sdk/pay/internal/v4$d;

    if-eqz v7, :cond_20

    check-cast v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 180
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->v:Landroid/view/View;

    if-nez v7, :cond_10

    goto :goto_a

    .line 181
    :cond_10
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 182
    :goto_a
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->x:Landroid/view/View;

    if-nez v7, :cond_11

    goto :goto_b

    .line 183
    :cond_11
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 184
    :goto_b
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->C:Landroid/view/View;

    if-nez v7, :cond_12

    goto :goto_c

    .line 185
    :cond_12
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 186
    :goto_c
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->y:Landroid/widget/TextView;

    if-nez v7, :cond_13

    goto :goto_d

    .line 187
    :cond_13
    invoke-virtual {v7, v5}, Landroid/view/View;->setVisibility(I)V

    .line 188
    :goto_d
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->z:Landroid/view/View;

    if-nez v7, :cond_14

    goto :goto_e

    .line 189
    :cond_14
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 190
    :goto_e
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->B:Landroid/view/View;

    if-nez v7, :cond_15

    goto :goto_f

    .line 191
    :cond_15
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 192
    :goto_f
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->w:Landroid/widget/TextView;

    if-eqz v7, :cond_17

    .line 193
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 194
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/v4$d;->d:Ljava/util/List;

    .line 195
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v9

    if-le v9, v4, :cond_16

    .line 196
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v9

    sget v10, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_selected_title:I

    .line 197
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/v4$d;->d:Ljava/util/List;

    .line 198
    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    new-array v12, v4, [Ljava/lang/Object;

    aput-object v11, v12, v6

    invoke-virtual {v9, v10, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    goto :goto_10

    .line 199
    :cond_16
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v9

    sget v10, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_single_selected_title:I

    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    .line 200
    :goto_10
    invoke-virtual {v7, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 201
    :cond_17
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lg;->A:Landroid/widget/TextView;

    const-string v9, "segment"

    if-eqz v7, :cond_19

    .line 202
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "\u2013"

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 203
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 204
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/a5;->b:Ljava/lang/String;

    .line 205
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 206
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v10

    .line 207
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 208
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/a5;->e:Lru/rustore/sdk/pay/internal/t4;

    .line 209
    invoke-static {v11, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    packed-switch v11, :pswitch_data_0

    .line 211
    new-instance v1, Lׅ/zm;

    .line 212
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 213
    throw v1

    .line 214
    :pswitch_0
    sget v11, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_green:I

    .line 215
    sget v12, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_green_light:I

    .line 216
    invoke-static {v10, v11, v12}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v10

    goto :goto_11

    .line 217
    :pswitch_1
    sget v11, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_raspberry_pink:I

    .line 218
    sget v12, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_raspberry_pink_light:I

    .line 219
    invoke-static {v10, v11, v12}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v10

    goto :goto_11

    .line 220
    :pswitch_2
    sget v11, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_violet:I

    .line 221
    sget v12, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_violet_light:I

    .line 222
    invoke-static {v10, v11, v12}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v10

    goto :goto_11

    .line 223
    :pswitch_3
    sget v11, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_purple:I

    .line 224
    sget v12, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_purple_light:I

    .line 225
    invoke-static {v10, v11, v12}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v10

    .line 226
    :goto_11
    invoke-virtual {v7}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    move-result-object v7

    .line 227
    array-length v11, v7

    const/4 v12, 0x0

    :goto_12
    if-ge v12, v11, :cond_19

    aget-object v13, v7, v12

    if-nez v13, :cond_18

    goto :goto_13

    .line 228
    :cond_18
    new-instance v14, Landroid/graphics/PorterDuffColorFilter;

    .line 229
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v15

    invoke-static {v15, v10}, Lׅ/t8;->B(Landroid/content/Context;I)I

    move-result v15

    .line 230
    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 231
    invoke-direct {v14, v15, v4}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v13, v14}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    :goto_13
    add-int/lit8 v12, v12, 0x1

    const/4 v4, 0x1

    goto :goto_12

    .line 232
    :cond_19
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/lg;->z:Landroid/view/View;

    if-eqz v4, :cond_1a

    .line 233
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v7

    .line 234
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v10

    .line 235
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 236
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/a5;->e:Lru/rustore/sdk/pay/internal/t4;

    .line 237
    invoke-static {v11, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    packed-switch v9, :pswitch_data_1

    .line 239
    new-instance v1, Lׅ/zm;

    .line 240
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 241
    throw v1

    .line 242
    :pswitch_4
    sget v9, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_green_subdued:I

    .line 243
    sget v11, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_green_subdued_light:I

    .line 244
    invoke-static {v10, v9, v11}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v9

    goto :goto_14

    .line 245
    :pswitch_5
    sget v9, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_raspberry_pink_subdued:I

    .line 246
    sget v11, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_raspberry_pink_subdued_light:I

    .line 247
    invoke-static {v10, v9, v11}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v9

    goto :goto_14

    .line 248
    :pswitch_6
    sget v9, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_violet_subdued:I

    .line 249
    sget v11, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_violet_subdued_light:I

    .line 250
    invoke-static {v10, v9, v11}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v9

    goto :goto_14

    .line 251
    :pswitch_7
    sget v9, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_purple_subdued:I

    .line 252
    sget v11, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_purple_subdued_light:I

    .line 253
    invoke-static {v10, v9, v11}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v9

    .line 254
    :goto_14
    invoke-static {v7, v9}, Lׅ/t8;->B(Landroid/content/Context;I)I

    move-result v7

    .line 255
    invoke-virtual {v4}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_1a

    invoke-virtual {v4, v7}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 256
    :cond_1a
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/lg;->E:Lru/rustore/sdk/pay/internal/f5;

    if-eqz v4, :cond_1b

    .line 257
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/v4$d;->d:Ljava/util/List;

    .line 258
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/f5;->b:Lׅ/m9;

    invoke-virtual {v4, v7}, Lׅ/m9;->B(Ljava/util/List;)V

    .line 260
    :cond_1b
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/lg;->D:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v4, :cond_1c

    goto :goto_16

    .line 261
    :cond_1c
    iget-boolean v7, v1, Lru/rustore/sdk/pay/internal/v4$d;->a:Z

    if-eqz v7, :cond_1d

    const/4 v7, 0x0

    goto :goto_15

    :cond_1d
    const/16 v7, 0x8

    .line 262
    :goto_15
    invoke-virtual {v4, v7}, Landroid/view/View;->setVisibility(I)V

    .line 263
    :goto_16
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/lg;->F:Landroid/widget/TextView;

    if-nez v4, :cond_1e

    goto :goto_18

    .line 264
    :cond_1e
    iget-boolean v1, v1, Lru/rustore/sdk/pay/internal/v4$d;->a:Z

    if-eqz v1, :cond_1f

    const/4 v1, 0x0

    goto :goto_17

    :cond_1f
    const/16 v1, 0x8

    .line 265
    :goto_17
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_18

    .line 266
    :cond_20
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/v4$c;

    if-eqz v1, :cond_22

    .line 267
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->g:Landroid/view/View;

    if-nez v1, :cond_21

    goto :goto_18

    .line 268
    :cond_21
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    :cond_22
    :goto_18
    xor-int/lit8 v1, v3, 0x1

    .line 269
    instance-of v4, v2, Lru/rustore/sdk/pay/internal/t3$c$b;

    if-eqz v4, :cond_25

    .line 270
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    if-nez v1, :cond_23

    goto :goto_19

    .line 271
    :cond_23
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 272
    :goto_19
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->Q:Landroid/view/View;

    if-nez v1, :cond_24

    :goto_1a
    const/4 v11, 0x1

    goto/16 :goto_48

    .line 273
    :cond_24
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1a

    .line 274
    :cond_25
    instance-of v7, v2, Lru/rustore/sdk/pay/internal/t3$c$e;

    if-eqz v7, :cond_30

    move-object v7, v2

    check-cast v7, Lru/rustore/sdk/pay/internal/t3$c$e;

    .line 275
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Z)V

    .line 276
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    if-nez v1, :cond_26

    goto :goto_1b

    .line 277
    :cond_26
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 278
    :goto_1b
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_27

    goto :goto_1c

    .line 279
    :cond_27
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 280
    :goto_1c
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_28

    goto :goto_1d

    :cond_28
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v8

    sget v9, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_total_count:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 v11, 0x1

    new-array v12, v11, [Ljava/lang/Object;

    aput-object v10, v12, v6

    invoke-virtual {v8, v9, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 281
    :goto_1d
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-eqz v1, :cond_29

    .line 282
    iget-boolean v8, v7, Lru/rustore/sdk/pay/internal/t3$c$e;->b:Z

    .line 283
    invoke-virtual {v0, v1, v8}, Lru/rustore/sdk/pay/internal/lg;->a(Landroid/widget/TextView;Z)V

    .line 284
    :cond_29
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    if-nez v1, :cond_2a

    goto :goto_1e

    .line 285
    :cond_2a
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 286
    :goto_1e
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_2b

    goto :goto_1f

    .line 287
    :cond_2b
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 288
    :goto_1f
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_2c

    goto :goto_20

    :cond_2c
    sget v8, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_nothing_to_redeem:I

    invoke-virtual {v0, v8}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 289
    :goto_20
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-eqz v1, :cond_2d

    .line 290
    iget-boolean v8, v7, Lru/rustore/sdk/pay/internal/t3$c$e;->b:Z

    .line 291
    invoke-virtual {v0, v1, v8}, Lru/rustore/sdk/pay/internal/lg;->a(Landroid/widget/TextView;Z)V

    .line 292
    :cond_2d
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_2e

    goto :goto_21

    .line 293
    :cond_2e
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 294
    :goto_21
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_2f

    goto :goto_22

    .line 295
    :cond_2f
    iget-boolean v8, v7, Lru/rustore/sdk/pay/internal/t3$c$e;->a:Z

    .line 296
    invoke-virtual {v1, v8}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->setChecked(Z)V

    .line 297
    :goto_22
    iget v1, v7, Lru/rustore/sdk/pay/internal/t3$c$e;->c:I

    .line 298
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(I)V

    goto/16 :goto_1a

    .line 299
    :cond_30
    instance-of v7, v2, Lru/rustore/sdk/pay/internal/t3$c$c;

    if-eqz v7, :cond_39

    move-object v7, v2

    check-cast v7, Lru/rustore/sdk/pay/internal/t3$c$c;

    .line 300
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Z)V

    .line 301
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    if-nez v1, :cond_31

    goto :goto_23

    .line 302
    :cond_31
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 303
    :goto_23
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_32

    goto :goto_24

    .line 304
    :cond_32
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 305
    :goto_24
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    if-nez v1, :cond_33

    goto :goto_25

    .line 306
    :cond_33
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 307
    :goto_25
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_34

    goto :goto_26

    .line 308
    :cond_34
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 309
    :goto_26
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_35

    goto :goto_27

    :cond_35
    sget v8, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_coupon_max_discount:I

    invoke-virtual {v0, v8}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 310
    :goto_27
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-eqz v1, :cond_36

    .line 311
    iget-boolean v8, v7, Lru/rustore/sdk/pay/internal/t3$c$c;->b:Z

    .line 312
    invoke-virtual {v0, v1, v8}, Lru/rustore/sdk/pay/internal/lg;->a(Landroid/widget/TextView;Z)V

    .line 313
    :cond_36
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_37

    goto :goto_28

    .line 314
    :cond_37
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 315
    :goto_28
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_38

    goto :goto_29

    .line 316
    :cond_38
    iget-boolean v8, v7, Lru/rustore/sdk/pay/internal/t3$c$c;->a:Z

    .line 317
    invoke-virtual {v1, v8}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->setChecked(Z)V

    .line 318
    :goto_29
    iget v1, v7, Lru/rustore/sdk/pay/internal/t3$c$c;->c:I

    .line 319
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(I)V

    goto/16 :goto_1a

    .line 320
    :cond_39
    instance-of v7, v2, Lru/rustore/sdk/pay/internal/t3$c$d;

    if-eqz v7, :cond_42

    move-object v7, v2

    check-cast v7, Lru/rustore/sdk/pay/internal/t3$c$d;

    .line 321
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Z)V

    .line 322
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    if-nez v1, :cond_3a

    goto :goto_2a

    .line 323
    :cond_3a
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 324
    :goto_2a
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_3b

    goto :goto_2b

    .line 325
    :cond_3b
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 326
    :goto_2b
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    if-nez v1, :cond_3c

    goto :goto_2c

    .line 327
    :cond_3c
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 328
    :goto_2c
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_3d

    goto :goto_2d

    .line 329
    :cond_3d
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 330
    :goto_2d
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_3e

    goto :goto_2e

    :cond_3e
    sget v8, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_min_price:I

    invoke-virtual {v0, v8}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 331
    :goto_2e
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-eqz v1, :cond_3f

    .line 332
    iget-boolean v8, v7, Lru/rustore/sdk/pay/internal/t3$c$d;->b:Z

    .line 333
    invoke-virtual {v0, v1, v8}, Lru/rustore/sdk/pay/internal/lg;->a(Landroid/widget/TextView;Z)V

    .line 334
    :cond_3f
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_40

    goto :goto_2f

    .line 335
    :cond_40
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 336
    :goto_2f
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_41

    goto :goto_30

    .line 337
    :cond_41
    iget-boolean v8, v7, Lru/rustore/sdk/pay/internal/t3$c$d;->a:Z

    .line 338
    invoke-virtual {v1, v8}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->setChecked(Z)V

    .line 339
    :goto_30
    iget v1, v7, Lru/rustore/sdk/pay/internal/t3$c$d;->c:I

    .line 340
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(I)V

    goto/16 :goto_1a

    .line 341
    :cond_42
    instance-of v7, v2, Lru/rustore/sdk/pay/internal/t3$c$f;

    if-eqz v7, :cond_44

    move-object v7, v2

    check-cast v7, Lru/rustore/sdk/pay/internal/t3$c$f;

    .line 342
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Z)V

    .line 343
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    if-nez v1, :cond_43

    goto :goto_31

    .line 344
    :cond_43
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 345
    :goto_31
    iget v1, v7, Lru/rustore/sdk/pay/internal/t3$c$f;->a:I

    .line 346
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(I)V

    goto/16 :goto_1a

    .line 347
    :cond_44
    instance-of v7, v2, Lru/rustore/sdk/pay/internal/t3$c$a;

    if-eqz v7, :cond_4c

    move-object v7, v2

    check-cast v7, Lru/rustore/sdk/pay/internal/t3$c$a;

    .line 348
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Z)V

    .line 349
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    if-nez v1, :cond_45

    goto :goto_32

    .line 350
    :cond_45
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 351
    :goto_32
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_46

    goto :goto_33

    .line 352
    :cond_46
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 353
    :goto_33
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    if-nez v1, :cond_47

    goto :goto_34

    .line 354
    :cond_47
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 355
    :goto_34
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_48

    goto :goto_35

    .line 356
    :cond_48
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 357
    :goto_35
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_49

    goto :goto_36

    :cond_49
    sget v8, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_unavailable:I

    invoke-virtual {v0, v8}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 358
    :goto_36
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-eqz v1, :cond_4a

    invoke-virtual {v0, v1, v6}, Lru/rustore/sdk/pay/internal/lg;->a(Landroid/widget/TextView;Z)V

    .line 359
    :cond_4a
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_4b

    goto :goto_37

    .line 360
    :cond_4b
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 361
    :goto_37
    iget v1, v7, Lru/rustore/sdk/pay/internal/t3$c$a;->a:I

    .line 362
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(I)V

    goto/16 :goto_1a

    .line 363
    :cond_4c
    instance-of v7, v2, Lru/rustore/sdk/pay/internal/t3$d;

    if-eqz v7, :cond_55

    move-object v7, v2

    check-cast v7, Lru/rustore/sdk/pay/internal/t3$d;

    .line 364
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Z)V

    .line 365
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    if-nez v1, :cond_4d

    goto :goto_38

    .line 366
    :cond_4d
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 367
    :goto_38
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_4e

    goto :goto_39

    .line 368
    :cond_4e
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 369
    :goto_39
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_4f

    goto :goto_3a

    :cond_4f
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v8

    sget v9, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_total_count:I

    .line 370
    iget v10, v7, Lru/rustore/sdk/pay/internal/t3$d;->a:I

    .line 371
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 v11, 0x1

    new-array v12, v11, [Ljava/lang/Object;

    aput-object v10, v12, v6

    invoke-virtual {v8, v9, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 372
    :goto_3a
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    if-nez v1, :cond_50

    goto :goto_3b

    .line 373
    :cond_50
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 374
    :goto_3b
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    if-nez v1, :cond_51

    goto :goto_3c

    :cond_51
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v8

    sget v9, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_withdraw_count:I

    .line 375
    iget v10, v7, Lru/rustore/sdk/pay/internal/t3$d;->b:I

    .line 376
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 v11, 0x1

    new-array v12, v11, [Ljava/lang/Object;

    aput-object v10, v12, v6

    invoke-virtual {v8, v9, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 377
    :goto_3c
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_52

    goto :goto_3d

    .line 378
    :cond_52
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 379
    :goto_3d
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_53

    goto :goto_3e

    .line 380
    :cond_53
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 381
    :goto_3e
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_54

    goto :goto_3f

    :cond_54
    const/4 v11, 0x1

    invoke-virtual {v1, v11}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->setChecked(Z)V

    .line 382
    :goto_3f
    iget v1, v7, Lru/rustore/sdk/pay/internal/t3$d;->c:I

    .line 383
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(I)V

    goto/16 :goto_1a

    .line 384
    :cond_55
    instance-of v7, v2, Lru/rustore/sdk/pay/internal/t3$a;

    if-eqz v7, :cond_5e

    move-object v7, v2

    check-cast v7, Lru/rustore/sdk/pay/internal/t3$a;

    .line 385
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Z)V

    .line 386
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    if-nez v1, :cond_56

    goto :goto_40

    .line 387
    :cond_56
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 388
    :goto_40
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_57

    goto :goto_41

    .line 389
    :cond_57
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 390
    :goto_41
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    if-nez v1, :cond_58

    goto :goto_42

    :cond_58
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v8

    sget v9, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_total_count:I

    .line 391
    iget v10, v7, Lru/rustore/sdk/pay/internal/t3$a;->a:I

    .line 392
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 v11, 0x1

    new-array v12, v11, [Ljava/lang/Object;

    aput-object v10, v12, v6

    invoke-virtual {v8, v9, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 393
    :goto_42
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    if-nez v1, :cond_59

    goto :goto_43

    .line 394
    :cond_59
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 395
    :goto_43
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    if-nez v1, :cond_5a

    const/4 v11, 0x1

    goto :goto_44

    :cond_5a
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v8

    .line 396
    sget v9, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_withdraw_count:I

    .line 397
    iget v10, v7, Lru/rustore/sdk/pay/internal/t3$a;->b:I

    .line 398
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 v11, 0x1

    new-array v12, v11, [Ljava/lang/Object;

    aput-object v10, v12, v6

    .line 399
    invoke-virtual {v8, v9, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 400
    :goto_44
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    if-nez v1, :cond_5b

    goto :goto_45

    .line 401
    :cond_5b
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 402
    :goto_45
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_5c

    goto :goto_46

    .line 403
    :cond_5c
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 404
    :goto_46
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    if-nez v1, :cond_5d

    goto :goto_47

    :cond_5d
    invoke-virtual {v1, v6}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->setChecked(Z)V

    .line 405
    :goto_47
    iget v1, v7, Lru/rustore/sdk/pay/internal/t3$a;->c:I

    .line 406
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lg;->a(I)V

    goto :goto_48

    :cond_5e
    const/4 v11, 0x1

    .line 407
    instance-of v1, v2, Lru/rustore/sdk/pay/internal/t3$b;

    if-eqz v1, :cond_60

    .line 408
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->g:Landroid/view/View;

    if-nez v1, :cond_5f

    goto :goto_48

    .line 409
    :cond_5f
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    :cond_60
    :goto_48
    if-nez v4, :cond_62

    .line 410
    instance-of v1, v2, Lru/rustore/sdk/pay/internal/t3$c$f;

    if-eqz v1, :cond_61

    goto :goto_49

    :cond_61
    const/4 v4, 0x0

    goto :goto_4a

    :cond_62
    :goto_49
    const/4 v4, 0x1

    .line 411
    :goto_4a
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lg;->u:Landroid/view/View;

    if-nez v1, :cond_63

    return-void

    :cond_63
    if-eqz v3, :cond_64

    if-nez v4, :cond_65

    :cond_64
    const/4 v5, 0x0

    .line 412
    :cond_65
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
    .end packed-switch
.end method

.method public final a(Z)V
    .locals 4

    .line 418
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->K:Landroid/view/View;

    const/16 v1, 0x8

    const/4 v2, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p1, :cond_1

    const/4 v3, 0x0

    goto :goto_0

    :cond_1
    const/16 v3, 0x8

    .line 419
    :goto_0
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 420
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->L:Landroid/view/View;

    if-nez v0, :cond_2

    return-void

    :cond_2
    if-eqz p1, :cond_3

    const/4 v1, 0x0

    .line 421
    :cond_3
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final a(ZZZZZZZ)V
    .locals 3

    .line 41
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->g:Landroid/view/View;

    const/16 v1, 0x8

    if-nez v0, :cond_0

    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 43
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->h:Landroid/widget/LinearLayout;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 45
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->d:Landroid/widget/ImageView;

    if-nez v0, :cond_2

    goto :goto_3

    :cond_2
    if-nez p6, :cond_3

    const/4 p6, 0x0

    goto :goto_2

    :cond_3
    const/16 p6, 0x8

    .line 46
    :goto_2
    invoke-virtual {v0, p6}, Landroid/view/View;->setVisibility(I)V

    .line 47
    :goto_3
    iget-object p6, p0, Lru/rustore/sdk/pay/internal/lg;->e:Landroid/widget/TextView;

    if-nez p6, :cond_4

    goto :goto_5

    :cond_4
    if-eqz p1, :cond_5

    const/4 p1, 0x0

    goto :goto_4

    :cond_5
    const/16 p1, 0x8

    .line 48
    :goto_4
    invoke-virtual {p6, p1}, Landroid/view/View;->setVisibility(I)V

    .line 49
    :goto_5
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->f:Landroid/view/View;

    if-nez p1, :cond_6

    goto :goto_7

    :cond_6
    if-eqz p4, :cond_7

    const/4 p4, 0x0

    goto :goto_6

    :cond_7
    const/16 p4, 0x8

    .line 50
    :goto_6
    invoke-virtual {p1, p4}, Landroid/view/View;->setVisibility(I)V

    .line 51
    :goto_7
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->d0:Landroid/widget/TextView;

    if-nez p1, :cond_8

    goto :goto_9

    :cond_8
    if-eqz p2, :cond_9

    const/4 p2, 0x0

    goto :goto_8

    :cond_9
    const/16 p2, 0x8

    .line 52
    :goto_8
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 53
    :goto_9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->f0:Landroid/widget/TextView;

    if-nez p1, :cond_a

    goto :goto_b

    :cond_a
    if-eqz p3, :cond_b

    const/4 p2, 0x0

    goto :goto_a

    :cond_b
    const/16 p2, 0x8

    .line 54
    :goto_a
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 55
    :goto_b
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->s0:Landroid/view/View;

    if-nez p1, :cond_c

    goto :goto_c

    :cond_c
    if-eqz p5, :cond_d

    const/4 v1, 0x0

    .line 56
    :cond_d
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    :goto_c
    if-eqz p7, :cond_f

    .line 57
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->e0:Landroid/widget/TextView;

    if-nez p1, :cond_e

    goto :goto_d

    .line 58
    :cond_e
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    :cond_f
    :goto_d
    return-void
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    :goto_0
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/lg;->E:Lru/rustore/sdk/pay/internal/f5;

    .line 10
    .line 11
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/lg;->c0:Lru/rustore/sdk/pay/internal/wb;

    .line 12
    .line 13
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->c:Lru/rustore/sdk/reactive/core/Disposable;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 25
    .line 26
    .line 27
    :cond_2
    const/4 v0, 0x1

    .line 28
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 29
    .line 30
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 10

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->d:Landroid/widget/ImageView;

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->e:Landroid/widget/TextView;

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->f:Landroid/view/View;

    .line 33
    .line 34
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_progress_indicator_layout:I

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->g:Landroid/view/View;

    .line 41
    .line 42
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_content_layout:I

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Landroid/widget/LinearLayout;

    .line 49
    .line 50
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->h:Landroid/widget/LinearLayout;

    .line 51
    .line 52
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_image:I

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Landroid/widget/ImageView;

    .line 59
    .line 60
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->i:Landroid/widget/ImageView;

    .line 61
    .line 62
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_title:I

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
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->j:Landroid/widget/TextView;

    .line 71
    .line 72
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_subtitle:I

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    check-cast p2, Landroid/widget/TextView;

    .line 79
    .line 80
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->k:Landroid/widget/TextView;

    .line 81
    .line 82
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_price_cell:I

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->l:Landroid/view/View;

    .line 89
    .line 90
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_price:I

    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Landroid/widget/TextView;

    .line 97
    .line 98
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->m:Landroid/widget/TextView;

    .line 99
    .line 100
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_original_price:I

    .line 101
    .line 102
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    check-cast p2, Landroid/widget/TextView;

    .line 107
    .line 108
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->n:Landroid/widget/TextView;

    .line 109
    .line 110
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_purchase_interval:I

    .line 111
    .line 112
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    check-cast p2, Landroid/widget/TextView;

    .line 117
    .line 118
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->o:Landroid/widget/TextView;

    .line 119
    .line 120
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_details_original_price:I

    .line 121
    .line 122
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    check-cast p2, Landroid/widget/TextView;

    .line 127
    .line 128
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->r:Landroid/widget/TextView;

    .line 129
    .line 130
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_details_discount_icon:I

    .line 131
    .line 132
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    check-cast p2, Landroid/widget/ImageView;

    .line 137
    .line 138
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->p:Landroid/widget/ImageView;

    .line 139
    .line 140
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_price_details_layout:I

    .line 141
    .line 142
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->q:Landroid/view/View;

    .line 147
    .line 148
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_price_discount_layout:I

    .line 149
    .line 150
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->G:Landroid/view/View;

    .line 155
    .line 156
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_price_bonuses_discount_layout:I

    .line 157
    .line 158
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->H:Landroid/view/View;

    .line 163
    .line 164
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_discount:I

    .line 165
    .line 166
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    check-cast p2, Landroid/widget/TextView;

    .line 171
    .line 172
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->s:Landroid/widget/TextView;

    .line 173
    .line 174
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_discount:I

    .line 175
    .line 176
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    check-cast p2, Landroid/widget/TextView;

    .line 181
    .line 182
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->I:Landroid/widget/TextView;

    .line 183
    .line 184
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_total_price:I

    .line 185
    .line 186
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    check-cast p2, Landroid/widget/TextView;

    .line 191
    .line 192
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->t:Landroid/widget/TextView;

    .line 193
    .line 194
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_root_discount_layout:I

    .line 195
    .line 196
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->u:Landroid/view/View;

    .line 201
    .line 202
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupons_cell_layout:I

    .line 203
    .line 204
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->v:Landroid/view/View;

    .line 209
    .line 210
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_content_layout:I

    .line 211
    .line 212
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->x:Landroid/view/View;

    .line 217
    .line 218
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_selection_title:I

    .line 219
    .line 220
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    check-cast p2, Landroid/widget/TextView;

    .line 225
    .line 226
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->w:Landroid/widget/TextView;

    .line 227
    .line 228
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupons_count:I

    .line 229
    .line 230
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    check-cast p2, Landroid/widget/TextView;

    .line 235
    .line 236
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->y:Landroid/widget/TextView;

    .line 237
    .line 238
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_selected_coupon_nominal_layout:I

    .line 239
    .line 240
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->z:Landroid/view/View;

    .line 245
    .line 246
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_selected_coupon_nominal:I

    .line 247
    .line 248
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    check-cast p2, Landroid/widget/TextView;

    .line 253
    .line 254
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->A:Landroid/widget/TextView;

    .line 255
    .line 256
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_unselect_coupon_icon:I

    .line 257
    .line 258
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->B:Landroid/view/View;

    .line 263
    .line 264
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_open_coupon_list_icon:I

    .line 265
    .line 266
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->C:Landroid/view/View;

    .line 271
    .line 272
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_list:I

    .line 273
    .line 274
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 275
    .line 276
    .line 277
    move-result-object p2

    .line 278
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 279
    .line 280
    new-instance v0, Lru/rustore/sdk/pay/internal/f5;

    .line 281
    .line 282
    new-instance v1, Lru/rustore/sdk/pay/internal/pg;

    .line 283
    .line 284
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 285
    .line 286
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    check-cast v2, Lru/rustore/sdk/pay/internal/gh;

    .line 291
    .line 292
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/pg;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 293
    .line 294
    .line 295
    invoke-direct {v0, v1}, Lru/rustore/sdk/pay/internal/f5;-><init>(Lru/rustore/sdk/pay/internal/pg;)V

    .line 296
    .line 297
    .line 298
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/lg;->E:Lru/rustore/sdk/pay/internal/f5;

    .line 299
    .line 300
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->G(Lׅ/ta1;)V

    .line 301
    .line 302
    .line 303
    new-instance v0, Lru/rustore/sdk/pay/internal/no;

    .line 304
    .line 305
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    sget v2, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_l:I

    .line 310
    .line 311
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 312
    .line 313
    .line 314
    move-result v1

    .line 315
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    sget v3, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_xs:I

    .line 320
    .line 321
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 322
    .line 323
    .line 324
    move-result v2

    .line 325
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    sget v4, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_l:I

    .line 330
    .line 331
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    invoke-direct {v0, v1, v2, v3}, Lru/rustore/sdk/pay/internal/no;-><init>(III)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->Х(Lׅ/wa1;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->I()V

    .line 342
    .line 343
    .line 344
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->D:Landroidx/recyclerview/widget/RecyclerView;

    .line 345
    .line 346
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_selection_hint:I

    .line 347
    .line 348
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 349
    .line 350
    .line 351
    move-result-object p2

    .line 352
    check-cast p2, Landroid/widget/TextView;

    .line 353
    .line 354
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->F:Landroid/widget/TextView;

    .line 355
    .line 356
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_cell_layout:I

    .line 357
    .line 358
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 359
    .line 360
    .line 361
    move-result-object p2

    .line 362
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->J:Landroid/view/View;

    .line 363
    .line 364
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_top_space:I

    .line 365
    .line 366
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 367
    .line 368
    .line 369
    move-result-object p2

    .line 370
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->K:Landroid/view/View;

    .line 371
    .line 372
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_divider:I

    .line 373
    .line 374
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 375
    .line 376
    .line 377
    move-result-object p2

    .line 378
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->L:Landroid/view/View;

    .line 379
    .line 380
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_total_count:I

    .line 381
    .line 382
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 383
    .line 384
    .line 385
    move-result-object p2

    .line 386
    check-cast p2, Landroid/widget/TextView;

    .line 387
    .line 388
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->M:Landroid/widget/TextView;

    .line 389
    .line 390
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_withdraw_count:I

    .line 391
    .line 392
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 393
    .line 394
    .line 395
    move-result-object p2

    .line 396
    check-cast p2, Landroid/widget/TextView;

    .line 397
    .line 398
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->N:Landroid/widget/TextView;

    .line 399
    .line 400
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_status_text:I

    .line 401
    .line 402
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 403
    .line 404
    .line 405
    move-result-object p2

    .line 406
    check-cast p2, Landroid/widget/TextView;

    .line 407
    .line 408
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->O:Landroid/widget/TextView;

    .line 409
    .line 410
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_switcher:I

    .line 411
    .line 412
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 413
    .line 414
    .line 415
    move-result-object p2

    .line 416
    check-cast p2, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    .line 417
    .line 418
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->P:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    .line 419
    .line 420
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_accumulate_view:I

    .line 421
    .line 422
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 423
    .line 424
    .line 425
    move-result-object p2

    .line 426
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->Q:Landroid/view/View;

    .line 427
    .line 428
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_bonuses_accumulate_count:I

    .line 429
    .line 430
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 431
    .line 432
    .line 433
    move-result-object p2

    .line 434
    check-cast p2, Landroid/widget/TextView;

    .line 435
    .line 436
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->R:Landroid/widget/TextView;

    .line 437
    .line 438
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_basic_purchase_button_layout:I

    .line 439
    .line 440
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 441
    .line 442
    .line 443
    move-result-object p2

    .line 444
    check-cast p2, Landroid/widget/FrameLayout;

    .line 445
    .line 446
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->U:Landroid/widget/FrameLayout;

    .line 447
    .line 448
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_purchase_button:I

    .line 449
    .line 450
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 451
    .line 452
    .line 453
    move-result-object p2

    .line 454
    check-cast p2, Landroid/widget/Button;

    .line 455
    .line 456
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->V:Landroid/widget/Button;

    .line 457
    .line 458
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_sbp_purchase_button:I

    .line 459
    .line 460
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 461
    .line 462
    .line 463
    move-result-object p2

    .line 464
    check-cast p2, Landroid/widget/FrameLayout;

    .line 465
    .line 466
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->W:Landroid/widget/FrameLayout;

    .line 467
    .line 468
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_sber_pay_purchase_button:I

    .line 469
    .line 470
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 471
    .line 472
    .line 473
    move-result-object p2

    .line 474
    check-cast p2, Landroid/widget/FrameLayout;

    .line 475
    .line 476
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->Y:Landroid/widget/FrameLayout;

    .line 477
    .line 478
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_erip_purchase_button:I

    .line 479
    .line 480
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 481
    .line 482
    .line 483
    move-result-object p2

    .line 484
    check-cast p2, Landroid/widget/FrameLayout;

    .line 485
    .line 486
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->a0:Landroid/widget/FrameLayout;

    .line 487
    .line 488
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->W:Landroid/widget/FrameLayout;

    .line 489
    .line 490
    const/4 v0, 0x0

    .line 491
    if-eqz p2, :cond_0

    .line 492
    .line 493
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_sbp_purchase_button_price:I

    .line 494
    .line 495
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 496
    .line 497
    .line 498
    move-result-object p2

    .line 499
    check-cast p2, Landroid/widget/TextView;

    .line 500
    .line 501
    goto :goto_0

    .line 502
    :cond_0
    move-object p2, v0

    .line 503
    :goto_0
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->X:Landroid/widget/TextView;

    .line 504
    .line 505
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->Y:Landroid/widget/FrameLayout;

    .line 506
    .line 507
    if-eqz p2, :cond_1

    .line 508
    .line 509
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_sber_pay_purchase_button_price:I

    .line 510
    .line 511
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 512
    .line 513
    .line 514
    move-result-object p2

    .line 515
    check-cast p2, Landroid/widget/TextView;

    .line 516
    .line 517
    goto :goto_1

    .line 518
    :cond_1
    move-object p2, v0

    .line 519
    :goto_1
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->Z:Landroid/widget/TextView;

    .line 520
    .line 521
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->a0:Landroid/widget/FrameLayout;

    .line 522
    .line 523
    if-eqz p2, :cond_2

    .line 524
    .line 525
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_erip_purchase_button_price:I

    .line 526
    .line 527
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 528
    .line 529
    .line 530
    move-result-object p2

    .line 531
    check-cast p2, Landroid/widget/TextView;

    .line 532
    .line 533
    goto :goto_2

    .line 534
    :cond_2
    move-object p2, v0

    .line 535
    :goto_2
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->b0:Landroid/widget/TextView;

    .line 536
    .line 537
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_method_block:I

    .line 538
    .line 539
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 540
    .line 541
    .line 542
    move-result-object p2

    .line 543
    check-cast p2, Landroid/widget/LinearLayout;

    .line 544
    .line 545
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->S:Landroid/widget/LinearLayout;

    .line 546
    .line 547
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_methods:I

    .line 548
    .line 549
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 550
    .line 551
    .line 552
    move-result-object p2

    .line 553
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 554
    .line 555
    new-instance v1, Lru/rustore/sdk/pay/internal/wb;

    .line 556
    .line 557
    new-instance v2, Lru/rustore/sdk/pay/internal/qg;

    .line 558
    .line 559
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 560
    .line 561
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v3

    .line 565
    check-cast v3, Lru/rustore/sdk/pay/internal/gh;

    .line 566
    .line 567
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/internal/qg;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 568
    .line 569
    .line 570
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/wb;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 571
    .line 572
    .line 573
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/lg;->c0:Lru/rustore/sdk/pay/internal/wb;

    .line 574
    .line 575
    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/RecyclerView;->G(Lׅ/ta1;)V

    .line 576
    .line 577
    .line 578
    new-instance v1, Lru/rustore/sdk/pay/internal/no;

    .line 579
    .line 580
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 581
    .line 582
    .line 583
    move-result-object v2

    .line 584
    sget v3, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_l:I

    .line 585
    .line 586
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 587
    .line 588
    .line 589
    move-result v2

    .line 590
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    sget v4, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_xs:I

    .line 595
    .line 596
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 597
    .line 598
    .line 599
    move-result v3

    .line 600
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 601
    .line 602
    .line 603
    move-result-object v4

    .line 604
    sget v5, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_l:I

    .line 605
    .line 606
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 607
    .line 608
    .line 609
    move-result v4

    .line 610
    invoke-direct {v1, v2, v3, v4}, Lru/rustore/sdk/pay/internal/no;-><init>(III)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/RecyclerView;->Х(Lׅ/wa1;)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->I()V

    .line 617
    .line 618
    .line 619
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 620
    .line 621
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_offer_consent:I

    .line 622
    .line 623
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 624
    .line 625
    .line 626
    move-result-object p2

    .line 627
    check-cast p2, Landroid/widget/TextView;

    .line 628
    .line 629
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->d0:Landroid/widget/TextView;

    .line 630
    .line 631
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_erip_guide:I

    .line 632
    .line 633
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 634
    .line 635
    .line 636
    move-result-object p2

    .line 637
    check-cast p2, Landroid/widget/TextView;

    .line 638
    .line 639
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->e0:Landroid/widget/TextView;

    .line 640
    .line 641
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_unauthorized_conditions:I

    .line 642
    .line 643
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 644
    .line 645
    .line 646
    move-result-object p2

    .line 647
    check-cast p2, Landroid/widget/TextView;

    .line 648
    .line 649
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->f0:Landroid/widget/TextView;

    .line 650
    .line 651
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_discount_error_anchor:I

    .line 652
    .line 653
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 654
    .line 655
    .line 656
    move-result-object p2

    .line 657
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 658
    .line 659
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_promo_tariff_cell:I

    .line 660
    .line 661
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 662
    .line 663
    .line 664
    move-result-object p2

    .line 665
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->h0:Landroid/view/View;

    .line 666
    .line 667
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_promo_tariff_interval:I

    .line 668
    .line 669
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 670
    .line 671
    .line 672
    move-result-object p2

    .line 673
    check-cast p2, Landroid/widget/TextView;

    .line 674
    .line 675
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->i0:Landroid/widget/TextView;

    .line 676
    .line 677
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_promo_tariff_price:I

    .line 678
    .line 679
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 680
    .line 681
    .line 682
    move-result-object p2

    .line 683
    check-cast p2, Landroid/widget/TextView;

    .line 684
    .line 685
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->j0:Landroid/widget/TextView;

    .line 686
    .line 687
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_start_tariff_cell:I

    .line 688
    .line 689
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 690
    .line 691
    .line 692
    move-result-object p2

    .line 693
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->k0:Landroid/view/View;

    .line 694
    .line 695
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_start_tariff_interval:I

    .line 696
    .line 697
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 698
    .line 699
    .line 700
    move-result-object p2

    .line 701
    check-cast p2, Landroid/widget/TextView;

    .line 702
    .line 703
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->l0:Landroid/widget/TextView;

    .line 704
    .line 705
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_start_tariff_price:I

    .line 706
    .line 707
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 708
    .line 709
    .line 710
    move-result-object p2

    .line 711
    check-cast p2, Landroid/widget/TextView;

    .line 712
    .line 713
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->m0:Landroid/widget/TextView;

    .line 714
    .line 715
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_standard_tariff_cell:I

    .line 716
    .line 717
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 718
    .line 719
    .line 720
    move-result-object p2

    .line 721
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->n0:Landroid/view/View;

    .line 722
    .line 723
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_standard_tariff_interval:I

    .line 724
    .line 725
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 726
    .line 727
    .line 728
    move-result-object p2

    .line 729
    check-cast p2, Landroid/widget/TextView;

    .line 730
    .line 731
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->o0:Landroid/widget/TextView;

    .line 732
    .line 733
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_standard_tariff_price:I

    .line 734
    .line 735
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 736
    .line 737
    .line 738
    move-result-object p2

    .line 739
    check-cast p2, Landroid/widget/TextView;

    .line 740
    .line 741
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->p0:Landroid/widget/TextView;

    .line 742
    .line 743
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_subscription_tariffs_layout:I

    .line 744
    .line 745
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 746
    .line 747
    .line 748
    move-result-object p2

    .line 749
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->r0:Landroid/view/View;

    .line 750
    .line 751
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_subscription_total_price:I

    .line 752
    .line 753
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 754
    .line 755
    .line 756
    move-result-object p2

    .line 757
    check-cast p2, Landroid/widget/TextView;

    .line 758
    .line 759
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->q0:Landroid/widget/TextView;

    .line 760
    .line 761
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_subscription_promo_tariff_purchase_content:I

    .line 762
    .line 763
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 764
    .line 765
    .line 766
    move-result-object p2

    .line 767
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->s0:Landroid/view/View;

    .line 768
    .line 769
    if-eqz p2, :cond_3

    .line 770
    .line 771
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_subscription_promo_tariff_text:I

    .line 772
    .line 773
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 774
    .line 775
    .line 776
    move-result-object p2

    .line 777
    check-cast p2, Landroid/widget/TextView;

    .line 778
    .line 779
    goto :goto_3

    .line 780
    :cond_3
    move-object p2, v0

    .line 781
    :goto_3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lg;->t0:Landroid/widget/TextView;

    .line 782
    .line 783
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_info:I

    .line 784
    .line 785
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 786
    .line 787
    .line 788
    move-result-object p1

    .line 789
    check-cast p1, Landroid/widget/LinearLayout;

    .line 790
    .line 791
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->u0:Landroid/widget/LinearLayout;

    .line 792
    .line 793
    if-eqz p1, :cond_4

    .line 794
    .line 795
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_name:I

    .line 796
    .line 797
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 798
    .line 799
    .line 800
    move-result-object p1

    .line 801
    check-cast p1, Landroid/widget/TextView;

    .line 802
    .line 803
    goto :goto_4

    .line 804
    :cond_4
    move-object p1, v0

    .line 805
    :goto_4
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->v0:Landroid/widget/TextView;

    .line 806
    .line 807
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->u0:Landroid/widget/LinearLayout;

    .line 808
    .line 809
    if-eqz p1, :cond_5

    .line 810
    .line 811
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_avatar:I

    .line 812
    .line 813
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 814
    .line 815
    .line 816
    move-result-object p1

    .line 817
    check-cast p1, Landroid/widget/ImageView;

    .line 818
    .line 819
    goto :goto_5

    .line 820
    :cond_5
    move-object p1, v0

    .line 821
    :goto_5
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->w0:Landroid/widget/ImageView;

    .line 822
    .line 823
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->u0:Landroid/widget/LinearLayout;

    .line 824
    .line 825
    if-eqz p1, :cond_6

    .line 826
    .line 827
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_info_action_icon:I

    .line 828
    .line 829
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 830
    .line 831
    .line 832
    move-result-object p1

    .line 833
    check-cast p1, Landroid/widget/ImageView;

    .line 834
    .line 835
    goto :goto_6

    .line 836
    :cond_6
    move-object p1, v0

    .line 837
    :goto_6
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->x0:Landroid/widget/ImageView;

    .line 838
    .line 839
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/lg;->a()V

    .line 840
    .line 841
    .line 842
    sget p1, Lru/rustore/sdk/pay/R$string;->sdk_pay_unauthorized_user_purchase_conditions:I

    .line 843
    .line 844
    invoke-virtual {p0, p1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 845
    .line 846
    .line 847
    move-result-object p1

    .line 848
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    .line 849
    .line 850
    .line 851
    move-result-object p2

    .line 852
    sget v1, Lru/rustore/sdk/pay/R$attr;->sdk_pay_text_accent:I

    .line 853
    .line 854
    sget v2, Lru/rustore/sdk/pay/R$color;->sdk_pay_text_accent_light:I

    .line 855
    .line 856
    invoke-static {p2, v1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 857
    .line 858
    .line 859
    move-result v1

    .line 860
    invoke-static {p2, v1}, Lׅ/t8;->B(Landroid/content/Context;I)I

    .line 861
    .line 862
    .line 863
    move-result p2

    .line 864
    new-instance v1, Landroid/text/SpannableString;

    .line 865
    .line 866
    invoke-direct {v1, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 867
    .line 868
    .line 869
    sget v2, Lru/rustore/sdk/pay/R$string;->sdk_pay_offer_link_text:I

    .line 870
    .line 871
    invoke-virtual {p0, v2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 872
    .line 873
    .line 874
    move-result-object v2

    .line 875
    new-instance v3, Lru/rustore/sdk/pay/internal/ng;

    .line 876
    .line 877
    invoke-direct {v3, p0}, Lru/rustore/sdk/pay/internal/ng;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 878
    .line 879
    .line 880
    invoke-static {v1, p1, v2, p2, v3}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/text/SpannableString;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V

    .line 881
    .line 882
    .line 883
    sget v2, Lru/rustore/sdk/pay/R$string;->sdk_pay_unauthorized_user_purchase_conditions_policy:I

    .line 884
    .line 885
    invoke-virtual {p0, v2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 886
    .line 887
    .line 888
    move-result-object v2

    .line 889
    new-instance v3, Lru/rustore/sdk/pay/internal/og;

    .line 890
    .line 891
    invoke-direct {v3, p0}, Lru/rustore/sdk/pay/internal/og;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 892
    .line 893
    .line 894
    invoke-static {v1, p1, v2, p2, v3}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/text/SpannableString;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V

    .line 895
    .line 896
    .line 897
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->f0:Landroid/widget/TextView;

    .line 898
    .line 899
    if-nez p1, :cond_7

    .line 900
    .line 901
    goto :goto_7

    .line 902
    :cond_7
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 903
    .line 904
    .line 905
    :goto_7
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->f0:Landroid/widget/TextView;

    .line 906
    .line 907
    if-nez p1, :cond_8

    .line 908
    .line 909
    goto :goto_8

    .line 910
    :cond_8
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 911
    .line 912
    .line 913
    move-result-object p2

    .line 914
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 915
    .line 916
    .line 917
    :goto_8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->d0:Landroid/widget/TextView;

    .line 918
    .line 919
    if-eqz p1, :cond_9

    .line 920
    .line 921
    sget p2, Lru/rustore/sdk/pay/R$string;->sdk_pay_offer_consent:I

    .line 922
    .line 923
    invoke-virtual {p0, p2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object p2

    .line 927
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_offer_link_text:I

    .line 928
    .line 929
    invoke-virtual {p0, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 930
    .line 931
    .line 932
    move-result-object v1

    .line 933
    new-instance v2, Lru/rustore/sdk/pay/internal/mg;

    .line 934
    .line 935
    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/mg;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 936
    .line 937
    .line 938
    invoke-static {p1, p2, v1, v2}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 939
    .line 940
    .line 941
    :cond_9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 942
    .line 943
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object p1

    .line 947
    check-cast p1, Lru/rustore/sdk/pay/internal/gh;

    .line 948
    .line 949
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/gh;->e:Lru/rustore/sdk/reactive/subject/StateSubject;

    .line 950
    .line 951
    const/4 p2, 0x1

    .line 952
    invoke-static {p1, v0, p2, v0}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 953
    .line 954
    .line 955
    move-result-object p1

    .line 956
    sget-object v1, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 957
    .line 958
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 959
    .line 960
    .line 961
    move-result-object v2

    .line 962
    const/4 v3, 0x2

    .line 963
    invoke-static {p1, v2, v0, v3, v0}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 964
    .line 965
    .line 966
    move-result-object v4

    .line 967
    new-instance v7, Lru/rustore/sdk/pay/internal/sg;

    .line 968
    .line 969
    invoke-direct {v7, p0}, Lru/rustore/sdk/pay/internal/sg;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 970
    .line 971
    .line 972
    const/4 v8, 0x3

    .line 973
    const/4 v9, 0x0

    .line 974
    const/4 v5, 0x0

    .line 975
    const/4 v6, 0x0

    .line 976
    invoke-static/range {v4 .. v9}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 977
    .line 978
    .line 979
    move-result-object p1

    .line 980
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 981
    .line 982
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 983
    .line 984
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 985
    .line 986
    .line 987
    move-result-object p1

    .line 988
    check-cast p1, Lru/rustore/sdk/pay/internal/gh;

    .line 989
    .line 990
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/gh;->g:Lru/rustore/sdk/reactive/subject/Subject;

    .line 991
    .line 992
    invoke-static {p1, v0, p2, v0}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 993
    .line 994
    .line 995
    move-result-object p1

    .line 996
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 997
    .line 998
    .line 999
    move-result-object p2

    .line 1000
    invoke-static {p1, p2, v0, v3, v0}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v4

    .line 1004
    new-instance v7, Lru/rustore/sdk/pay/internal/rg;

    .line 1005
    .line 1006
    invoke-direct {v7, p0}, Lru/rustore/sdk/pay/internal/rg;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 1007
    .line 1008
    .line 1009
    invoke-static/range {v4 .. v9}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 1010
    .line 1011
    .line 1012
    move-result-object p1

    .line 1013
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/lg;->c:Lru/rustore/sdk/reactive/core/Disposable;

    .line 1014
    .line 1015
    return-void
.end method
