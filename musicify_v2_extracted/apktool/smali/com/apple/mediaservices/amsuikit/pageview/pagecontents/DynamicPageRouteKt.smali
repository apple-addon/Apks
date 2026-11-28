.class public final Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRouteKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u00a8\u0006\u0004"
    }
    d2 = {
        "dynamicPageRoute",
        "Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;",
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
.method public static final dynamicPageRoute(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;->isChannelLinkURL$AMSUIKit_release(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;->ChannelLink:Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt;->isMarketingItemURL(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;->MarketingItem:Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/SendSMSPageContentsKt;->isSendSMSURL(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;->SendSMS:Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    const/4 p0, 0x0

    .line 36
    return-object p0
.end method
