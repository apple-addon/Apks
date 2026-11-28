.class public final Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageContentsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageContentsKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a \u0010\u0008\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u00a8\u0006\u000b"
    }
    d2 = {
        "handleDynamicPageStyle",
        "",
        "style",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;",
        "pageViewContents",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "pageViewContext",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "handleDynamicPage",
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
.method public static final handleDynamicPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
    .locals 9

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
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRouteKt;->dynamicPageRoute(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, -0x1

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    move v0, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageContentsKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    aget v0, v2, v0

    .line 32
    .line 33
    :goto_0
    if-eq v0, v1, :cond_4

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    if-eq v0, v1, :cond_3

    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    if-eq v0, v1, :cond_2

    .line 40
    .line 41
    const/4 p2, 0x3

    .line 42
    if-ne v0, p2, :cond_1

    .line 43
    .line 44
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/SendSMSPageContentsKt;->handleSendSMSPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    new-instance p0, Lai/n;

    .line 49
    .line 50
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt;->handleMarketingItemPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/ChannelLinkPageContentsKt;->handleChannelLinkPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_4
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 63
    .line 64
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->notSupported:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 65
    .line 66
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 67
    .line 68
    const-string p0, "Dynamic page doesn\'t support url = "

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    const/16 v7, 0x38

    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    const/4 v4, 0x0

    .line 78
    const/4 v5, 0x0

    .line 79
    const/4 v6, 0x0

    .line 80
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 81
    .line 82
    .line 83
    throw v0
.end method

.method public static final handleDynamicPageStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
    .locals 1

    .line 1
    const-string v0, "style"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pageViewContents"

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;->getGotoString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p1, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageContentsKt;->handleDynamicPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
