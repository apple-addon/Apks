.class public final Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000bH\u0087 J#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000cH\u0087 J#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0087 J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\tH\u0087 J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000eH\u0087 J#\u0010\u000f\u001a\u00020\u00102\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u00122\u000e\u0008\u0003\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0014H\u0087 \u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "withValue",
        "",
        "metricsProvider",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;",
        "key",
        "",
        "value",
        "",
        "",
        "",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;",
        "toNativeHttpMetricsExtern",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPTransactionMetrics;",
        "httpMetrics",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;",
        "clazz",
        "Ljava/lang/Class;",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        ""
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Android/library/src/main/cpp/CallMethod.hpp",
        "AMSKit/Android/library/src/main/cpp/AndroidHTTPMetricsExtractor.hpp"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final native toNativeHttpMetricsExtern(Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;Ljava/lang/Class;)Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPTransactionMetrics;
    .param p0    # Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
            withEnv = true
        .end annotation
    .end param
    .param p1    # Ljava/lang/Class;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;",
            "Ljava/lang/Class<",
            "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPTransactionMetrics;"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AndroidHTTPMetricsExtractor::convert"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static synthetic toNativeHttpMetricsExtern$default(Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;Ljava/lang/Class;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPTransactionMetrics;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const-class p1, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;->toNativeHttpMetricsExtern(Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;Ljava/lang/Class;)Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPTransactionMetrics;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final native withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;D)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "CallMethod(&AMSCore::IMetricsProvider::Event::withValue<double>)"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method public static final native withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;J)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "CallMethod(&AMSCore::IMetricsProvider::Event::withValue<std::int64_t>)"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method public static final native withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "CallMethod(&AMSCore::IMetricsProvider::Event::withValue<AMSCore::Any>)"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method public static final native withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "CallMethod(&AMSCore::IMetricsProvider::Event::withValue<std::string>)"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method public static final native withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;Z)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "CallMethod(&AMSCore::IMetricsProvider::Event::withValue<bool>)"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method
