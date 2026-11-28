.class public LP6/N0;
.super Landroid/app/Dialog;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/N0$a;,
        LP6/N0$b;
    }
.end annotation


# static fields
.field public static final l:Ljava/lang/String; = "LoginDialog"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/lang/String;

.field public c:Lorg/json/JSONObject;

.field public d:LP6/N0$a;

.field public e:Landroid/webkit/WebView;

.field public f:Landroid/widget/ProgressBar;

.field public g:Ljava/util/Timer;

.field public h:J

.field public i:Z

.field public j:Z

.field public k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LP6/N0$a;I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p4}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    const-wide/16 v0, 0x4e20

    .line 2
    iput-wide v0, p0, LP6/N0;->h:J

    const/4 p4, 0x0

    .line 3
    iput-boolean p4, p0, LP6/N0;->i:Z

    .line 4
    iput-boolean p4, p0, LP6/N0;->j:Z

    const/4 p4, 0x0

    .line 5
    iput-object p4, p0, LP6/N0;->k:Ljava/lang/String;

    .line 6
    iput-object p1, p0, LP6/N0;->a:Landroid/content/Context;

    .line 7
    iput-object p2, p0, LP6/N0;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, LP6/N0;->d:LP6/N0$a;

    .line 9
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/16 p2, 0x20

    invoke-virtual {p1, p2}, Landroid/view/Window;->setSoftInputMode(I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lorg/json/JSONObject;ILP6/N0$a;)V
    .locals 2

    .line 10
    invoke-direct {p0, p1, p3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    const-wide/16 v0, 0x4e20

    .line 11
    iput-wide v0, p0, LP6/N0;->h:J

    const/4 p3, 0x0

    .line 12
    iput-boolean p3, p0, LP6/N0;->i:Z

    .line 13
    iput-boolean p3, p0, LP6/N0;->j:Z

    const/4 p3, 0x0

    .line 14
    iput-object p3, p0, LP6/N0;->k:Ljava/lang/String;

    .line 15
    iput-object p1, p0, LP6/N0;->a:Landroid/content/Context;

    .line 16
    iput-object p2, p0, LP6/N0;->c:Lorg/json/JSONObject;

    .line 17
    iput-object p4, p0, LP6/N0;->d:LP6/N0$a;

    .line 18
    :try_start_0
    const-string p1, "url"

    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LP6/N0;->b:Ljava/lang/String;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 19
    iget-object p2, p0, LP6/N0;->d:LP6/N0$a;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-interface {p2, p3}, LP6/N0$a;->onException(Ljava/lang/String;)V

    .line 20
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/16 p2, 0x20

    invoke-virtual {p1, p2}, Landroid/view/Window;->setSoftInputMode(I)V

    return-void
.end method

.method public static synthetic a(LP6/N0;)LP6/N0$a;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/N0;->d:LP6/N0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LP6/N0;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/N0;->f:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(LP6/N0;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/N0;->p(Ljava/lang/String;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(LP6/N0;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/N0;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(LP6/N0;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/N0;->o(Ljava/lang/String;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(LP6/N0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP6/N0;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic g(LP6/N0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LP6/N0;->i:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic h(LP6/N0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP6/N0;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic i(LP6/N0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LP6/N0;->j:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic j(LP6/N0;)Ljava/util/Timer;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/N0;->g:Ljava/util/Timer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(LP6/N0;Ljava/util/Timer;)Ljava/util/Timer;
    .locals 0

    .line 1
    iput-object p1, p0, LP6/N0;->g:Ljava/util/Timer;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic l(LP6/N0;)Landroid/webkit/WebView;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m(LP6/N0;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/N0;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic n(LP6/N0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LP6/N0;->h:J

    .line 2
    .line 3
    return-wide v0
.end method


# virtual methods
.method public final o(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 7

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const-string v1, "&"

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    array-length v1, p1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-ge v3, v1, :cond_0

    .line 18
    .line 19
    aget-object v4, p1, v3

    .line 20
    .line 21
    const-string v5, "="

    .line 22
    .line 23
    invoke-virtual {v4, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    :try_start_0
    aget-object v5, v4, v2

    .line 28
    .line 29
    invoke-static {v5}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const/4 v6, 0x1

    .line 34
    aget-object v4, v4, v6

    .line 35
    .line 36
    invoke-static {v4}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v0, v5, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception v4

    .line 45
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-object v0
.end method

.method public onBackPressed()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, LP6/N0;->d:LP6/N0$a;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, LP6/N0$a;->onCancel()V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-super {p0}, Landroid/app/Dialog;->onBackPressed()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SetJavaScriptEnabled"
        }
    .end annotation

    .line 1
    const-string v0, "parm-sign"

    .line 2
    .line 3
    const-string v1, "Content-Type"

    .line 4
    .line 5
    const-string v2, "Authorization"

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {p0, p1}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isSonyTestMode()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    const-string v3, "https://auraudioservertest.hiby.com/?"

    .line 21
    .line 22
    iput-object v3, p0, LP6/N0;->k:Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string v3, "https://auraudioserver.auraudio.com/?"

    .line 26
    .line 27
    iput-object v3, p0, LP6/N0;->k:Ljava/lang/String;

    .line 28
    .line 29
    :goto_0
    const v3, 0x7f0d02f2

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v3}, Landroid/app/Dialog;->setContentView(I)V

    .line 33
    .line 34
    .line 35
    iput-boolean p1, p0, LP6/N0;->j:Z

    .line 36
    .line 37
    const v3, 0x7f0a0a0b

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Landroid/widget/ProgressBar;

    .line 45
    .line 46
    iput-object v3, p0, LP6/N0;->f:Landroid/widget/ProgressBar;

    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    iget-object v4, p0, LP6/N0;->f:Landroid/widget/ProgressBar;

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 55
    .line 56
    .line 57
    iget-object v3, p0, LP6/N0;->f:Landroid/widget/ProgressBar;

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    const v3, 0x7f0a0a0c

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    check-cast v3, Landroid/webkit/WebView;

    .line 71
    .line 72
    iput-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 73
    .line 74
    const/16 v5, 0x8

    .line 75
    .line 76
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 80
    .line 81
    invoke-virtual {v3, v4}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 82
    .line 83
    .line 84
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 85
    .line 86
    invoke-virtual {v3, v4}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 87
    .line 88
    .line 89
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 90
    .line 91
    new-instance v5, LP6/N0$b;

    .line 92
    .line 93
    invoke-direct {v5, p0}, LP6/N0$b;-><init>(LP6/N0;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v5}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 97
    .line 98
    .line 99
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 100
    .line 101
    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual {v3, p1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 106
    .line 107
    .line 108
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 109
    .line 110
    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v3, v4}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 115
    .line 116
    .line 117
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 118
    .line 119
    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v3, v4}, Landroid/webkit/WebSettings;->setSavePassword(Z)V

    .line 124
    .line 125
    .line 126
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 127
    .line 128
    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v3, p1}, Landroid/webkit/WebSettings;->setUseWideViewPort(Z)V

    .line 133
    .line 134
    .line 135
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 136
    .line 137
    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v3, p1}, Landroid/webkit/WebSettings;->setLoadWithOverviewMode(Z)V

    .line 142
    .line 143
    .line 144
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 145
    .line 146
    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    sget-object v4, Landroid/webkit/WebSettings$LayoutAlgorithm;->NARROW_COLUMNS:Landroid/webkit/WebSettings$LayoutAlgorithm;

    .line 151
    .line 152
    invoke-virtual {v3, v4}, Landroid/webkit/WebSettings;->setLayoutAlgorithm(Landroid/webkit/WebSettings$LayoutAlgorithm;)V

    .line 153
    .line 154
    .line 155
    iget-object v3, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 156
    .line 157
    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v3, p1}, Landroid/webkit/WebSettings;->setLoadsImagesAutomatically(Z)V

    .line 162
    .line 163
    .line 164
    iget-object v3, p0, LP6/N0;->b:Ljava/lang/String;

    .line 165
    .line 166
    const-string v4, "/membership/couponRedeem.html"

    .line 167
    .line 168
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-eqz v3, :cond_1

    .line 173
    .line 174
    :try_start_0
    new-instance v3, Ljava/util/HashMap;

    .line 175
    .line 176
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 177
    .line 178
    .line 179
    iget-object v4, p0, LP6/N0;->c:Lorg/json/JSONObject;

    .line 180
    .line 181
    invoke-virtual {v4, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    iget-object v5, p0, LP6/N0;->c:Lorg/json/JSONObject;

    .line 186
    .line 187
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    iget-object v6, p0, LP6/N0;->c:Lorg/json/JSONObject;

    .line 192
    .line 193
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-virtual {v3, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v3, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v3, v0, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    iget-object v0, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 207
    .line 208
    iget-object v1, p0, LP6/N0;->b:Ljava/lang/String;

    .line 209
    .line 210
    invoke-virtual {v0, v1, v3}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 211
    .line 212
    .line 213
    goto :goto_1

    .line 214
    :catch_0
    move-exception v0

    .line 215
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    iget-object v1, p0, LP6/N0;->d:LP6/N0$a;

    .line 219
    .line 220
    if-eqz v1, :cond_2

    .line 221
    .line 222
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-interface {v1, v0}, LP6/N0$a;->onException(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    goto :goto_1

    .line 230
    :cond_1
    iget-object v0, p0, LP6/N0;->e:Landroid/webkit/WebView;

    .line 231
    .line 232
    iget-object v1, p0, LP6/N0;->b:Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    :cond_2
    :goto_1
    invoke-virtual {p0, p1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 238
    .line 239
    .line 240
    return-void
.end method

.method public final p(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/net/URL;->getQuery()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, LP6/N0;->o(Ljava/lang/String;)Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0}, Ljava/net/URL;->getRef()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, LP6/N0;->o(Ljava/lang/String;)Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :catch_0
    new-instance p1, Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 29
    .line 30
    .line 31
    return-object p1
.end method
