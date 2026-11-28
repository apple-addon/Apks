.class public final Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$AndroidNetworkProviderException;
.super Ljava/lang/Exception;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AndroidNetworkProviderException"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$AndroidNetworkProviderException;",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "cause",
        "",
        "metrics",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "<init>",
        "(Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V",
        "getMetrics",
        "()Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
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
.field private final metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V
    .locals 1

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "metrics"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$AndroidNetworkProviderException;->metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final getMetrics()Lcom/apple/mediaservices/amskit/network/HTTPMetrics;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$AndroidNetworkProviderException;->metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 2
    .line 3
    return-object p0
.end method
