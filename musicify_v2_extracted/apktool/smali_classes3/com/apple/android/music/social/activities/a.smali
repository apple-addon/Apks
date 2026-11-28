.class public final Lcom/apple/android/music/social/activities/a;
.super Landroid/webkit/WebViewClient;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/activities/SocialWebActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/activities/SocialWebActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/activities/a;->a:Lcom/apple/android/music/social/activities/SocialWebActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/net/Uri;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/social/activities/a;->a:Lcom/apple/android/music/social/activities/SocialWebActivity;

    .line 6
    .line 7
    iget-object v2, v1, Lcom/apple/android/music/social/activities/SocialWebActivity;->U0:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    sget v0, Lcom/apple/android/music/social/activities/SocialWebActivity;->X0:I

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    const-string v0, "error_code"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, v1, Lcom/apple/android/music/social/activities/SocialWebActivity;->V0:Ljava/lang/String;

    .line 33
    .line 34
    new-instance p1, LXa/c;

    .line 35
    .line 36
    invoke-direct {p1}, LXa/c;-><init>()V

    .line 37
    .line 38
    .line 39
    iget-object p1, v1, Lcom/apple/android/music/social/activities/SocialWebActivity;->V0:Ljava/lang/String;

    .line 40
    .line 41
    const-string v0, "url"

    .line 42
    .line 43
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Lkb/C;

    .line 47
    .line 48
    invoke-direct {v0, p1}, Lkb/C;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, LMh/a;

    .line 52
    .line 53
    invoke-direct {p1, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 54
    .line 55
    .line 56
    new-instance v0, Lcom/apple/android/music/social/activities/a$a;

    .line 57
    .line 58
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/activities/a$a;-><init>(Lcom/apple/android/music/social/activities/a;)V

    .line 59
    .line 60
    .line 61
    new-instance p0, LI/W;

    .line 62
    .line 63
    const/4 v2, 0x5

    .line 64
    invoke-direct {p0, v2}, LI/W;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {p1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1, v0, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    iget-object p1, v1, Lcom/apple/android/music/common/activity/BaseActivity;->G0:LAh/a;

    .line 80
    .line 81
    invoke-virtual {p1, p0}, LAh/a;->c(LAh/b;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    const/4 v2, 0x0

    .line 90
    invoke-virtual {p0, v2}, Landroid/webkit/CookieManager;->removeAllCookies(Landroid/webkit/ValueCallback;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 97
    .line 98
    .line 99
    :goto_0
    const/4 p0, 0x1

    .line 100
    return p0

    .line 101
    :cond_1
    const/4 p0, 0x0

    .line 102
    return p0
.end method

.method public final onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V

    .line 2
    .line 3
    .line 4
    sget p1, Lcom/apple/android/music/social/activities/SocialWebActivity;->X0:I

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/social/activities/a;->a:Lcom/apple/android/music/social/activities/SocialWebActivity;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->R0(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 1

    .line 1
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/activities/a;->a(Landroid/net/Uri;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x1

    return p0
.end method

.method public final shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 1

    .line 3
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/activities/a;->a(Landroid/net/Uri;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x1

    return p0
.end method
