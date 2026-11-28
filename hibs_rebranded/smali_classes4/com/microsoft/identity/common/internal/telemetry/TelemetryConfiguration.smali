.class public Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration$SerializedNames;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x382fd8e0bf3888e5L


# instance fields
.field private mDebugEnabled:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "debug_enabled"
    .end annotation
.end field

.field private mNotifyOnFailureOnly:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "notify_on_failure_only"
    .end annotation
.end field

.field private mPiiEnabled:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "pii_enabled"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mPiiEnabled:Z

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mNotifyOnFailureOnly:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mDebugEnabled:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public isDebugEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mDebugEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPiiEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mPiiEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public setDebugEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mDebugEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setNotifyOnFailureOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mNotifyOnFailureOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPiiEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mPiiEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public shouldNotifyOnFailureOnly()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/microsoft/identity/common/internal/telemetry/TelemetryConfiguration;->mNotifyOnFailureOnly:Z

    .line 2
    .line 3
    return v0
.end method
