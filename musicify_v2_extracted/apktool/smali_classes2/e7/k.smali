.class public final Le7/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;


# instance fields
.field public final a:Lcom/apple/android/music/foothill/impl/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/foothill/impl/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le7/k;->a:Lcom/apple/android/music/foothill/impl/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispose-VKZWuLQ(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final eraseProvisioning-VKZWuLQ(J)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Le7/k;->a:Lcom/apple/android/music/foothill/impl/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/foothill/impl/a;->c(J)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 7
    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public final finishProvisioning-E0BElUM(J[B[B)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[B[B)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p1, "ptm"

    .line 2
    .line 3
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "tk"

    .line 7
    .line 8
    invoke-static {p4, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Le7/k;->a:Lcom/apple/android/music/foothill/impl/a;

    .line 12
    .line 13
    invoke-virtual {p0, p3, p4}, Lcom/apple/android/music/foothill/impl/a;->b([B[B)V

    .line 14
    .line 15
    .line 16
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 17
    .line 18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public final request-VKZWuLQ(J)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Le7/k;->a:Lcom/apple/android/music/foothill/impl/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/foothill/impl/a;->a(J)LS8/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 8
    .line 9
    new-instance p2, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;

    .line 10
    .line 11
    iget-object v0, p0, LS8/a;->a:[B

    .line 12
    .line 13
    iget-object p0, p0, LS8/a;->b:[B

    .line 14
    .line 15
    invoke-direct {p2, v0, p0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;-><init>([B[B)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public final startProvisioning-4PLdz1A(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[B)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "spim"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Le7/k;->a:Lcom/apple/android/music/foothill/impl/a;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/foothill/impl/a;->e(J[B)[B

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 13
    .line 14
    new-instance p2, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;

    .line 15
    .line 16
    const/4 p3, 0x0

    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    invoke-direct {p2, v0, v1, p0, p3}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;-><init>(J[BLkotlin/jvm/internal/g;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;-><init>(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public final synchronize-4PLdz1A(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[B)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "sim"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v5, Lorg/bytedeco/javacpp/BytePointer;

    .line 7
    .line 8
    invoke-direct {v5}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v6, Lorg/bytedeco/javacpp/IntPointer;

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    filled-new-array {p0}, [I

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {v6, v0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 19
    .line 20
    .line 21
    new-instance v7, Lorg/bytedeco/javacpp/BytePointer;

    .line 22
    .line 23
    invoke-direct {v7}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v8, Lorg/bytedeco/javacpp/IntPointer;

    .line 27
    .line 28
    filled-new-array {p0}, [I

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-direct {v8, p0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 33
    .line 34
    .line 35
    sget-object v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 36
    .line 37
    array-length v4, p3

    .line 38
    move-wide v1, p1

    .line 39
    move-object v3, p3

    .line 40
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADISynchronize(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    invoke-static {p0}, LH1/a;->n(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v6}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    int-to-long p0, p0

    .line 52
    invoke-static {v5, p0, p1}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {v8}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    int-to-long p1, p1

    .line 61
    invoke-static {v7, p1, p2}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {v0, v5}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIStorageDispose(Lorg/bytedeco/javacpp/BytePointer;)I

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v7}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIStorageDispose(Lorg/bytedeco/javacpp/BytePointer;)I

    .line 69
    .line 70
    .line 71
    new-instance p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 72
    .line 73
    new-instance p3, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;

    .line 74
    .line 75
    invoke-direct {p3, p0, p1}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;-><init>([B[B)V

    .line 76
    .line 77
    .line 78
    invoke-direct {p2, p3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;-><init>(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-object p2
.end method
