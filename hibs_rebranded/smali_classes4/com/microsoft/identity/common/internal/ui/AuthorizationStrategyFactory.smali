.class public Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<GenericAuthorizationStrategy:",
        "Lcom/microsoft/identity/common/internal/providers/oauth2/AuthorizationStrategy;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AuthorizationStrategyFactory"

.field private static sInstance:Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;
    .locals 1

    .line 1
    sget-object v0, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->sInstance:Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->sInstance:Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->sInstance:Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;

    .line 13
    .line 14
    return-object v0
.end method

.method private validAuthorizationAgent(Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;Landroid/content/Context;)Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;
    .locals 1

    .line 1
    sget-object v0, Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;->WEBVIEW:Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    invoke-static {p2}, Lcom/microsoft/identity/common/internal/ui/browser/BrowserSelector;->getAllBrowsers(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    sget-object p1, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    const-string p2, "Unable to use browser to do the authorization because No available browser installed on the device. Use embedded webView instead."

    .line 18
    .line 19
    invoke-static {p1, p2}, Lcom/microsoft/identity/common/internal/logging/Logger;->verbose(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    return-object p1
.end method


# virtual methods
.method public getAuthorizationStrategy(Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;)Lcom/microsoft/identity/common/internal/providers/oauth2/AuthorizationStrategy;
    .locals 6
    .param p1    # Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;",
            ")TGenericAuthorizationStrategy;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/CommandParameters;->getAndroidApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getAuthorizationAgent()Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v1, v0}, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->validAuthorizationAgent(Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;Landroid/content/Context;)Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, p1, Lcom/microsoft/identity/common/internal/commands/parameters/BrokerInteractiveTokenCommandParameters;

    .line 14
    .line 15
    sget-object v3, Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;->WEBVIEW:Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;

    .line 16
    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    sget-object v1, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->TAG:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "Use webView for authorization."

    .line 22
    .line 23
    invoke-static {v1, v2}, Lcom/microsoft/identity/common/internal/logging/Logger;->info(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lcom/microsoft/identity/common/internal/ui/webview/EmbeddedWebViewAuthorizationStrategy;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getActivity()Landroid/app/Activity;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getFragment()Landroidx/fragment/app/Fragment;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v1, v0, v2, p1}, Lcom/microsoft/identity/common/internal/ui/webview/EmbeddedWebViewAuthorizationStrategy;-><init>(Landroid/content/Context;Landroid/app/Activity;Landroidx/fragment/app/Fragment;)V

    .line 37
    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_0
    sget-object v3, Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;->DEFAULT:Lcom/microsoft/identity/common/internal/ui/AuthorizationAgent;

    .line 41
    .line 42
    const-string v4, "Use browser for authorization."

    .line 43
    .line 44
    if-ne v1, v3, :cond_2

    .line 45
    .line 46
    :try_start_0
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getBrowserSafeList()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v0, v1}, Lcom/microsoft/identity/common/internal/ui/browser/BrowserSelector;->select(Landroid/content/Context;Ljava/util/List;)Lcom/microsoft/identity/common/internal/ui/browser/Browser;
    :try_end_0
    .catch Lcom/microsoft/identity/common/exception/ClientException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception v1

    .line 55
    sget-object v3, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->TAG:Ljava/lang/String;

    .line 56
    .line 57
    const-string v5, "No supported browser available found. Fallback to the webView authorization agent."

    .line 58
    .line 59
    invoke-static {v3, v5}, Lcom/microsoft/identity/common/internal/logging/Logger;->info(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/microsoft/identity/common/exception/BaseException;->getErrorCode()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const-string v3, "No available browser installed on the device."

    .line 67
    .line 68
    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_1

    .line 73
    .line 74
    new-instance v1, Lcom/microsoft/identity/common/internal/ui/webview/EmbeddedWebViewAuthorizationStrategy;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getActivity()Landroid/app/Activity;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getFragment()Landroidx/fragment/app/Fragment;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-direct {v1, v0, v2, p1}, Lcom/microsoft/identity/common/internal/ui/webview/EmbeddedWebViewAuthorizationStrategy;-><init>(Landroid/content/Context;Landroid/app/Activity;Landroidx/fragment/app/Fragment;)V

    .line 85
    .line 86
    .line 87
    return-object v1

    .line 88
    :cond_1
    :goto_0
    sget-object v1, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->TAG:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v1, v4}, Lcom/microsoft/identity/common/internal/logging/Logger;->info(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v1, Lcom/microsoft/identity/common/internal/ui/browser/BrowserAuthorizationStrategy;

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getActivity()Landroid/app/Activity;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getFragment()Landroidx/fragment/app/Fragment;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-direct {v1, v0, v3, v4, v2}, Lcom/microsoft/identity/common/internal/ui/browser/BrowserAuthorizationStrategy;-><init>(Landroid/content/Context;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getBrowserSafeList()Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {v1, p1}, Lcom/microsoft/identity/common/internal/ui/browser/BrowserAuthorizationStrategy;->setBrowserSafeList(Ljava/util/List;)V

    .line 111
    .line 112
    .line 113
    return-object v1

    .line 114
    :cond_2
    sget-object v1, Lcom/microsoft/identity/common/internal/ui/AuthorizationStrategyFactory;->TAG:Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {v1, v4}, Lcom/microsoft/identity/common/internal/logging/Logger;->info(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    new-instance v1, Lcom/microsoft/identity/common/internal/ui/browser/BrowserAuthorizationStrategy;

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getActivity()Landroid/app/Activity;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getFragment()Landroidx/fragment/app/Fragment;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-direct {v1, v0, v3, v4, v2}, Lcom/microsoft/identity/common/internal/ui/browser/BrowserAuthorizationStrategy;-><init>(Landroid/content/Context;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Z)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/commands/parameters/InteractiveTokenCommandParameters;->getBrowserSafeList()Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {v1, p1}, Lcom/microsoft/identity/common/internal/ui/browser/BrowserAuthorizationStrategy;->setBrowserSafeList(Ljava/util/List;)V

    .line 137
    .line 138
    .line 139
    return-object v1
.end method
