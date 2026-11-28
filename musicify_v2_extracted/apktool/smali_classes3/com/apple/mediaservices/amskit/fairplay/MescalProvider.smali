.class public final Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;",
        "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;)V",
        "mescalProviderImpl",
        "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;",
        "getMescalProviderImpl",
        "()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;",
        "sign",
        "",
        "data",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "reason",
        "Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;",
        "(Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;)V
    .locals 1

    .line 1
    const-string v0, "amsKit"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 10
    .line 11
    return-void
.end method

.method private final getMescalProviderImpl()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->getMescalProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "<get-mescalProvider>(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public sign(Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-[B>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;

    iget v1, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;

    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;-><init>(Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p4, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;->result:Ljava/lang/Object;

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v2, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;->getMescalProviderImpl()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    move-result-object p4

    .line 4
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;->getValue$AMSKit_fullRelease()B

    move-result p1

    const-string v2, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"

    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    move-result-object p2

    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v2, p3}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p3

    invoke-virtual {p4, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;->sign(ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;

    move-result-object p1

    .line 5
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;->getMescalProviderImpl()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    move-result-object p0

    iput v3, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$3;->label:I

    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_3

    return-object v1

    .line 6
    :cond_3
    :goto_1
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 7
    invoke-interface {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->getData()[B

    move-result-object p0

    return-object p0
.end method

.method public sign([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-[B>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;

    iget v1, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;

    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;-><init>(Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p4, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;->result:Ljava/lang/Object;

    .line 9
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 10
    iget v2, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;->L$0:Ljava/lang/Object;

    check-cast p0, Ljava/lang/AutoCloseable;

    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 11
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 12
    new-instance p4, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    invoke-direct {p4, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 13
    :try_start_1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;->getMescalProviderImpl()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    move-result-object p1

    .line 14
    const-string v2, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"

    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    move-result-object p2

    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v2, p3}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p3

    invoke-virtual {p1, p4, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;->sign(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;

    move-result-object p1

    .line 15
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;->getMescalProviderImpl()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    move-result-object p0

    iput-object p4, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/apple/mediaservices/amskit/fairplay/MescalProvider$sign$1;->label:I

    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v4, p4

    move-object p4, p0

    move-object p0, v4

    .line 16
    :goto_1
    :try_start_2
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 17
    invoke-interface {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 18
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->getData()[B

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 p2, 0x0

    invoke-static {p0, p2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    return-object p1

    :goto_2
    move-object p4, p0

    goto :goto_3

    :catchall_1
    move-exception p0

    move-object p1, p0

    :goto_3
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception p0

    invoke-static {p4, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p0
.end method
