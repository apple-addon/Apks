.class public Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b;
    }
.end annotation


# static fields
.field public static final i:Ljava/lang/String; = "SonyVipRedeemActivity"

.field public static j:Ljava/util/Timer; = null

.field public static final k:Ljava/lang/String; = "couponRedeemSuc"

.field public static final l:Ljava/lang/String; = "membership/couponRedeem/v1"


# instance fields
.field public a:Landroid/webkit/WebView;

.field public b:Landroid/widget/ProgressBar;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initData()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "url"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->c:Ljava/lang/String;

    .line 16
    .line 17
    const-string v1, "name"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->d:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->c:Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, "http"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v1, "http://"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->c:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->c:Ljava/lang/String;

    .line 55
    .line 56
    :cond_0
    return-void
.end method

.method private initUI()V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SetJavaScriptEnabled"
        }
    .end annotation

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, LB4/c4;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LB4/c4;-><init>(Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a094a

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->h:Landroid/widget/TextView;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->d:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->h:Landroid/widget/TextView;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->d:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    const v0, 0x7f0a0a0b

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/widget/ProgressBar;

    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->b:Landroid/widget/ProgressBar;

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->b:Landroid/widget/ProgressBar;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->b:Landroid/widget/ProgressBar;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    const v0, 0x7f0a0a0c

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/webkit/WebView;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 80
    .line 81
    const/16 v2, 0x8

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 97
    .line 98
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b;

    .line 99
    .line 100
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 107
    .line 108
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const/4 v2, 0x1

    .line 113
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 117
    .line 118
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 126
    .line 127
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setSavePassword(Z)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 135
    .line 136
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setUseWideViewPort(Z)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 144
    .line 145
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setLoadWithOverviewMode(Z)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 153
    .line 154
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setLoadsImagesAutomatically(Z)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 162
    .line 163
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->c:Ljava/lang/String;

    .line 164
    .line 165
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->e:Ljava/util/HashMap;

    .line 166
    .line 167
    invoke-virtual {v0, v1, v3}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V

    .line 168
    .line 169
    .line 170
    const v0, 0x7f0a03e9

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Landroid/widget/ImageButton;

    .line 178
    .line 179
    invoke-virtual {v0, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 180
    .line 181
    .line 182
    const v1, 0x7f1300fa

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 190
    .line 191
    .line 192
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$a;

    .line 193
    .line 194
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 198
    .line 199
    .line 200
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->b:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;)Landroid/webkit/WebView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d02c5

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->initData()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->initUI()V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a01ec

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;->a:Landroid/webkit/WebView;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
