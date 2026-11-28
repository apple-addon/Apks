.class public final Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a4\u0010\t\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0081@\u00a2\u0006\u0004\u0008\t\u0010\n\"\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;",
        "controller",
        "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;",
        "webHandler",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "",
        "onClose",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;",
        "wrapInAdaptorViewController",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "TAG",
        "Ljava/lang/String;",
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


# static fields
.field private static final TAG:Ljava/lang/String; = "WebContainerToAMSModalAdaptor"


# direct methods
.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt;->wrapInAdaptorViewController$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final wrapInAdaptorViewController(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;",
            "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;

    .line 39
    .line 40
    iget-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;

    .line 43
    .line 44
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance p3, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;

    .line 60
    .line 61
    new-instance v2, Lcom/apple/android/music/data/emoji/db/dao/b;

    .line 62
    .line 63
    const/4 v4, 0x1

    .line 64
    invoke-direct {v2, p1, v4, p2}, Lcom/apple/android/music/data/emoji/db/dao/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p3, v2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;-><init>(Loi/l;)V

    .line 68
    .line 69
    .line 70
    new-instance p1, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;

    .line 71
    .line 72
    invoke-direct {p1, p0, p3}, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amskit/webcontainers/IView;)V

    .line 73
    .line 74
    .line 75
    iput-object p3, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->L$0:Ljava/lang/Object;

    .line 76
    .line 77
    iput-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->L$1:Ljava/lang/Object;

    .line 78
    .line 79
    iput v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1;->label:I

    .line 80
    .line 81
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/AdaptorViewController;->present(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-ne p0, v1, :cond_3

    .line 86
    .line 87
    return-object v1

    .line 88
    :cond_3
    move-object p0, p1

    .line 89
    move-object p1, p3

    .line 90
    :goto_1
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;

    .line 91
    .line 92
    invoke-direct {p2, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;-><init>(Ljava/lang/Object;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V

    .line 93
    .line 94
    .line 95
    return-object p2
.end method

.method private static final wrapInAdaptorViewController$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;->getResult()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;

    .line 14
    .line 15
    invoke-direct {p2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/Expected;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method
