.class public Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/common/internal/eststelemetry/IRequestTelemetryCache;


# static fields
.field private static final LAST_TELEMETRY_HEADER_STRING_CACHE_KEY:Ljava/lang/String; = "last_telemetry_header_string"

.field private static final LAST_TELEMETRY_OBJECT_CACHE_KEY:Ljava/lang/String; = "last_telemetry_object"

.field private static final LAST_TELEMETRY_SCHEMA_VERSION_CACHE_KEY:Ljava/lang/String; = "last_telemetry_schema_version"

.field private static final TAG:Ljava/lang/String; = "SharedPreferencesLastRequestTelemetryCache"


# instance fields
.field private final mGson:Lcom/google/gson/Gson;

.field private final mSharedPreferencesFileManager:Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;)V
    .locals 3
    .param p1    # Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->TAG:Ljava/lang/String;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "Init: "

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lcom/microsoft/identity/common/internal/logging/Logger;->verbose(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->mSharedPreferencesFileManager:Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;

    .line 27
    .line 28
    new-instance p1, Lcom/google/gson/Gson;

    .line 29
    .line 30
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->mGson:Lcom/google/gson/Gson;

    .line 34
    .line 35
    return-void
.end method

.method private generateCacheValue(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->mGson:Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJsonTree(Ljava/lang/Object;)Lcom/google/gson/JsonElement;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->getAsJsonObject()Lcom/google/gson/JsonObject;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->mGson:Lcom/google/gson/Gson;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Lcom/google/gson/JsonElement;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method private saveRequestTelemetryObjectToCache(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)V
    .locals 1
    .param p1    # Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->generateCacheValue(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "last_telemetry_object"

    .line 6
    .line 7
    invoke-direct {p0, v0, p1}, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->saveToTelemetryCache(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private saveTelemetryHeaderStringToCache(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)V
    .locals 1
    .param p1    # Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;->getCompleteHeaderString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "last_telemetry_header_string"

    .line 6
    .line 7
    invoke-direct {p0, v0, p1}, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->saveToTelemetryCache(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private saveTelemetrySchemaVersionToCache(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)V
    .locals 1
    .param p1    # Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;->getSchemaVersion()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "last_telemetry_schema_version"

    .line 6
    .line 7
    invoke-direct {p0, v0, p1}, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->saveToTelemetryCache(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private saveToTelemetryCache(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->mSharedPreferencesFileManager:Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public declared-synchronized getRequestTelemetryFromCache()Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;
    .locals 4
    .annotation build Lf/Q;
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->mSharedPreferencesFileManager:Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;

    .line 3
    .line 4
    const-string v1, "last_telemetry_object"

    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v2, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->TAG:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v2, ":getRequestTelemetryFromCache"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v2, "There is no last request telemetry saved in the cache. Returning NULL"

    .line 33
    .line 34
    invoke-static {v0, v2}, Lcom/microsoft/identity/common/internal/logging/Logger;->info(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-object v1

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_2

    .line 41
    :cond_0
    :try_start_1
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->mGson:Lcom/google/gson/Gson;

    .line 42
    .line 43
    const-class v3, Lcom/microsoft/identity/common/internal/eststelemetry/LastRequestTelemetry;

    .line 44
    .line 45
    invoke-virtual {v2, v0, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/microsoft/identity/common/internal/eststelemetry/LastRequestTelemetry;

    .line 50
    .line 51
    if-nez v0, :cond_1

    .line 52
    .line 53
    new-instance v2, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    sget-object v3, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->TAG:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v3, ":getRequestTelemetryFromCache"

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v3, "Last Request Telemetry deserialization failed"

    .line 73
    .line 74
    invoke-static {v2, v3}, Lcom/microsoft/identity/common/internal/logging/Logger;->warn(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Lcom/google/gson/JsonSyntaxException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catch_0
    move-exception v0

    .line 79
    goto :goto_1

    .line 80
    :cond_1
    :goto_0
    monitor-exit p0

    .line 81
    return-object v0

    .line 82
    :goto_1
    :try_start_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    sget-object v3, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->TAG:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v3, ":getRequestTelemetryFromCache"

    .line 93
    .line 94
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    const-string v3, "Last Request Telemetry deserialization failed"

    .line 102
    .line 103
    invoke-static {v2, v3, v0}, Lcom/microsoft/identity/common/internal/logging/Logger;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 104
    .line 105
    .line 106
    monitor-exit p0

    .line 107
    return-object v1

    .line 108
    :goto_2
    monitor-exit p0

    .line 109
    throw v0
.end method

.method public getSharedPreferencesFileManager()Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->mSharedPreferencesFileManager:Lcom/microsoft/identity/common/internal/cache/ISharedPreferencesFileManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public declared-synchronized saveRequestTelemetryToCache(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)V
    .locals 2
    .param p1    # Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->TAG:Ljava/lang/String;

    .line 3
    .line 4
    const-string v1, "Saving Last Request Telemetry to cache..."

    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/microsoft/identity/common/internal/logging/Logger;->verbose(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->saveRequestTelemetryObjectToCache(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->saveTelemetryHeaderStringToCache(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, p1}, Lcom/microsoft/identity/common/internal/eststelemetry/SharedPreferencesLastRequestTelemetryCache;->saveTelemetrySchemaVersionToCache(Lcom/microsoft/identity/common/internal/eststelemetry/RequestTelemetry;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit p0

    .line 22
    throw p1
.end method
