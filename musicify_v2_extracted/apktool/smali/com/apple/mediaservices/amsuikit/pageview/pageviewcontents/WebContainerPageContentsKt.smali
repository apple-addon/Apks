.class public final Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00080\u00072\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000c"
    }
    d2 = {
        "TAG",
        "",
        "handleWebContainerPage",
        "",
        "displayPage",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "modal",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "url",
        "pageViewContext",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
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
.field private static final TAG:Ljava/lang/String; = "WebContainerPageContents"


# direct methods
.method public static final handleWebContainerPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "displayPage"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "modal"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "url"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "pageViewContext"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getScope()LNj/G;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object v1, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    move-object v5, p0

    .line 33
    move-object v6, p1

    .line 34
    move-object v4, p2

    .line 35
    move-object v3, p3

    .line 36
    invoke-direct/range {v2 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x2

    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-static {v0, v1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 42
    .line 43
    .line 44
    return-void
.end method
