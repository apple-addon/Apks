.class public LP6/N0$b;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/N0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:LP6/N0;


# direct methods
.method public constructor <init>(LP6/N0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/N0$b;->a:LP6/N0;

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
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 14
    .line 15
    invoke-static {p1}, LP6/N0;->f(LP6/N0;)Z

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
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 23
    .line 24
    invoke-static {p1, v0}, LP6/N0;->g(LP6/N0;Z)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 29
    .line 30
    invoke-static {p1}, LP6/N0;->b(LP6/N0;)Landroid/widget/ProgressBar;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 v1, 0x4

    .line 35
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 39
    .line 40
    invoke-static {p1}, LP6/N0;->l(LP6/N0;)Landroid/webkit/WebView;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    const-string p1, "db-hwchkf62q1m6yso://1/connect?"

    .line 48
    .line 49
    invoke-virtual {p2, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 56
    .line 57
    const/16 v0, 0x1f

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p1, p2}, LP6/N0;->e(LP6/N0;Ljava/lang/String;)Landroid/os/Bundle;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 68
    .line 69
    invoke-static {p2}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    if-eqz p2, :cond_2

    .line 74
    .line 75
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 76
    .line 77
    invoke-static {p2}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-interface {p2, p1}, LP6/N0$a;->onComplete(Landroid/os/Bundle;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    const-string p1, "/login_success"

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_5

    .line 105
    .line 106
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 107
    .line 108
    invoke-static {p1, p2}, LP6/N0;->c(LP6/N0;Ljava/lang/String;)Landroid/os/Bundle;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 113
    .line 114
    invoke-static {p2}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    if-eqz p2, :cond_4

    .line 119
    .line 120
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 121
    .line 122
    invoke-static {p2}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-interface {p2, p1}, LP6/N0$a;->onComplete(Landroid/os/Bundle;)V

    .line 127
    .line 128
    .line 129
    :cond_4
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 130
    .line 131
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_6

    .line 136
    .line 137
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 138
    .line 139
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    const-string p1, "doAfterCouponRedeem"

    .line 144
    .line 145
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-eqz p1, :cond_6

    .line 150
    .line 151
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 152
    .line 153
    invoke-static {p1}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    if-eqz p1, :cond_6

    .line 158
    .line 159
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 160
    .line 161
    invoke-static {p1}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    new-instance p2, Landroid/os/Bundle;

    .line 166
    .line 167
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 168
    .line 169
    .line 170
    invoke-interface {p1, p2}, LP6/N0$a;->onComplete(Landroid/os/Bundle;)V

    .line 171
    .line 172
    .line 173
    :cond_6
    :goto_0
    return-void
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    const-string p3, "about:blank"

    .line 5
    .line 6
    invoke-virtual {p2, p3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result p3

    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const-string p3, "authorize?response_type=token"

    .line 14
    .line 15
    invoke-virtual {p2, p3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    const/4 v0, 0x0

    .line 20
    if-eqz p3, :cond_1

    .line 21
    .line 22
    iget-object p3, p0, LP6/N0$b;->a:LP6/N0;

    .line 23
    .line 24
    invoke-virtual {p3}, Landroid/app/Dialog;->isShowing()Z

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    if-eqz p3, :cond_1

    .line 29
    .line 30
    iget-object p3, p0, LP6/N0$b;->a:LP6/N0;

    .line 31
    .line 32
    invoke-static {p3}, LP6/N0;->b(LP6/N0;)Landroid/widget/ProgressBar;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object p3, p0, LP6/N0$b;->a:LP6/N0;

    .line 40
    .line 41
    invoke-static {p3}, LP6/N0;->h(LP6/N0;)Z

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    if-eqz p3, :cond_2

    .line 46
    .line 47
    const-string p3, "dropbox"

    .line 48
    .line 49
    invoke-virtual {p2, p3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    if-eqz p3, :cond_2

    .line 54
    .line 55
    const-string p3, "logout"

    .line 56
    .line 57
    invoke-virtual {p2, p3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-nez p2, :cond_2

    .line 62
    .line 63
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 64
    .line 65
    invoke-static {p2, v0}, LP6/N0;->i(LP6/N0;Z)Z

    .line 66
    .line 67
    .line 68
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 69
    .line 70
    new-instance p3, Ljava/util/Timer;

    .line 71
    .line 72
    invoke-direct {p3}, Ljava/util/Timer;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-static {p2, p3}, LP6/N0;->k(LP6/N0;Ljava/util/Timer;)Ljava/util/Timer;

    .line 76
    .line 77
    .line 78
    new-instance v1, LP6/N0$b$a;

    .line 79
    .line 80
    invoke-direct {v1, p0, p1}, LP6/N0$b$a;-><init>(LP6/N0$b;Landroid/webkit/WebView;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 84
    .line 85
    invoke-static {p1}, LP6/N0;->j(LP6/N0;)Ljava/util/Timer;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 90
    .line 91
    invoke-static {p1}, LP6/N0;->n(LP6/N0;)J

    .line 92
    .line 93
    .line 94
    move-result-wide v2

    .line 95
    const-wide/16 v4, 0x1

    .line 96
    .line 97
    invoke-virtual/range {v0 .. v5}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;JJ)V

    .line 98
    .line 99
    .line 100
    :cond_2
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
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 14
    .line 15
    invoke-static {p1}, LP6/N0;->f(LP6/N0;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-static {p1, p2}, LP6/N0;->g(LP6/N0;Z)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 29
    .line 30
    invoke-static {p1}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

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
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 45
    .line 46
    invoke-static {p1}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1, p3}, LP6/N0$a;->onException(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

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
    iget-object p3, p0, LP6/N0$b;->a:LP6/N0;

    .line 4
    .line 5
    invoke-static {p3}, LP6/N0;->m(LP6/N0;)Landroid/content/Context;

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
    iget-object v0, p0, LP6/N0$b;->a:LP6/N0;

    .line 24
    .line 25
    invoke-static {v0}, LP6/N0;->m(LP6/N0;)Landroid/content/Context;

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
    iget-object v0, p0, LP6/N0$b;->a:LP6/N0;

    .line 46
    .line 47
    invoke-static {v0}, LP6/N0;->m(LP6/N0;)Landroid/content/Context;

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
    new-instance v0, LP6/N0$b$b;

    .line 68
    .line 69
    invoke-direct {v0, p0, p2, p1}, LP6/N0$b$b;-><init>(LP6/N0$b;Landroid/webkit/SslErrorHandler;LP6/A;)V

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
    iget-object v0, p0, LP6/N0$b;->a:LP6/N0;

    .line 78
    .line 79
    invoke-static {v0}, LP6/N0;->m(LP6/N0;)Landroid/content/Context;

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
    new-instance v0, LP6/N0$b$c;

    .line 100
    .line 101
    invoke-direct {v0, p0, p2, p1}, LP6/N0$b$c;-><init>(LP6/N0$b;Landroid/webkit/SslErrorHandler;LP6/A;)V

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
    .locals 3

    .line 1
    const-string p1, "error"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x4

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const-string p1, "ssnerror"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    const-string p1, "login?error"

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 28
    .line 29
    invoke-static {p1}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    const-string p1, "="

    .line 36
    .line 37
    invoke-virtual {p2, p1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    array-length p2, p1

    .line 42
    if-le p2, v1, :cond_0

    .line 43
    .line 44
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 45
    .line 46
    invoke-static {p2}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    aget-object p1, p1, v1

    .line 51
    .line 52
    invoke-interface {p2, p1}, LP6/N0$a;->onException(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 56
    .line 57
    invoke-static {p1}, LP6/N0;->b(LP6/N0;)Landroid/widget/ProgressBar;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 62
    .line 63
    .line 64
    return v1

    .line 65
    :cond_1
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 66
    .line 67
    invoke-static {p1}, LP6/N0;->d(LP6/N0;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p2, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 78
    .line 79
    invoke-static {p1}, LP6/N0;->d(LP6/N0;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-virtual {p2, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {p1, p2}, LP6/N0;->e(LP6/N0;Ljava/lang/String;)Landroid/os/Bundle;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 96
    .line 97
    invoke-static {p2}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    if-eqz p2, :cond_2

    .line 102
    .line 103
    iget-object p2, p0, LP6/N0$b;->a:LP6/N0;

    .line 104
    .line 105
    invoke-static {p2}, LP6/N0;->a(LP6/N0;)LP6/N0$a;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-interface {p2, p1}, LP6/N0$a;->onComplete(Landroid/os/Bundle;)V

    .line 110
    .line 111
    .line 112
    :cond_2
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 113
    .line 114
    invoke-static {p1}, LP6/N0;->b(LP6/N0;)Landroid/widget/ProgressBar;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, LP6/N0$b;->a:LP6/N0;

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 124
    .line 125
    .line 126
    return v1

    .line 127
    :cond_3
    const/4 p1, 0x0

    .line 128
    return p1
.end method
