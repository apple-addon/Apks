.class public final Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;)V",
        "fairPlayDeviceIdentityProviderImpl",
        "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;",
        "getFairPlayDeviceIdentityProviderImpl",
        "()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;",
        "sign",
        "",
        "data",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "fairPlayDeviceIdentityType",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;",
        "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 10
    .line 11
    return-void
.end method

.method private final getFairPlayDeviceIdentityProviderImpl()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
    .locals 9

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->getFairPlayDeviceIdentityProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 11
    .line 12
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->notSupported:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 13
    .line 14
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 15
    .line 16
    const/16 v7, 0x38

    .line 17
    .line 18
    const/4 v8, 0x0

    .line 19
    const-string v3, "FPDI not implemented"

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method


# virtual methods
.method public sign([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;",
            "Lkotlin/coroutines/Continuation<",
            "-[B>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p5, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;-><init>(Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Ljava/lang/AutoCloseable;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p5, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 58
    .line 59
    invoke-direct {p5, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 60
    .line 61
    .line 62
    :try_start_1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;->getFairPlayDeviceIdentityProviderImpl()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    const-string p1, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"

    .line 67
    .line 68
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    .line 78
    .line 79
    invoke-virtual {p2, p3}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->getValue$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    iget-byte p3, p3, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->value:B

    .line 88
    .line 89
    invoke-virtual {p0, p5, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;->sign(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;B)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p5, v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->L$0:Ljava/lang/Object;

    .line 94
    .line 95
    iput v3, v0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->label:I

    .line 96
    .line 97
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 101
    if-ne p0, v1, :cond_3

    .line 102
    .line 103
    return-object v1

    .line 104
    :cond_3
    move-object v4, p5

    .line 105
    move-object p5, p0

    .line 106
    move-object p0, v4

    .line 107
    :goto_1
    :try_start_2
    check-cast p5, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 108
    .line 109
    invoke-interface {p5}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 114
    .line 115
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->getData()[B

    .line 116
    .line 117
    .line 118
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 119
    const/4 p2, 0x0

    .line 120
    invoke-static {p0, p2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 121
    .line 122
    .line 123
    return-object p1

    .line 124
    :catchall_1
    move-exception p1

    .line 125
    move-object p0, p5

    .line 126
    :goto_2
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 127
    :catchall_2
    move-exception p2

    .line 128
    invoke-static {p0, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    throw p2
.end method
