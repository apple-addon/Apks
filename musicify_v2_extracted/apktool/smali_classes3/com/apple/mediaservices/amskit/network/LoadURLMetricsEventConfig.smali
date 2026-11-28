.class public final Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00082\u00020\u0001:\u0001\u0008B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;",
        "",
        "config",
        "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)V",
        "getConfig$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;",
        "Companion",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;


# instance fields
.field private final config:Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;->Companion:Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;->config:Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;-><init>(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)V

    return-void
.end method


# virtual methods
.method public final getConfig$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;->config:Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;

    .line 2
    .line 3
    return-object p0
.end method
