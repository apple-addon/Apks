.class public final Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/ChannelLinkPageContentsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a \u0010\u0008\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u00a8\u0006\u000b"
    }
    d2 = {
        "handleChannelLinkStyle",
        "",
        "pageViewContents",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "style",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;",
        "pageViewContext",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "handleChannelLinkPage",
        "url",
        "",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/ChannelLinkPageContentsKt;->handleChannelLinkStyle$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final handleChannelLinkPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
    .locals 2

    .line 1
    const-string v0, "pageViewContents"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "url"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "pageViewContext"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;->parseChannelLinkParameters$AMSUIKit_release(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/ChannelLinkPageContentsKt;->handleChannelLinkStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    move-exception p1

    .line 32
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 33
    .line 34
    sget v0, Lcom/apple/applemediaservices/amsuikit/R$string;->subscription_not_found:I

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {p2, v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;-><init>(ILjava/lang/Throwable;Loi/a;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->updateDisplayPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static final handleChannelLinkStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
    .locals 8

    .line 1
    const-string v0, "pageViewContents"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "style"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "pageViewContext"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;->getChannelLinkParameters()Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->getProductCode()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lkotlin/Pair;

    .line 25
    .line 26
    const-string v2, "productCode"

    .line 27
    .line 28
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->getSubscriptionId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v2, Lkotlin/Pair;

    .line 36
    .line 37
    const-string v3, "subscriptionId"

    .line 38
    .line 39
    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    filled-new-array {v1, v2}, [Lkotlin/Pair;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->getToken()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->getToken()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v1, Lkotlin/Pair;

    .line 61
    .line 62
    const-string v3, "token"

    .line 63
    .line 64
    invoke-direct {v1, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->getPlacement()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->getServiceType()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->getUrl()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    new-instance v7, LR4/n;

    .line 83
    .line 84
    const/16 p1, 0xa

    .line 85
    .line 86
    invoke-direct {v7, p0, p1}, LR4/n;-><init>(Ljava/lang/Object;I)V

    .line 87
    .line 88
    .line 89
    const/4 v3, 0x0

    .line 90
    move-object v1, p2

    .line 91
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt;->handleMarketingItemPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method private static final handleChannelLinkStyle$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->updateDisplayPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method
