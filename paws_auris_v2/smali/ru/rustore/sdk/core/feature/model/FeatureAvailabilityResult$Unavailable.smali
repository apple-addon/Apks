.class public final Lru/rustore/sdk/core/feature/model/FeatureAvailabilityResult$Unavailable;
.super Lru/rustore/sdk/core/feature/model/FeatureAvailabilityResult;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/core/feature/model/FeatureAvailabilityResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Unavailable"
.end annotation


# instance fields
.field public final В:Lru/rustore/sdk/core/exception/RuStoreException;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/core/exception/RuStoreException;)V
    .locals 1

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/core/feature/model/FeatureAvailabilityResult$Unavailable;->В:Lru/rustore/sdk/core/exception/RuStoreException;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getCause()Lru/rustore/sdk/core/exception/RuStoreException;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/feature/model/FeatureAvailabilityResult$Unavailable;->В:Lru/rustore/sdk/core/exception/RuStoreException;

    .line 2
    .line 3
    return-object v0
.end method
