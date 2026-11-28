.class public Lcom/apple/android/music/social/activities/SocialWebActivity;
.super Lcom/apple/android/music/common/activity/BaseActivity;
.source "MusicApp"


# static fields
.field public static final synthetic X0:I


# instance fields
.field public S0:Landroid/webkit/WebView;

.field public T0:Ljava/lang/String;

.field public U0:Ljava/lang/String;

.field public V0:Ljava/lang/String;

.field public W0:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f15001b

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lk/d;->setTheme(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const v0, 0x7f150012

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lk/d;->setTheme(I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    const p1, 0x7f0d004b

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lk/d;->setContentView(I)V

    .line 27
    .line 28
    .line 29
    const p1, 0x7f0a085b

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroid/webkit/WebView;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/apple/android/music/social/activities/SocialWebActivity;->S0:Landroid/webkit/WebView;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    const-string v0, "url"

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/apple/android/music/social/activities/SocialWebActivity;->T0:Ljava/lang/String;

    .line 57
    .line 58
    const-string v0, "intent_key_social_redirect_url"

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/apple/android/music/social/activities/SocialWebActivity;->U0:Ljava/lang/String;

    .line 65
    .line 66
    const-string v0, "intent_key_social_network"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lcom/apple/android/music/social/activities/SocialWebActivity;->W0:Ljava/lang/String;

    .line 73
    .line 74
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/social/activities/SocialWebActivity;->S0:Landroid/webkit/WebView;

    .line 75
    .line 76
    new-instance v0, Lcom/apple/android/music/social/activities/a;

    .line 77
    .line 78
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/activities/a;-><init>(Lcom/apple/android/music/social/activities/SocialWebActivity;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const/4 v0, 0x0

    .line 89
    invoke-virtual {p1, v0}, Landroid/webkit/CookieManager;->removeAllCookies(Landroid/webkit/ValueCallback;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, Lcom/apple/android/music/social/activities/SocialWebActivity;->S0:Landroid/webkit/WebView;

    .line 93
    .line 94
    iget-object p0, p0, Lcom/apple/android/music/social/activities/SocialWebActivity;->T0:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {p1, p0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final y0()Landroid/view/View;
    .locals 1

    .line 1
    const v0, 0x7f0a02a9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method
