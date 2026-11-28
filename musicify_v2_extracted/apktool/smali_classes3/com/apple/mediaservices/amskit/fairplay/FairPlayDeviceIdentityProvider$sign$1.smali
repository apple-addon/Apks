.class final Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;->sign([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider"
    f = "FairPlayDeviceIdentityProvider.kt"
    l = {
        0x41
    }
    m = "sign"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->this$0:Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->label:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider$sign$1;->this$0:Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;->sign([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
