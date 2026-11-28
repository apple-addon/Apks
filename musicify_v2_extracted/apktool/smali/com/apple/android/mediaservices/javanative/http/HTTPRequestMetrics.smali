.class public Lcom/apple/android/mediaservices/javanative/http/HTTPRequestMetrics;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/mediaservices/javanative/http/HTTPRequestMetrics$HTTPRequestMetricsVector;,
        Lcom/apple/android/mediaservices/javanative/http/HTTPRequestMetrics$HTTPRequestMetricsPtr;,
        Lcom/apple/android/mediaservices/javanative/http/HTTPRequestMetrics$HTTPRequestMetricsNative;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "mediaplatform"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "HTTPRequestMetrics.h"
    }
    link = {
        "mediaplatform"
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->load()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
