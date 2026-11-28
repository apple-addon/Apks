.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V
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
    c = "com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt$SendSMSView$2$1$2"
    f = "SendSMSView.kt"
    l = {
        0x47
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

.field final synthetic $onContinue:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $phoneNumber:Ljava/lang/String;

.field final synthetic $sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$phoneNumber:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$onContinue:Loi/l;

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$phoneNumber:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$onContinue:Loi/l;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->label:I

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
    move-object v10, p0

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    move-object p1, v0

    .line 17
    move-object v10, p0

    .line 18
    goto/16 :goto_6

    .line 19
    .line 20
    :catch_0
    move-exception v0

    .line 21
    move-object p1, v0

    .line 22
    move-object v10, p0

    .line 23
    goto :goto_4

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->isLoading()Lz0/t0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-interface {p1, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :try_start_1
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 47
    .line 48
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$phoneNumber:Ljava/lang/String;

    .line 49
    .line 50
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->getProductCode()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->getCarrier()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->getCarrierName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 69
    .line 70
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->label:I
    :try_end_1
    .catch Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 71
    .line 72
    const/4 v9, 0x0

    .line 73
    const/16 v11, 0x20

    .line 74
    .line 75
    const/4 v12, 0x0

    .line 76
    move-object v10, p0

    .line 77
    :try_start_2
    invoke-static/range {v3 .. v12}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;->sendSMS$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-ne p1, v0, :cond_2

    .line 82
    .line 83
    return-object v0

    .line 84
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 85
    .line 86
    iget-object p0, v10, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$onContinue:Loi/l;

    .line 87
    .line 88
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 89
    .line 90
    .line 91
    iget-object p0, v10, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->isLoading()Lz0/t0;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    :goto_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto :goto_5

    .line 103
    :catchall_1
    move-exception v0

    .line 104
    :goto_2
    move-object p1, v0

    .line 105
    goto :goto_6

    .line 106
    :catch_1
    move-exception v0

    .line 107
    :goto_3
    move-object p1, v0

    .line 108
    goto :goto_4

    .line 109
    :catchall_2
    move-exception v0

    .line 110
    move-object v10, p0

    .line 111
    goto :goto_2

    .line 112
    :catch_2
    move-exception v0

    .line 113
    move-object v10, p0

    .line 114
    goto :goto_3

    .line 115
    :goto_4
    :try_start_3
    iget-object p0, v10, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->getError()Lz0/t0;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 122
    .line 123
    .line 124
    iget-object p0, v10, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->isLoading()Lz0/t0;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    goto :goto_1

    .line 131
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0

    .line 134
    :goto_6
    iget-object p0, v10, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;->$sendSMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->isLoading()Lz0/t0;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 141
    .line 142
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    throw p1
.end method
