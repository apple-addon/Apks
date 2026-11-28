.class final Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt;->handleIdMSBagURLPageStyle(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1"
    f = "URLPageContents.kt"
    l = {
        0x4d,
        0x52
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $pageViewContents:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

.field final synthetic $pageViewState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

.field final synthetic $style:Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$pageViewState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$style:Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$pageViewContents:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$pageViewState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$style:Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$pageViewContents:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_3

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :try_start_2
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$pageViewState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->label:I

    .line 41
    .line 42
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->getStaticBag(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 50
    .line 51
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;

    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$style:Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;->getKey()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;->getURL(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Ljava/net/URL;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/net/URL;->toExternalForm()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$pageViewContents:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 78
    .line 79
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 80
    .line 81
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$pageViewState:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 85
    .line 86
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->label:I

    .line 87
    .line 88
    invoke-static {v1, v3, p1, v4, p0}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt;->access$handleURLPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 92
    if-ne p0, v0, :cond_4

    .line 93
    .line 94
    :goto_1
    return-object v0

    .line 95
    :goto_2
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/URLPageContentsKt$handleIdMSBagURLPageStyle$1;->$pageViewContents:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 98
    .line 99
    sget v1, Lcom/apple/applemediaservices/amsuikit/R$string;->error_general_error:I

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    invoke-direct {v0, v1, p1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;-><init>(ILjava/lang/Throwable;Loi/a;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->updateDisplayPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0
.end method
