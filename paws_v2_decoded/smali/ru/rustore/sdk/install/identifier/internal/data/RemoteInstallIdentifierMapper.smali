.class public final Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper$Companion;
    }
.end annotation


# static fields
.field public static final INSTALLATION_DATE_KEY:Ljava/lang/String; = "installationDate"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final INSTALLATION_ID_KEY:Ljava/lang/String; = "installationId"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final VERSION_CODE_KEY:Ljava/lang/String; = "versionCode"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final mapToModel(Ljava/lang/String;)Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;
    .locals 5

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

    .line 12
    .line 13
    const-string v1, "installationId"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 20
    .line 21
    const-string v3, "versionCode"

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v3

    .line 27
    invoke-direct {v2, v3, v4}, Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;-><init>(J)V

    .line 28
    .line 29
    .line 30
    const-string v3, "installationDate"

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    invoke-direct {p1, v1, v2, v3, v4}, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;-><init>(Ljava/lang/String;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :goto_0
    instance-of v0, p1, Lkotlin/Result$Failure;

    .line 46
    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    :cond_0
    check-cast p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

    .line 51
    .line 52
    return-object p1
.end method
