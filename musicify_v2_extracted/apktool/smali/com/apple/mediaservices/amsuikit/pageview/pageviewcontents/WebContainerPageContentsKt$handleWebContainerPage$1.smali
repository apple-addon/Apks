.class final Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt;->handleWebContainerPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V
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
    c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1"
    f = "WebContainerPageContents.kt"
    l = {
        0x34,
        0x3e,
        0x3f,
        0x5e,
        0x64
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
.field final synthetic $displayPage:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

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

.field final synthetic $pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

.field final synthetic $url:Ljava/lang/String;

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$url:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$displayPage:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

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

.method public static synthetic c(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->invokeSuspend$lambda$1(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$1(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$url:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$displayPage:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    const-string v7, "Error: url is not supported "

    .line 4
    .line 5
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    iget v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->label:I

    .line 8
    .line 9
    const/4 v9, 0x0

    .line 10
    const/4 v10, 0x5

    .line 11
    const/4 v11, 0x4

    .line 12
    const/4 v12, 0x3

    .line 13
    const/4 v1, 0x2

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v0, :cond_6

    .line 16
    .line 17
    if-eq v0, v2, :cond_5

    .line 18
    .line 19
    if-eq v0, v1, :cond_4

    .line 20
    .line 21
    if-eq v0, v12, :cond_2

    .line 22
    .line 23
    if-eq v0, v11, :cond_1

    .line 24
    .line 25
    if-ne v0, v10, :cond_0

    .line 26
    .line 27
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$0:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;

    .line 30
    .line 31
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    move-object v1, v0

    .line 35
    move-object/from16 v0, p1

    .line 36
    .line 37
    goto/16 :goto_6

    .line 38
    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto/16 :goto_7

    .line 41
    .line 42
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v0

    .line 50
    :cond_1
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$0:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;

    .line 53
    .line 54
    :try_start_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    .line 57
    move-object/from16 v1, p1

    .line 58
    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_2
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$1:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 64
    .line 65
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 68
    .line 69
    :try_start_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    .line 71
    .line 72
    move-object/from16 v2, p1

    .line 73
    .line 74
    :cond_3
    move-object/from16 v17, v0

    .line 75
    .line 76
    move-object/from16 v20, v1

    .line 77
    .line 78
    goto/16 :goto_3

    .line 79
    .line 80
    :cond_4
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 83
    .line 84
    :try_start_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    move-object v1, v0

    .line 88
    move-object/from16 v0, p1

    .line 89
    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 93
    .line 94
    .line 95
    move-object/from16 v0, p1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_6
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :try_start_4
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-nez v0, :cond_8

    .line 108
    .line 109
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;

    .line 110
    .line 111
    iget-object v3, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 112
    .line 113
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-direct {v0, v3}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 118
    .line 119
    .line 120
    iget-object v3, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 121
    .line 122
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-interface {v3}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getAccountClientIdentifier()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    const-string v5, "getAccountClientIdentifier(...)"

    .line 135
    .line 136
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iput v2, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->label:I

    .line 140
    .line 141
    invoke-virtual {v0, v3, v4}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getLocalMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-ne v0, v8, :cond_7

    .line 146
    .line 147
    goto/16 :goto_5

    .line 148
    .line 149
    :cond_7
    :goto_0
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 150
    .line 151
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 156
    .line 157
    if-eqz v0, :cond_9

    .line 158
    .line 159
    :cond_8
    move-object v13, v0

    .line 160
    goto :goto_1

    .line 161
    :cond_9
    new-instance v13, Lcom/apple/mediaservices/amskit/AMSException;

    .line 162
    .line 163
    sget-object v14, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->accountMissing:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 164
    .line 165
    sget-object v15, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 166
    .line 167
    const-string v16, "getLocalMediaAccount returned null"

    .line 168
    .line 169
    const/16 v18, 0x0

    .line 170
    .line 171
    const/16 v19, 0x0

    .line 172
    .line 173
    const/16 v20, 0x38

    .line 174
    .line 175
    const/16 v21, 0x0

    .line 176
    .line 177
    const/16 v17, 0x0

    .line 178
    .line 179
    invoke-direct/range {v13 .. v21}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 180
    .line 181
    .line 182
    throw v13

    .line 183
    :goto_1
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 184
    .line 185
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iput-object v13, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$0:Ljava/lang/Object;

    .line 190
    .line 191
    iput v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->label:I

    .line 192
    .line 193
    const/4 v5, 0x7

    .line 194
    const/4 v6, 0x0

    .line 195
    const/4 v1, 0x0

    .line 196
    const/4 v2, 0x0

    .line 197
    const/4 v3, 0x0

    .line 198
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    if-ne v0, v8, :cond_a

    .line 203
    .line 204
    goto/16 :goto_5

    .line 205
    .line 206
    :cond_a
    move-object v1, v13

    .line 207
    :goto_2
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 208
    .line 209
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 214
    .line 215
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/PageView;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageView;

    .line 216
    .line 217
    iget-object v3, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$url:Ljava/lang/String;

    .line 218
    .line 219
    iput-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$0:Ljava/lang/Object;

    .line 220
    .line 221
    iput-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$1:Ljava/lang/Object;

    .line 222
    .line 223
    iput v12, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->label:I

    .line 224
    .line 225
    invoke-virtual {v2, v3, v0, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageView;->isSupportedURL(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/Bag;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    if-ne v2, v8, :cond_3

    .line 230
    .line 231
    goto/16 :goto_5

    .line 232
    .line 233
    :goto_3
    check-cast v2, Ljava/lang/Boolean;

    .line 234
    .line 235
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$url:Ljava/lang/String;

    .line 240
    .line 241
    if-eqz v0, :cond_f

    .line 242
    .line 243
    new-instance v24, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;

    .line 244
    .line 245
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 246
    .line 247
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getContext()Landroid/content/Context;

    .line 248
    .line 249
    .line 250
    move-result-object v13

    .line 251
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 252
    .line 253
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getScope()LNj/G;

    .line 254
    .line 255
    .line 256
    move-result-object v14

    .line 257
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 258
    .line 259
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getTintColorHint()LQj/j0;

    .line 260
    .line 261
    .line 262
    move-result-object v15

    .line 263
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 264
    .line 265
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getActivityContextHint()LQj/j0;

    .line 266
    .line 267
    .line 268
    move-result-object v16

    .line 269
    move-object/from16 v12, v24

    .line 270
    .line 271
    invoke-direct/range {v12 .. v17}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;-><init>(Landroid/content/Context;LNj/G;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;)V

    .line 272
    .line 273
    .line 274
    move-object/from16 v24, v12

    .line 275
    .line 276
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;

    .line 277
    .line 278
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 279
    .line 280
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getWebContainerOptions()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    iget-object v2, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 285
    .line 286
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->makeWebContainerPageContentsHandlerFactory()Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;)V

    .line 291
    .line 292
    .line 293
    new-instance v18, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;

    .line 294
    .line 295
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 296
    .line 297
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 298
    .line 299
    .line 300
    move-result-object v19

    .line 301
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 302
    .line 303
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 304
    .line 305
    .line 306
    move-result-object v21

    .line 307
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 308
    .line 309
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 310
    .line 311
    .line 312
    move-result-object v22

    .line 313
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 314
    .line 315
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getScope()LNj/G;

    .line 316
    .line 317
    .line 318
    move-result-object v25

    .line 319
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 320
    .line 321
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getContext()Landroid/content/Context;

    .line 322
    .line 323
    .line 324
    move-result-object v26

    .line 325
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 326
    .line 327
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getActivityContextHint()LQj/j0;

    .line 328
    .line 329
    .line 330
    move-result-object v27

    .line 331
    move-object/from16 v23, v0

    .line 332
    .line 333
    invoke-direct/range {v18 .. v27}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;LNj/G;Landroid/content/Context;LQj/j0;)V

    .line 334
    .line 335
    .line 336
    move-object/from16 v0, v18

    .line 337
    .line 338
    move-object/from16 v1, v23

    .line 339
    .line 340
    iget-object v2, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 341
    .line 342
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/b;

    .line 343
    .line 344
    invoke-direct {v3, v2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/b;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V

    .line 345
    .line 346
    .line 347
    iput-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$0:Ljava/lang/Object;

    .line 348
    .line 349
    iput-object v9, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$1:Ljava/lang/Object;

    .line 350
    .line 351
    iput v11, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->label:I

    .line 352
    .line 353
    invoke-static {v0, v1, v3, v4}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt;->wrapInAdaptorViewController(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    if-ne v1, v8, :cond_b

    .line 358
    .line 359
    goto :goto_5

    .line 360
    :cond_b
    :goto_4
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;

    .line 361
    .line 362
    new-instance v2, Ljava/net/URL;

    .line 363
    .line 364
    iget-object v3, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$url:Ljava/lang/String;

    .line 365
    .line 366
    invoke-direct {v2, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    iget-object v3, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 370
    .line 371
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getWebContainerOptions()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;->getPageData()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    iput-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->L$0:Ljava/lang/Object;

    .line 380
    .line 381
    iput v10, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->label:I

    .line 382
    .line 383
    invoke-virtual {v0, v2, v3, v4}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;->loadURL(Ljava/net/URL;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    if-ne v0, v8, :cond_c

    .line 388
    .line 389
    :goto_5
    return-object v8

    .line 390
    :cond_c
    :goto_6
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 391
    .line 392
    instance-of v2, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 393
    .line 394
    if-nez v2, :cond_e

    .line 395
    .line 396
    instance-of v0, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 397
    .line 398
    if-eqz v0, :cond_d

    .line 399
    .line 400
    iget-object v0, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$displayPage:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 401
    .line 402
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->updateDisplayPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 403
    .line 404
    .line 405
    goto :goto_8

    .line 406
    :cond_d
    new-instance v0, Lai/n;

    .line 407
    .line 408
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 409
    .line 410
    .line 411
    throw v0

    .line 412
    :cond_e
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 413
    .line 414
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    throw v0

    .line 419
    :cond_f
    new-instance v0, Ljava/lang/StringBuilder;

    .line 420
    .line 421
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 432
    .line 433
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 441
    :goto_7
    iget-object v1, v4, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerPageContentsKt$handleWebContainerPage$1;->$displayPage:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 442
    .line 443
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 444
    .line 445
    sget v3, Lcom/apple/applemediaservices/amsuikit/R$string;->error_general_error:I

    .line 446
    .line 447
    invoke-direct {v2, v3, v0, v9}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;-><init>(ILjava/lang/Throwable;Loi/a;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->updateDisplayPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V

    .line 451
    .line 452
    .line 453
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 454
    .line 455
    return-object v0
.end method
