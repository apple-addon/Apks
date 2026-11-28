.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V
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
    c = "com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt$VerifyView$2$1$2"
    f = "VerifySMSView.kt"
    l = {
        0x4d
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
.field final synthetic $handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

.field final synthetic $onClose:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field final synthetic $verificationCode:Ljava/lang/String;

.field final synthetic $verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verificationCode:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$onClose:Loi/a;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verificationCode:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$onClose:Loi/a;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_4

    .line 16
    :catch_0
    move-exception p1

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :try_start_1
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verificationCode:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 34
    .line 35
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 36
    .line 37
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->label:I

    .line 38
    .line 39
    invoke-static {p1, v1, v3, v4, p0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;->verifySMS(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$onClose:Loi/a;

    .line 47
    .line 48
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;
    :try_end_1
    .catch Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->isContinueLoading()Lz0/t0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    :goto_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_3

    .line 63
    :goto_2
    :try_start_2
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getError()Lz0/t0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->isContinueLoading()Lz0/t0;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    goto :goto_1

    .line 79
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    :goto_4
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->isContinueLoading()Lz0/t0;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method
