.class public final Lru/rustore/sdk/metrics/internal/k1;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static a(Ljava/util/ArrayList;)Ljavax/net/ssl/X509TrustManager;
    .locals 2

    .line 1
    const-string v0, "signedCertificates"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x18

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    new-instance v0, Lru/rustore/sdk/metrics/internal/network/ssl/CompositeX509TrustManagerApi24;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lru/rustore/sdk/metrics/internal/network/ssl/CompositeX509TrustManagerApi24;-><init>(Ljava/util/ArrayList;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v0, Lru/rustore/sdk/metrics/internal/network/ssl/CompositeX509TrustManager;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lru/rustore/sdk/metrics/internal/network/ssl/CompositeX509TrustManager;-><init>(Ljava/util/ArrayList;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method
