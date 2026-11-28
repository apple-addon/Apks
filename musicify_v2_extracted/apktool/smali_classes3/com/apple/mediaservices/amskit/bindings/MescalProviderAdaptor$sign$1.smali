.class final Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;->sign(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;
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
    c = "com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1"
    f = "MescalProviderImpl.kt"
    l = {
        0x54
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
.field final synthetic $bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

.field final synthetic $bundleInfoWrapper:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

.field final synthetic $data:Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;",
            "Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
            "Lcom/apple/mediaservices/amskit/bindings/IBag;",
            "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$bundleInfoWrapper:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$data:Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$task:Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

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
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$bundleInfoWrapper:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$data:Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$task:Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;Lkotlin/coroutines/Continuation;)V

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

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->label:I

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
    goto :goto_0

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$bundleInfoWrapper:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->toAndroidBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;->getProvider()Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$data:Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getData()[B

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    new-instance v4, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    .line 44
    .line 45
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 46
    .line 47
    invoke-direct {v4, v5}, Lcom/apple/mediaservices/amskit/bag/BagImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/IBag;)V

    .line 48
    .line 49
    .line 50
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->label:I

    .line 51
    .line 52
    invoke-interface {v1, v3, v4, p1, p0}, Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;->sign([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_2

    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_2
    :goto_0
    check-cast p1, [B

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 62
    .line 63
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 64
    .line 65
    .line 66
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedDataBuffer;

    .line 67
    .line 68
    invoke-direct {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedDataBuffer;-><init>(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;->$task:Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedDataBuffer;)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method
