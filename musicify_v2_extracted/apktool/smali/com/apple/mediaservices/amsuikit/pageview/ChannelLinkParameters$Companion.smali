.class public final Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\u0008\u0008J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\u0008\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;",
        "",
        "<init>",
        "()V",
        "isChannelLinkURL",
        "",
        "url",
        "",
        "isChannelLinkURL$AMSUIKit_release",
        "parseChannelLinkParameters",
        "Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;",
        "parseChannelLinkParameters$AMSUIKit_release",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final isChannelLinkURL$AMSUIKit_release(Ljava/lang/String;)Z
    .locals 3

    .line 1
    const-string p0, "url"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LGj/q;->IGNORE_CASE:LGj/q;

    .line 7
    .line 8
    const-string v0, "option"

    .line 9
    .line 10
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LGj/q;->a()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    and-int/lit8 v1, v0, 0x2

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    or-int/lit8 v0, v0, 0x40

    .line 22
    .line 23
    :cond_0
    const-string v1, ".*one.apple.com.*/carrier?"

    .line 24
    .line 25
    invoke-static {v1, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "compile(...)"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, LGj/q;->a()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    and-int/lit8 v2, p0, 0x2

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    or-int/lit8 p0, p0, 0x40

    .line 43
    .line 44
    :cond_1
    const-string v2, ".*(?:(apps|fitness|tv|music).apple|(link|connect).icloud).com/\\w+/(carrier|subscription/link)"

    .line 45
    .line 46
    invoke-static {v2, p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_2

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    const/4 p0, 0x0

    .line 75
    return p0

    .line 76
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 77
    return p0
.end method

.method public final parseChannelLinkParameters$AMSUIKit_release(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;
    .locals 8

    .line 1
    const-string p0, "url"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "a"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const-string v0, "id"

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    move-object v5, v0

    .line 25
    if-eqz v5, :cond_3

    .line 26
    .line 27
    const-string v0, "p"

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    const-string v0, "product"

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_1
    move-object v3, v0

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;->fromUrl(Landroid/net/Uri;)Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->getPlacement()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->getServiceType()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    const-string v0, "token"

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    move-object v7, p1

    .line 67
    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_2
    move-object v7, p1

    .line 72
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ProductCodeMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 73
    .line 74
    const-string p0, "Product code not found in url = "

    .line 75
    .line 76
    invoke-virtual {p0, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 81
    .line 82
    const-string v3, ""

    .line 83
    .line 84
    const/4 v4, 0x0

    .line 85
    const/4 v5, 0x0

    .line 86
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 87
    .line 88
    .line 89
    throw v0

    .line 90
    :cond_3
    move-object v7, p1

    .line 91
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkParamsMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 92
    .line 93
    const-string p0, "Subscription identifier not found in url = "

    .line 94
    .line 95
    invoke-virtual {p0, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 100
    .line 101
    const-string v4, ""

    .line 102
    .line 103
    const/4 v5, 0x0

    .line 104
    const/4 v6, 0x0

    .line 105
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 106
    .line 107
    .line 108
    throw v1
.end method
