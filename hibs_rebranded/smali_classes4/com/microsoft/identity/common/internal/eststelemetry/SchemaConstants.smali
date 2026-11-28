.class public Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants$Value;,
        Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants$Key;
    }
.end annotation


# static fields
.field public static final CURRENT_REQUEST_HEADER_NAME:Ljava/lang/String; = "x-client-current-telemetry"

.field public static final CURRENT_SCHEMA_VERSION:Ljava/lang/String; = "2"

.field public static final HEADER_DATA_LIMIT:I = 0xed8

.field public static final LAST_REQUEST_HEADER_NAME:Ljava/lang/String; = "x-client-last-telemetry"

.field public static final SCHEMA_VERSION_KEY:Ljava/lang/String; = "schema_version"

.field public static final SEPARATOR_COMMA:Ljava/lang/String; = ","

.field public static final SEPARATOR_PIPE:Ljava/lang/String; = "|"

.field private static final currentRequestPlatformFields:[Ljava/lang/String;

.field private static final lastRequestPlatformFields:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-string v4, "Microsoft.MSAL.frt_status"

    .line 2
    .line 3
    const-string v5, "Microsoft.MSAL.mrrt_status"

    .line 4
    .line 5
    const-string v0, "Microsoft.MSAL.account_status"

    .line 6
    .line 7
    const-string v1, "Microsoft.MSAL.id_token_status"

    .line 8
    .line 9
    const-string v2, "Microsoft.MSAL.at_status"

    .line 10
    .line 11
    const-string v3, "Microsoft.MSAL.rt_status"

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants;->currentRequestPlatformFields:[Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "is_all_telemetry_data_sent"

    .line 20
    .line 21
    filled-new-array {v0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants;->lastRequestPlatformFields:[Ljava/lang/String;

    .line 26
    .line 27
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

.method public static getCurrentRequestPlatformFields()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants;->currentRequestPlatformFields:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getLastRequestPlatformFields()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants;->lastRequestPlatformFields:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static isCurrentPlatformField(Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants;->currentRequestPlatformFields:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static isLastPlatformField(Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/microsoft/identity/common/internal/eststelemetry/SchemaConstants;->lastRequestPlatformFields:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
