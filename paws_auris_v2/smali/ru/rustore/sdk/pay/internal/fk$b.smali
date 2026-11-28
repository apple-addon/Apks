.class public final Lru/rustore/sdk/pay/internal/fk$b;
.super Landroid/webkit/WebViewClient;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/fk;->a(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/webkit/WebView;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/fk;


# direct methods
.method public constructor <init>(Landroid/webkit/WebView;Lru/rustore/sdk/pay/internal/fk;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/fk$b;->a:Landroid/webkit/WebView;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/fk$b;->b:Lru/rustore/sdk/pay/internal/fk;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$b;->b:Lru/rustore/sdk/pay/internal/fk;

    .line 5
    .line 6
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fk;->c:Landroid/webkit/WebView;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$b;->b:Lru/rustore/sdk/pay/internal/fk;

    .line 17
    .line 18
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fk;->d:Landroid/view/View;

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 p2, 0x8

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public final onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$b;->a:Landroid/webkit/WebView;

    .line 5
    .line 6
    const-string p2, "javascript: window.parent.addEventListener(\'message\',function(e){Android.postMessage(e.data)});"

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$b;->b:Lru/rustore/sdk/pay/internal/fk;

    .line 12
    .line 13
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fk;->d:Landroid/view/View;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$b;->b:Lru/rustore/sdk/pay/internal/fk;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/B;->requireArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "paymentUrl"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_3

    .line 14
    .line 15
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->F1:Lkotlin/Lazy;

    .line 21
    .line 22
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lru/rustore/sdk/pay/internal/mu;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {p2, p1}, Lru/rustore/sdk/pay/internal/mu;->a(Landroid/webkit/WebResourceRequest;Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$b;->b:Lru/rustore/sdk/pay/internal/fk;

    .line 38
    .line 39
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fk;->a:Lkotlin/Lazy;

    .line 40
    .line 41
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lru/rustore/sdk/pay/internal/mk;

    .line 46
    .line 47
    new-instance p2, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v0, "Error description: "

    .line 50
    .line 51
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    if-eqz p3, :cond_0

    .line 55
    .line 56
    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getDescription()Ljava/lang/CharSequence;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    move-object v0, v1

    .line 62
    :goto_0
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v0, ". Error code: "

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    if-eqz p3, :cond_1

    .line 71
    .line 72
    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getErrorCode()I

    .line 73
    .line 74
    .line 75
    move-result p3

    .line 76
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    :cond_1
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p1, p2}, Lru/rustore/sdk/pay/internal/mk;->a(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_2
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 92
    .line 93
    const-string p2, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 94
    .line 95
    const/4 p3, 0x2

    .line 96
    invoke-direct {p1, p2, v1, p3, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 97
    .line 98
    .line 99
    throw p1

    .line 100
    :cond_3
    return-void
.end method

.method public final onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    sget-object p1, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->G1:Lkotlin/Lazy;

    .line 8
    .line 9
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lru/rustore/sdk/pay/internal/nu;

    .line 14
    .line 15
    invoke-virtual {p1, p2, p3}, Lru/rustore/sdk/pay/internal/nu;->a(Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 20
    .line 21
    const-string p2, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 22
    .line 23
    const/4 p3, 0x2

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p1, p2, v0, p3, v0}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    return-void
.end method

.method public final shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v0

    .line 16
    :goto_0
    const-string v2, "https://www.rustore.ru/help/legal/concent-payment-refund"

    .line 17
    .line 18
    const-string v3, "https://money.mail.ru/oferta"

    .line 19
    .line 20
    if-eqz v1, :cond_e

    .line 21
    .line 22
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/fk$b;->b:Lru/rustore/sdk/pay/internal/fk;

    .line 23
    .line 24
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/fk;->a:Lkotlin/Lazy;

    .line 25
    .line 26
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Lru/rustore/sdk/pay/internal/mk;

    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/mk;->c:Lru/rustore/sdk/pay/internal/h7;

    .line 36
    .line 37
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 38
    .line 39
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 40
    .line 41
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 42
    .line 43
    const/4 v6, 0x2

    .line 44
    if-nez v5, :cond_1

    .line 45
    .line 46
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/mk;->j:Lru/rustore/sdk/pay/internal/r9;

    .line 47
    .line 48
    const-string v7, "No active purchase found when proceeding with redirect url."

    .line 49
    .line 50
    invoke-static {v7, v0, v6, v0, v5}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 55
    .line 56
    invoke-static {v5, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v7}, Lru/rustore/sdk/pay/internal/mk;->b(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_3

    .line 63
    .line 64
    :cond_1
    instance-of v7, v5, Lru/rustore/sdk/pay/internal/j$a;

    .line 65
    .line 66
    if-eqz v7, :cond_2

    .line 67
    .line 68
    iget-object v8, v4, Lru/rustore/sdk/pay/internal/mk;->d:Lru/rustore/sdk/pay/internal/u7;

    .line 69
    .line 70
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 71
    .line 72
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 73
    .line 74
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 75
    .line 76
    if-eqz v8, :cond_4

    .line 77
    .line 78
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    instance-of v8, v5, Lru/rustore/sdk/pay/internal/j$b;

    .line 82
    .line 83
    if-eqz v8, :cond_3

    .line 84
    .line 85
    iget-object v8, v4, Lru/rustore/sdk/pay/internal/mk;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 86
    .line 87
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 88
    .line 89
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 90
    .line 91
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 92
    .line 93
    if-eqz v8, :cond_4

    .line 94
    .line 95
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    instance-of v8, v5, Lru/rustore/sdk/pay/internal/j$c;

    .line 99
    .line 100
    if-eqz v8, :cond_d

    .line 101
    .line 102
    iget-object v8, v4, Lru/rustore/sdk/pay/internal/mk;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 103
    .line 104
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 105
    .line 106
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 107
    .line 108
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 109
    .line 110
    if-eqz v8, :cond_4

    .line 111
    .line 112
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_4
    move-object v8, v0

    .line 116
    :goto_1
    iget-object v9, v4, Lru/rustore/sdk/pay/internal/mk;->a:Lru/rustore/sdk/pay/internal/es;

    .line 117
    .line 118
    iget-object v9, v9, Lru/rustore/sdk/pay/internal/es;->a:Lru/rustore/sdk/pay/internal/ds;

    .line 119
    .line 120
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    new-instance v9, Lru/rustore/sdk/pay/model/Url;

    .line 124
    .line 125
    const-string v10, "https://api-m.rustore.ru/payment/redirect/success"

    .line 126
    .line 127
    invoke-direct {v9, v10}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v9}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    invoke-static {v9, v1}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    if-eqz v9, :cond_9

    .line 139
    .line 140
    if-eqz v8, :cond_5

    .line 141
    .line 142
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/mk;->i:Lru/rustore/sdk/pay/internal/gk;

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gk;->a:Lru/rustore/sdk/pay/internal/an;

    .line 148
    .line 149
    invoke-virtual {v0, v8}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 150
    .line 151
    .line 152
    goto/16 :goto_3

    .line 153
    .line 154
    :cond_5
    if-eqz v7, :cond_6

    .line 155
    .line 156
    const-string v5, "Application purchase id was not found on success redirect"

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_6
    instance-of v7, v5, Lru/rustore/sdk/pay/internal/j$b;

    .line 160
    .line 161
    if-eqz v7, :cond_7

    .line 162
    .line 163
    const-string v5, "Product purchase id was not found on success redirect"

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_7
    instance-of v5, v5, Lru/rustore/sdk/pay/internal/j$c;

    .line 167
    .line 168
    if-eqz v5, :cond_8

    .line 169
    .line 170
    const-string v5, "Update subscription purchase id was not found on success redirect"

    .line 171
    .line 172
    :goto_2
    iget-object v7, v4, Lru/rustore/sdk/pay/internal/mk;->j:Lru/rustore/sdk/pay/internal/r9;

    .line 173
    .line 174
    new-instance v8, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 175
    .line 176
    invoke-direct {v8, v5, v0, v6, v0}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    iget-object v0, v7, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 183
    .line 184
    invoke-static {v0, v8}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v4, v5}, Lru/rustore/sdk/pay/internal/mk;->b(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    goto/16 :goto_3

    .line 191
    .line 192
    :cond_8
    new-instance p1, Lׅ/zm;

    .line 193
    .line 194
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 195
    .line 196
    .line 197
    throw p1

    .line 198
    :cond_9
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/mk;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 199
    .line 200
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/b7;->a:Lru/rustore/sdk/pay/internal/a7;

    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    new-instance v0, Lru/rustore/sdk/pay/model/Url;

    .line 206
    .line 207
    const-string v5, "https://api-m.rustore.ru/payment/redirect/fail"

    .line 208
    .line 209
    invoke-direct {v0, v5}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_b

    .line 221
    .line 222
    if-eqz v8, :cond_a

    .line 223
    .line 224
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/mk;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 225
    .line 226
    sget-object v5, Lru/rustore/sdk/pay/internal/e9$b;->a:Lru/rustore/sdk/pay/internal/e9$b;

    .line 227
    .line 228
    invoke-virtual {v0, v5}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/mk;->f:Lru/rustore/sdk/pay/internal/om;

    .line 232
    .line 233
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/om;->a:Lru/rustore/sdk/pay/internal/dj;

    .line 237
    .line 238
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 239
    .line 240
    .line 241
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dj;->a:Lru/rustore/sdk/pay/internal/hi;

    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hi;->a:Lru/rustore/sdk/pay/internal/ti;

    .line 247
    .line 248
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    sget-object v5, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 252
    .line 253
    new-instance v6, Lru/rustore/sdk/pay/internal/pi;

    .line 254
    .line 255
    invoke-direct {v6, v8}, Lru/rustore/sdk/pay/internal/pi;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v5, v6}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    sget-object v6, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 263
    .line 264
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    invoke-static {v5, v7}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    new-instance v7, Lru/rustore/sdk/pay/internal/si;

    .line 273
    .line 274
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ti;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 275
    .line 276
    invoke-direct {v7, v0}, Lru/rustore/sdk/pay/internal/si;-><init>(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    invoke-static {v5, v7}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    sget-object v5, Lru/rustore/sdk/pay/internal/gi;->a:Lru/rustore/sdk/pay/internal/gi;

    .line 284
    .line 285
    invoke-static {v0, v5}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    invoke-static {v0, v5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    new-instance v5, Lru/rustore/sdk/pay/internal/ik;

    .line 298
    .line 299
    invoke-direct {v5, v4, v8}, Lru/rustore/sdk/pay/internal/ik;-><init>(Lru/rustore/sdk/pay/internal/mk;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 300
    .line 301
    .line 302
    new-instance v6, Lru/rustore/sdk/pay/internal/jk;

    .line 303
    .line 304
    invoke-direct {v6, v4}, Lru/rustore/sdk/pay/internal/jk;-><init>(Lru/rustore/sdk/pay/internal/mk;)V

    .line 305
    .line 306
    .line 307
    invoke-static {v0, v5, v6}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/mk;->m:Ljava/util/ArrayList;

    .line 312
    .line 313
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    goto :goto_3

    .line 317
    :cond_a
    const-string v0, "Error occurred during payment by mobile phone account"

    .line 318
    .line 319
    invoke-virtual {v4, v0}, Lru/rustore/sdk/pay/internal/mk;->b(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    goto :goto_3

    .line 323
    :cond_b
    invoke-static {v3, v1}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    if-eqz v0, :cond_c

    .line 328
    .line 329
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/mk;->i:Lru/rustore/sdk/pay/internal/gk;

    .line 330
    .line 331
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 332
    .line 333
    .line 334
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gk;->a:Lru/rustore/sdk/pay/internal/an;

    .line 335
    .line 336
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    goto :goto_3

    .line 340
    :cond_c
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_f

    .line 345
    .line 346
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/mk;->i:Lru/rustore/sdk/pay/internal/gk;

    .line 347
    .line 348
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 349
    .line 350
    .line 351
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gk;->a:Lru/rustore/sdk/pay/internal/an;

    .line 352
    .line 353
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    goto :goto_3

    .line 357
    :cond_d
    new-instance p1, Lׅ/zm;

    .line 358
    .line 359
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 360
    .line 361
    .line 362
    throw p1

    .line 363
    :cond_e
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fk$b;->b:Lru/rustore/sdk/pay/internal/fk;

    .line 364
    .line 365
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fk;->a:Lkotlin/Lazy;

    .line 366
    .line 367
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Lru/rustore/sdk/pay/internal/mk;

    .line 372
    .line 373
    const-string v4, "Request url is null"

    .line 374
    .line 375
    invoke-virtual {v0, v4}, Lru/rustore/sdk/pay/internal/mk;->a(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    :cond_f
    :goto_3
    const/4 v0, 0x1

    .line 379
    if-eqz v1, :cond_10

    .line 380
    .line 381
    invoke-static {v3, v1}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 382
    .line 383
    .line 384
    move-result v3

    .line 385
    if-ne v3, v0, :cond_10

    .line 386
    .line 387
    goto :goto_4

    .line 388
    :cond_10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    if-eqz v1, :cond_11

    .line 393
    .line 394
    :goto_4
    return v0

    .line 395
    :cond_11
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z

    .line 396
    .line 397
    .line 398
    move-result p1

    .line 399
    return p1
.end method
