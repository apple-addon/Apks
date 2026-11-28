.class public final Lru/rustore/sdk/pay/internal/nk$b;
.super Landroid/webkit/WebViewClient;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/nk;->a(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/webkit/WebView;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/nk;


# direct methods
.method public constructor <init>(Landroid/webkit/WebView;Lru/rustore/sdk/pay/internal/nk;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/nk$b;->a:Landroid/webkit/WebView;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/nk$b;->b:Lru/rustore/sdk/pay/internal/nk;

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
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$b;->b:Lru/rustore/sdk/pay/internal/nk;

    .line 5
    .line 6
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nk;->c:Landroid/webkit/WebView;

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
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$b;->b:Lru/rustore/sdk/pay/internal/nk;

    .line 17
    .line 18
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nk;->d:Landroid/view/View;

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
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$b;->a:Landroid/webkit/WebView;

    .line 5
    .line 6
    const-string p2, "javascript: window.parent.addEventListener(\'message\',function(e){Android.postMessage(e.data)});"

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$b;->b:Lru/rustore/sdk/pay/internal/nk;

    .line 12
    .line 13
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nk;->d:Landroid/view/View;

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
    .locals 12

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$b;->b:Lru/rustore/sdk/pay/internal/nk;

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
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$b;->b:Lru/rustore/sdk/pay/internal/nk;

    .line 38
    .line 39
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nk;->a:Lkotlin/Lazy;

    .line 40
    .line 41
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lru/rustore/sdk/pay/internal/pk;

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
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    const-string p3, "errorMessage"

    .line 91
    .line 92
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/pk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 96
    .line 97
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->L3:Lkotlin/Lazy;

    .line 98
    .line 99
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Lru/rustore/sdk/pay/internal/lm;

    .line 104
    .line 105
    new-instance v0, Lru/rustore/sdk/pay/internal/jm;

    .line 106
    .line 107
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/lm;->a:Lru/rustore/sdk/pay/internal/es;

    .line 108
    .line 109
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/lm;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 110
    .line 111
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/lm;->c:Lru/rustore/sdk/pay/internal/n;

    .line 112
    .line 113
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/lm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 114
    .line 115
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/lm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 116
    .line 117
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/lm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 118
    .line 119
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/lm;->g:Lru/rustore/sdk/pay/internal/om;

    .line 120
    .line 121
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/lm;->h:Lru/rustore/sdk/pay/internal/mm;

    .line 122
    .line 123
    iget-object v9, p1, Lru/rustore/sdk/pay/internal/lm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 124
    .line 125
    iget-object v10, p1, Lru/rustore/sdk/pay/internal/lm;->j:Lru/rustore/sdk/pay/internal/cd;

    .line 126
    .line 127
    iget-object v11, p1, Lru/rustore/sdk/pay/internal/lm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 128
    .line 129
    invoke-direct/range {v0 .. v11}, Lru/rustore/sdk/pay/internal/jm;-><init>(Lru/rustore/sdk/pay/internal/es;Lru/rustore/sdk/pay/internal/b7;Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/h7;Lru/rustore/sdk/pay/internal/u7;Lru/rustore/sdk/pay/internal/n7;Lru/rustore/sdk/pay/internal/om;Lru/rustore/sdk/pay/internal/mm;Lru/rustore/sdk/pay/internal/km;Lru/rustore/sdk/pay/internal/cd;Lru/rustore/sdk/pay/internal/r9;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, p2}, Lru/rustore/sdk/pay/internal/jm;->a(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_2
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 137
    .line 138
    const-string p2, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 139
    .line 140
    const/4 p3, 0x2

    .line 141
    invoke-direct {p1, p2, v1, p3, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 142
    .line 143
    .line 144
    throw p1

    .line 145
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
    .locals 14

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-interface/range {p2 .. p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/nk$b;->b:Lru/rustore/sdk/pay/internal/nk;

    .line 12
    .line 13
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/nk;->a:Lkotlin/Lazy;

    .line 14
    .line 15
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lru/rustore/sdk/pay/internal/pk;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/pk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 29
    .line 30
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->L3:Lkotlin/Lazy;

    .line 31
    .line 32
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lru/rustore/sdk/pay/internal/lm;

    .line 37
    .line 38
    new-instance v2, Lru/rustore/sdk/pay/internal/jm;

    .line 39
    .line 40
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/lm;->a:Lru/rustore/sdk/pay/internal/es;

    .line 41
    .line 42
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/lm;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 43
    .line 44
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/lm;->c:Lru/rustore/sdk/pay/internal/n;

    .line 45
    .line 46
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/lm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 47
    .line 48
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/lm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 49
    .line 50
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/lm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 51
    .line 52
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/lm;->g:Lru/rustore/sdk/pay/internal/om;

    .line 53
    .line 54
    iget-object v10, v1, Lru/rustore/sdk/pay/internal/lm;->h:Lru/rustore/sdk/pay/internal/mm;

    .line 55
    .line 56
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/lm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 57
    .line 58
    iget-object v12, v1, Lru/rustore/sdk/pay/internal/lm;->j:Lru/rustore/sdk/pay/internal/cd;

    .line 59
    .line 60
    iget-object v13, v1, Lru/rustore/sdk/pay/internal/lm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 61
    .line 62
    invoke-direct/range {v2 .. v13}, Lru/rustore/sdk/pay/internal/jm;-><init>(Lru/rustore/sdk/pay/internal/es;Lru/rustore/sdk/pay/internal/b7;Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/h7;Lru/rustore/sdk/pay/internal/u7;Lru/rustore/sdk/pay/internal/n7;Lru/rustore/sdk/pay/internal/om;Lru/rustore/sdk/pay/internal/mm;Lru/rustore/sdk/pay/internal/km;Lru/rustore/sdk/pay/internal/cd;Lru/rustore/sdk/pay/internal/r9;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v0}, Lru/rustore/sdk/pay/internal/jm;->b(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-super/range {p0 .. p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    return p1

    .line 73
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    const-string v0, "Required value was null."

    .line 76
    .line 77
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p1
.end method
