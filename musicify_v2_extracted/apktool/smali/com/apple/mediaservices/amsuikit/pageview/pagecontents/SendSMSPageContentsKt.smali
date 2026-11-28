.class public final Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/SendSMSPageContentsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u00a8\u0006\u0008"
    }
    d2 = {
        "handleSendSMSPage",
        "",
        "pageViewContents",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "url",
        "",
        "isSendSMSURL",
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
.method public static final handleSendSMSPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Ljava/lang/String;)V
    .locals 14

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
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "carrierId"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    const-string v2, "carrierName"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    const-string v3, "productCode"

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 40
    .line 41
    invoke-direct {p1, v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->updateDisplayPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    new-instance v3, Lcom/apple/mediaservices/amskit/AMSException;

    .line 49
    .line 50
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->channelLinkParamsMissing:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 51
    .line 52
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSException$Category;->ChannelLink:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 53
    .line 54
    const-string p0, "productCode is missing in url = "

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    const/16 v10, 0x38

    .line 61
    .line 62
    const/4 v11, 0x0

    .line 63
    const/4 v7, 0x0

    .line 64
    const/4 v8, 0x0

    .line 65
    const/4 v9, 0x0

    .line 66
    invoke-direct/range {v3 .. v11}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 67
    .line 68
    .line 69
    throw v3

    .line 70
    :cond_1
    new-instance v4, Lcom/apple/mediaservices/amskit/AMSException;

    .line 71
    .line 72
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->channelLinkParamsMissing:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 73
    .line 74
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSException$Category;->ChannelLink:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 75
    .line 76
    const-string p0, "carrierName is missing in url = "

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    const/16 v11, 0x38

    .line 83
    .line 84
    const/4 v12, 0x0

    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v9, 0x0

    .line 87
    const/4 v10, 0x0

    .line 88
    invoke-direct/range {v4 .. v12}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 89
    .line 90
    .line 91
    throw v4

    .line 92
    :cond_2
    new-instance v5, Lcom/apple/mediaservices/amskit/AMSException;

    .line 93
    .line 94
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->channelLinkParamsMissing:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 95
    .line 96
    sget-object v7, Lcom/apple/mediaservices/amskit/AMSException$Category;->ChannelLink:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 97
    .line 98
    const-string p0, "carrierId is missing in url = "

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    const/16 v12, 0x38

    .line 105
    .line 106
    const/4 v13, 0x0

    .line 107
    const/4 v9, 0x0

    .line 108
    const/4 v10, 0x0

    .line 109
    const/4 v11, 0x0

    .line 110
    invoke-direct/range {v5 .. v13}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 111
    .line 112
    .line 113
    throw v5
.end method

.method public static final isSendSMSURL(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const-string v1, "channel/send-sms"

    .line 18
    .line 19
    invoke-static {p0, v1, v0}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_0
    return v0
.end method
