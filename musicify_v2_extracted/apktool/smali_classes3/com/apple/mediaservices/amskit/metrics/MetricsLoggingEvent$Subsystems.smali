.class public final Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Subsystems"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;",
        "",
        "<init>",
        "()V",
        "DynamicUI",
        "",
        "Engagement",
        "WebContainer",
        "FPDI",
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


# static fields
.field public static final DynamicUI:Ljava/lang/String; = "DynamicUI"

.field public static final Engagement:Ljava/lang/String; = "Engagement"

.field public static final FPDI:Ljava/lang/String; = "FPDI"

.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;

.field public static final WebContainer:Ljava/lang/String; = "WebContainer"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;->INSTANCE:Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
