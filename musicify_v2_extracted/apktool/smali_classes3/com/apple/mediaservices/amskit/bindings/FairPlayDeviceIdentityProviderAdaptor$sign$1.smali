.class final Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;->sign(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;B)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;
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
    c = "com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1"
    f = "FairPlayDeviceIdentityProviderImpl.kt"
    l = {
        0x58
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

.field final synthetic $type:B

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;


# direct methods
.method public constructor <init>(BLcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(B",
            "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
            "Lcom/apple/mediaservices/amskit/bindings/IBag;",
            "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;",
            "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-byte p1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$type:B

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$data:Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$bundleInfoWrapper:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$task:Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;

    .line 2
    .line 3
    iget-byte v1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$type:B

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$data:Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$bundleInfoWrapper:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$task:Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;-><init>(BLcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->label:I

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
    move-object v9, p0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->getEntries()Lhi/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-byte v1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$type:B

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_3

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    move-object v4, v3

    .line 47
    check-cast v4, Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 48
    .line 49
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->getValue$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    iget-byte v4, v4, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->value:B

    .line 54
    .line 55
    if-ne v4, v1, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    const/4 v3, 0x0

    .line 59
    :goto_0
    move-object v8, v3

    .line 60
    check-cast v8, Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 61
    .line 62
    if-eqz v8, :cond_5

    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;->getProvider()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$data:Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getData()[B

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    new-instance v6, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    .line 77
    .line 78
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$bag:Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 79
    .line 80
    invoke-direct {v6, p1}, Lcom/apple/mediaservices/amskit/bag/BagImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/IBag;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$bundleInfoWrapper:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->toAndroidBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->label:I

    .line 90
    .line 91
    move-object v9, p0

    .line 92
    invoke-interface/range {v4 .. v9}, Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;->sign([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v0, :cond_4

    .line 97
    .line 98
    return-object v0

    .line 99
    :cond_4
    :goto_1
    check-cast p1, [B

    .line 100
    .line 101
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 102
    .line 103
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 104
    .line 105
    .line 106
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedDataBuffer;

    .line 107
    .line 108
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedDataBuffer;-><init>(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V

    .line 109
    .line 110
    .line 111
    iget-object p0, v9, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$task:Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

    .line 112
    .line 113
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedDataBuffer;)V

    .line 114
    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :cond_5
    move-object v9, p0

    .line 120
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 121
    .line 122
    new-instance p1, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    const-string v0, "Unknown enum type for FPDIType "

    .line 125
    .line 126
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-byte v0, v9, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;->$type:B

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p0
.end method
