.class public final Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u001a@\u0010\n\u001a\u00020\u0008*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006H\u0081@\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a,\u0010\r\u001a\u00020\u000c*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0083@\u00a2\u0006\u0004\u0008\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
        "handlerFactory",
        "",
        "linkParams",
        "productCode",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "",
        "onComplete",
        "channelLink",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "channelLinkInternal",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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
.field private static final TAG:Ljava/lang/String; = "ChannelLink"


# direct methods
.method public static final synthetic access$channelLinkInternal(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt;->channelLinkInternal(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final channelLink(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getScope$AMSUIKit_release()LNj/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLink$2;

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    move-object v4, p2

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLink$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1, p5}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 25
    .line 26
    if-ne p0, p1, :cond_0

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method

.method private static final channelLinkInternal(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v5, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;

    .line 22
    .line 23
    invoke-direct {v0, p4}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->label:I

    .line 32
    .line 33
    const/4 v8, 0x2

    .line 34
    const/4 v2, 0x1

    .line 35
    const/4 v9, 0x0

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    if-eq v1, v2, :cond_2

    .line 39
    .line 40
    if-ne v1, v8, :cond_1

    .line 41
    .line 42
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p0, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$3:Ljava/lang/Object;

    .line 56
    .line 57
    move-object p3, p0

    .line 58
    check-cast p3, Ljava/lang/String;

    .line 59
    .line 60
    iget-object p0, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$2:Ljava/lang/Object;

    .line 61
    .line 62
    move-object p2, p0

    .line 63
    check-cast p2, Ljava/lang/String;

    .line 64
    .line 65
    iget-object p0, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$1:Ljava/lang/Object;

    .line 66
    .line 67
    move-object p1, p0

    .line 68
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 69
    .line 70
    iget-object p0, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 73
    .line 74
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getBagService$AMSUIKit_release()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iput-object p0, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$0:Ljava/lang/Object;

    .line 86
    .line 87
    iput-object p1, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$1:Ljava/lang/Object;

    .line 88
    .line 89
    iput-object p2, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$2:Ljava/lang/Object;

    .line 90
    .line 91
    iput-object p3, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$3:Ljava/lang/Object;

    .line 92
    .line 93
    iput v2, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->label:I

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    const/4 v3, 0x0

    .line 97
    const/4 v4, 0x0

    .line 98
    const/4 v6, 0x7

    .line 99
    const/4 v7, 0x0

    .line 100
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p4

    .line 104
    if-ne p4, v0, :cond_4

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_4
    :goto_2
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 108
    .line 109
    invoke-interface {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p4

    .line 113
    check-cast p4, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 114
    .line 115
    sget-object v1, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;->Companion:Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options$Companion;

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    new-instance v2, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;

    .line 122
    .line 123
    invoke-direct {v2, v1, p4}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAccount$AMSUIKit_release()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 127
    .line 128
    .line 129
    move-result-object p4

    .line 130
    invoke-virtual {v2, p4}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;->setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->make()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {v2, p1}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;->setHandler(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, p3}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;->setProductCode(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, p2}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;->setLinkParams(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    sget-object p2, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;->INSTANCE:Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    iput-object v9, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$0:Ljava/lang/Object;

    .line 157
    .line 158
    iput-object v9, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$1:Ljava/lang/Object;

    .line 159
    .line 160
    iput-object v9, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$2:Ljava/lang/Object;

    .line 161
    .line 162
    iput-object v9, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->L$3:Ljava/lang/Object;

    .line 163
    .line 164
    iput v8, v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkKt$channelLinkInternal$1;->label:I

    .line 165
    .line 166
    invoke-virtual {p2, p0, p1, v5}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p4

    .line 170
    if-ne p4, v0, :cond_5

    .line 171
    .line 172
    :goto_3
    return-object v0

    .line 173
    :cond_5
    :goto_4
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 174
    .line 175
    instance-of p0, p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 176
    .line 177
    if-eqz p0, :cond_6

    .line 178
    .line 179
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 180
    .line 181
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    check-cast p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;

    .line 186
    .line 187
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 191
    .line 192
    return-object p0

    .line 193
    :cond_6
    instance-of p0, p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 194
    .line 195
    if-eqz p0, :cond_8

    .line 196
    .line 197
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 198
    .line 199
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/AMSException;->amsErrorCode:Lcom/apple/mediaservices/amskit/AMSErrorCode;

    .line 204
    .line 205
    sget-object p2, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->UserCancelled:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 206
    .line 207
    if-ne p1, p2, :cond_7

    .line 208
    .line 209
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 210
    .line 211
    return-object p0

    .line 212
    :cond_7
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 213
    .line 214
    sget-object p2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 215
    .line 216
    const-string p3, "ChannelLinkTask failed"

    .line 217
    .line 218
    invoke-direct {p1, p2, v9, p0, p3}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p1

    .line 222
    :cond_8
    new-instance p0, Lai/n;

    .line 223
    .line 224
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 225
    .line 226
    .line 227
    throw p0
.end method
