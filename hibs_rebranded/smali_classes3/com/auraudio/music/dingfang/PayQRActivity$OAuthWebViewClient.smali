.class Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/PayQRActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OAuthWebViewClient"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/PayQRActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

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
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$200(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/app/ProgressDialog;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$200(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/app/ProgressDialog;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->initQueryButton()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$200(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/app/ProgressDialog;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$200(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/app/ProgressDialog;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$300(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/webkit/WebView;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$300(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/webkit/WebView;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/16 p2, 0x8

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$400(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/widget/RelativeLayout;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$400(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/widget/RelativeLayout;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const/4 p2, 0x0

    .line 62
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_2
    return-void
.end method

.method public onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
    .locals 2

    .line 1
    new-instance p1, LP6/A;

    .line 2
    .line 3
    iget-object p3, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 4
    .line 5
    const v0, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v1, 0x60

    .line 9
    .line 10
    invoke-direct {p1, p3, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 p3, 0x0

    .line 14
    invoke-virtual {p1, p3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object p3, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const v1, 0x7f130490

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    iget-object p3, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f13025e

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    iget-object p3, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 54
    .line 55
    new-instance v0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient$1;

    .line 56
    .line 57
    invoke-direct {v0, p0, p2, p1}, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient$1;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;Landroid/webkit/SslErrorHandler;LP6/A;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    iget-object p3, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const v1, 0x7f1300ec

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    iget-object p3, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 82
    .line 83
    new-instance v0, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient$2;

    .line 84
    .line 85
    invoke-direct {v0, p0, p2, p1}, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient$2;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;Landroid/webkit/SslErrorHandler;LP6/A;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, LP6/A;->show()V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
