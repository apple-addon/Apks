.class final Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getMediaToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/String;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2"
    f = "AmsApiImpl.kt"
    l = {
        0xcf
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->label:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getBundleInfo$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getBagProfile()Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const/4 v1, 0x0

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;->name:Ljava/lang/String;

    .line 39
    .line 40
    move-object v4, p1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    move-object v4, v1

    .line 43
    :goto_0
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getBundleInfo$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getBagProfile()Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    iget-object v1, p1, Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;->version:Ljava/lang/String;

    .line 56
    .line 57
    :cond_3
    move-object v5, v1

    .line 58
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getMediaTokenProvider(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iput v2, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;->label:I

    .line 65
    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v8, 0x4

    .line 68
    const/4 v9, 0x0

    .line 69
    move-object v7, p0

    .line 70
    invoke-static/range {v3 .. v9}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;->load$default(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v0, :cond_4

    .line 75
    .line 76
    return-object v0

    .line 77
    :cond_4
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->getToken()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method
