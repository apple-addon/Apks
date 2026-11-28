.class public final Lru/rustore/sdk/pay/IntentInteractor;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lru/rustore/sdk/pay/internal/n8;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/n8;)V
    .locals 1

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/IntentInteractor;->В:Lru/rustore/sdk/pay/internal/n8;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic proceedIntent$default(Lru/rustore/sdk/pay/IntentInteractor;Landroid/content/Intent;Lru/rustore/sdk/pay/model/SdkTheme;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, Lru/rustore/sdk/pay/model/SdkTheme;->LIGHT:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Lru/rustore/sdk/pay/IntentInteractor;->proceedIntent(Landroid/content/Intent;Lru/rustore/sdk/pay/model/SdkTheme;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final proceedIntent(Landroid/content/Intent;Lru/rustore/sdk/pay/model/SdkTheme;)V
    .locals 3

    .line 1
    const-string v0, "sdkTheme"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/IntentInteractor;->В:Lru/rustore/sdk/pay/internal/n8;

    .line 7
    .line 8
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/n8;->a:Lru/rustore/sdk/pay/internal/xc;

    .line 9
    .line 10
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/xc;->a:Lru/rustore/sdk/pay/internal/wc;

    .line 11
    .line 12
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/wc;->a:Lru/rustore/sdk/pay/internal/vc;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    :goto_0
    if-nez p1, :cond_2

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/n8;->b:Lru/rustore/sdk/pay/internal/x1;

    .line 30
    .line 31
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/x1;->a()Lru/rustore/sdk/pay/model/Url;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v2, p1}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    :goto_1
    if-eqz p1, :cond_4

    .line 48
    .line 49
    instance-of p1, v1, Lru/rustore/sdk/pay/internal/vc$f;

    .line 50
    .line 51
    if-nez p1, :cond_3

    .line 52
    .line 53
    instance-of p1, v1, Lru/rustore/sdk/pay/internal/vc$e;

    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    :cond_3
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/n8;->c:Lru/rustore/sdk/pay/internal/po;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/po;->a:Lru/rustore/sdk/pay/internal/oo;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/oo;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/n8;->d:Lru/rustore/sdk/pay/internal/aa;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/aa;->a:Landroid/content/Context;

    .line 78
    .line 79
    sget v0, Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity;->a:I

    .line 80
    .line 81
    const-string v0, "context"

    .line 82
    .line 83
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v0, Landroid/content/Intent;

    .line 87
    .line 88
    const-class v2, Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity;

    .line 89
    .line 90
    invoke-direct {v0, p1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 91
    .line 92
    .line 93
    const/high16 v2, 0x10000000

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 96
    .line 97
    .line 98
    const-string v2, "PAYMENT_TYPE_TAG"

    .line 99
    .line 100
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 101
    .line 102
    .line 103
    const-string v1, "SDK_THEME_TAG"

    .line 104
    .line 105
    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 109
    .line 110
    .line 111
    :cond_4
    :goto_2
    return-void
.end method
