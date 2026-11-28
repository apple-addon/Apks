.class final Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt;->handleMarketingItemPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;)V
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
    c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt$handleMarketingItemPage$2"
    f = "MarketingItemPageContents.kt"
    l = {
        0x86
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
.field final synthetic $context:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $offerHints:Ljava/lang/String;

.field final synthetic $onDisplayPage:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

.field final synthetic $placement:Ljava/lang/String;

.field final synthetic $serviceType:Ljava/lang/String;

.field final synthetic $url:Ljava/lang/String;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/lang/String;Ljava/lang/String;Loi/l;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$placement:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$serviceType:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$onDisplayPage:Loi/l;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$url:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$context:Ljava/util/List;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$offerHints:Ljava/lang/String;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic c(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->invokeSuspend$lambda$3(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$3(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-object v1, p6

    .line 7
    move-object p6, p0

    .line 8
    move-object p0, p1

    .line 9
    move-object p1, p2

    .line 10
    move-object p2, p3

    .line 11
    move-object p3, p4

    .line 12
    move-object p4, p5

    .line 13
    move-object p5, v1

    .line 14
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt;->handleMarketingItemPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$placement:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$serviceType:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$onDisplayPage:Loi/l;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$url:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$context:Ljava/util/List;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$offerHints:Ljava/lang/String;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/lang/String;Ljava/lang/String;Loi/l;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->label:I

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
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_3

    .line 14
    .line 15
    :catch_0
    move-exception v0

    .line 16
    move-object p1, v0

    .line 17
    goto/16 :goto_4

    .line 18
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :try_start_1
    sget-object p1, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->Companion:Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;

    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$placement:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$serviceType:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 43
    .line 44
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$context:Ljava/util/List;

    .line 45
    .line 46
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$offerHints:Ljava/lang/String;

    .line 47
    .line 48
    new-instance v7, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;

    .line 49
    .line 50
    invoke-direct {v7, v1, v3, p1}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const/4 p1, 0x0

    .line 65
    :goto_0
    invoke-virtual {v7, p1}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;->setAccountIdentity(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getBillingMode()Lcom/apple/mediaservices/amskit/BillingMode;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v3, "getPackageName(...)"

    .line 85
    .line 86
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-static {p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt;->externalStoreContext(Lcom/apple/mediaservices/amskit/BillingMode;Ljava/lang/String;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object p1
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_0

    .line 93
    if-nez v5, :cond_3

    .line 94
    .line 95
    if-eqz p1, :cond_a

    .line 96
    .line 97
    :cond_3
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 98
    .line 99
    if-nez v5, :cond_4

    .line 100
    .line 101
    move-object v5, v1

    .line 102
    :cond_4
    if-nez p1, :cond_5

    .line 103
    .line 104
    move-object p1, v1

    .line 105
    :cond_5
    :try_start_2
    check-cast p1, Ljava/lang/Iterable;

    .line 106
    .line 107
    new-instance v1, Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-eqz v3, :cond_9

    .line 121
    .line 122
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    move-object v8, v3

    .line 127
    check-cast v8, Lkotlin/Pair;

    .line 128
    .line 129
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    check-cast v8, Ljava/lang/String;

    .line 134
    .line 135
    move-object v9, v5

    .line 136
    check-cast v9, Ljava/lang/Iterable;

    .line 137
    .line 138
    instance-of v10, v9, Ljava/util/Collection;

    .line 139
    .line 140
    if-eqz v10, :cond_6

    .line 141
    .line 142
    move-object v10, v9

    .line 143
    check-cast v10, Ljava/util/Collection;

    .line 144
    .line 145
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 146
    .line 147
    .line 148
    move-result v10

    .line 149
    if-eqz v10, :cond_6

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_6
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    :cond_7
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    .line 158
    .line 159
    move-result v10

    .line 160
    if-eqz v10, :cond_8

    .line 161
    .line 162
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    check-cast v10, Lkotlin/Pair;

    .line 167
    .line 168
    invoke-virtual {v10}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v10

    .line 172
    invoke-static {v10, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v10

    .line 176
    if-eqz v10, :cond_7

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_8
    :goto_2
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_9
    check-cast v5, Ljava/lang/Iterable;

    .line 184
    .line 185
    invoke-static {v5, v1}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {v7, p1}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;->setContext(Ljava/util/List;)V

    .line 190
    .line 191
    .line 192
    :cond_a
    if-eqz v6, :cond_b

    .line 193
    .line 194
    invoke-virtual {v7, v6}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;->setOfferHints(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :cond_b
    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getPlatform()Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/Platform;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {v7, p1}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;->setPlatform(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    sget-object v1, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask;->INSTANCE:Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask;

    .line 213
    .line 214
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 215
    .line 216
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->label:I

    .line 221
    .line 222
    invoke-virtual {v1, v3, p1, p0}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    if-ne p1, v0, :cond_c

    .line 227
    .line 228
    return-object v0

    .line 229
    :cond_c
    :goto_3
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 230
    .line 231
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    check-cast p1, Lcom/apple/mediaservices/amskit/marketing/MarketingItem;

    .line 236
    .line 237
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$onDisplayPage:Loi/l;

    .line 238
    .line 239
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 240
    .line 241
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getPlatform()Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$url:Ljava/lang/String;

    .line 246
    .line 247
    invoke-static {p1, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt;->convertMarketingItemToDisplayPage(Lcom/apple/mediaservices/amskit/marketing/MarketingItem;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_0

    .line 252
    .line 253
    .line 254
    goto :goto_5

    .line 255
    :goto_4
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$onDisplayPage:Loi/l;

    .line 256
    .line 257
    new-instance v8, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 258
    .line 259
    sget v9, Lcom/apple/applemediaservices/amsuikit/R$string;->error_general_error:I

    .line 260
    .line 261
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$pageViewContext:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 262
    .line 263
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$context:Ljava/util/List;

    .line 264
    .line 265
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$offerHints:Ljava/lang/String;

    .line 266
    .line 267
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$placement:Ljava/lang/String;

    .line 268
    .line 269
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$serviceType:Ljava/lang/String;

    .line 270
    .line 271
    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/MarketingItemPageContentsKt$handleMarketingItemPage$2;->$url:Ljava/lang/String;

    .line 272
    .line 273
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/a;

    .line 274
    .line 275
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/a;-><init>(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    invoke-direct {v8, v9, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;-><init>(ILjava/lang/Throwable;Loi/a;)V

    .line 279
    .line 280
    .line 281
    invoke-interface {v1, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object p0
.end method
