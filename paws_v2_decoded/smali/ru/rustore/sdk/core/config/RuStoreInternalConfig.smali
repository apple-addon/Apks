.class public final Lru/rustore/sdk/core/config/RuStoreInternalConfig;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;


# instance fields
.field public final В:Lru/rustore/sdk/core/config/SdkType;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/core/config/RuStoreInternalConfig;->Companion:Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lru/rustore/sdk/core/config/SdkType;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/core/config/RuStoreInternalConfig;->В:Lru/rustore/sdk/core/config/SdkType;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getSdkType()Lru/rustore/sdk/core/config/SdkType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/config/RuStoreInternalConfig;->В:Lru/rustore/sdk/core/config/SdkType;

    .line 2
    .line 3
    return-object v0
.end method
