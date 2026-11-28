.class public final Lru/rustore/sdk/core/exception/RuStoreFeatureUnavailableException;
.super Lru/rustore/sdk/core/exception/RuStoreFeatureAvailabilityException;
.source "_"


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "Feature not available"

    .line 4
    .line 5
    :cond_0
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
