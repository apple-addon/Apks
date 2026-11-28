.class public Lcom/alipay/sdk/m/x/e$d;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/alipay/sdk/m/x/e;->setWebClientProxy(Lcom/alipay/sdk/m/x/e$g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/alipay/sdk/m/x/e;


# direct methods
.method public constructor <init>(Lcom/alipay/sdk/m/x/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/alipay/sdk/m/x/e;->p(Lcom/alipay/sdk/m/x/e;)Lcom/alipay/sdk/m/x/e$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 8
    .line 9
    invoke-interface {v0, v1, p2}, Lcom/alipay/sdk/m/x/e$g;->a(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 2
    .line 3
    invoke-static {p3}, Lcom/alipay/sdk/m/x/e;->p(Lcom/alipay/sdk/m/x/e;)Lcom/alipay/sdk/m/x/e$g;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    iget-object v0, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 8
    .line 9
    invoke-interface {p3, v0, p2}, Lcom/alipay/sdk/m/x/e$g;->c(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    if-nez p3, :cond_0

    .line 14
    .line 15
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/alipay/sdk/m/x/e;->p(Lcom/alipay/sdk/m/x/e;)Lcom/alipay/sdk/m/x/e$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 8
    .line 9
    invoke-interface {v0, v1, p2, p3, p4}, Lcom/alipay/sdk/m/x/e$g;->e(Lcom/alipay/sdk/m/x/e;ILjava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/alipay/sdk/m/x/e;->p(Lcom/alipay/sdk/m/x/e;)Lcom/alipay/sdk/m/x/e$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 8
    .line 9
    invoke-interface {v0, v1, p2, p3}, Lcom/alipay/sdk/m/x/e$g;->i(Lcom/alipay/sdk/m/x/e;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/alipay/sdk/m/x/e;->p(Lcom/alipay/sdk/m/x/e;)Lcom/alipay/sdk/m/x/e$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/alipay/sdk/m/x/e$d;->a:Lcom/alipay/sdk/m/x/e;

    .line 8
    .line 9
    invoke-interface {v0, v1, p2}, Lcom/alipay/sdk/m/x/e$g;->b(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    const/4 p1, 0x1

    .line 21
    return p1
.end method
