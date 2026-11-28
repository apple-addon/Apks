.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0010B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010\u000f\u001a\u00020\u000b\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;",
        "",
        "<init>",
        "()V",
        "fromStyle",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;",
        "style",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;",
        "pageViewContext",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
        "pageViewContents",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "modal",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "loading",
        "FromStyleResult",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;)",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;"
        }
    .end annotation

    .line 1
    const-string p0, "style"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "pageViewContext"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "pageViewContents"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "modal"

    .line 17
    .line 18
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of p0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;

    .line 26
    .line 27
    invoke-static {p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt;->handleURLPageStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    instance-of p0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;

    .line 32
    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;

    .line 36
    .line 37
    invoke-static {p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageContentsKt;->handleDynamicPageStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    instance-of p0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;

    .line 46
    .line 47
    invoke-static {p3, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/ChannelLinkPageContentsKt;->handleChannelLinkStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    instance-of p0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;

    .line 52
    .line 53
    if-eqz p0, :cond_3

    .line 54
    .line 55
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;

    .line 56
    .line 57
    invoke-static {p3, p4, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt;->handleBagURLPageStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    instance-of p0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;

    .line 62
    .line 63
    if-eqz p0, :cond_4

    .line 64
    .line 65
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;

    .line 66
    .line 67
    invoke-static {p3, p4, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt;->handleIdMSBagURLPageStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Contents;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Contents;

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_4
    instance-of p0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;

    .line 74
    .line 75
    if-eqz p0, :cond_5

    .line 76
    .line 77
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;

    .line 78
    .line 79
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;->getDialogRequest()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V

    .line 86
    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_5
    new-instance p0, Lai/n;

    .line 90
    .line 91
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 92
    .line 93
    .line 94
    throw p0
.end method

.method public final loading()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
