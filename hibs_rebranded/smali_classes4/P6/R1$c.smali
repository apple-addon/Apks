.class public LP6/R1$c;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/R1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:LP6/R1;


# direct methods
.method public constructor <init>(LP6/R1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/R1$c;->a:LP6/R1;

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
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const-string p1, "about:blank"

    .line 5
    .line 6
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 14
    .line 15
    invoke-static {p1}, LP6/R1;->c(LP6/R1;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v0, 0x0

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 23
    .line 24
    invoke-static {p1, v0}, LP6/R1;->d(LP6/R1;Z)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    const-string p1, "https://offer.stage.tidal.com/"

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const p2, 0x7f1306d1

    .line 43
    .line 44
    .line 45
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 59
    .line 60
    .line 61
    :cond_2
    return-void

    .line 62
    :cond_3
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 63
    .line 64
    invoke-static {p1}, LP6/R1;->e(LP6/R1;)Landroid/widget/ProgressBar;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const/4 p2, 0x4

    .line 69
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 73
    .line 74
    invoke-static {p1}, LP6/R1;->a(LP6/R1;)Landroid/webkit/WebView;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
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
    const-string p1, "about:blank"

    .line 5
    .line 6
    invoke-virtual {p4, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 14
    .line 15
    invoke-static {p1}, LP6/R1;->c(LP6/R1;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-static {p1, p2}, LP6/R1;->d(LP6/R1;Z)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 29
    .line 30
    invoke-static {p1}, LP6/R1;->b(LP6/R1;)LP6/R1$b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 45
    .line 46
    invoke-static {p1}, LP6/R1;->b(LP6/R1;)LP6/R1$b;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1, p3}, LP6/R1$b;->onException(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
    .locals 2

    .line 1
    new-instance p1, LP6/A;

    .line 2
    .line 3
    iget-object p3, p0, LP6/R1$c;->a:LP6/R1;

    .line 4
    .line 5
    invoke-static {p3}, LP6/R1;->f(LP6/R1;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    const v0, 0x7f140154

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x60

    .line 13
    .line 14
    invoke-direct {p1, p3, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 15
    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-virtual {p1, p3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 19
    .line 20
    .line 21
    iget-object p3, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    iget-object v0, p0, LP6/R1$c;->a:LP6/R1;

    .line 24
    .line 25
    invoke-static {v0}, LP6/R1;->f(LP6/R1;)Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f130490

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object p3, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 44
    .line 45
    iget-object v0, p0, LP6/R1$c;->a:LP6/R1;

    .line 46
    .line 47
    invoke-static {v0}, LP6/R1;->f(LP6/R1;)Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const v1, 0x7f13025e

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    iget-object p3, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 66
    .line 67
    new-instance v0, LP6/R1$c$a;

    .line 68
    .line 69
    invoke-direct {v0, p0, p2, p1}, LP6/R1$c$a;-><init>(LP6/R1$c;Landroid/webkit/SslErrorHandler;LP6/A;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object p3, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 76
    .line 77
    iget-object v0, p0, LP6/R1$c;->a:LP6/R1;

    .line 78
    .line 79
    invoke-static {v0}, LP6/R1;->f(LP6/R1;)Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const v1, 0x7f1300ec

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    iget-object p3, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 98
    .line 99
    new-instance v0, LP6/R1$c$b;

    .line 100
    .line 101
    invoke-direct {v0, p0, p2, p1}, LP6/R1$c$b;-><init>(LP6/R1$c;Landroid/webkit/SslErrorHandler;LP6/A;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, LP6/A;->show()V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 0

    .line 1
    const-string p1, "device/link"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LP6/R1$c;->a:LP6/R1;

    .line 10
    .line 11
    invoke-static {p1}, LP6/R1;->b(LP6/R1;)LP6/R1$b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, LP6/R1$b;->onComplete()V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method
