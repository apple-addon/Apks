.class public final Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0018\u0000 \u000c2\u00020\u0001:\u0001\u000cB\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0008\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;",
        "",
        "binding",
        "Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;)V",
        "getBinding$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;",
        "key",
        "",
        "getKey",
        "()Ljava/lang/String;",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;

.field private static final TAG:Ljava/lang/String; = "MetricsIdentifierKey"


# instance fields
.field private final binding:Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;->Companion:Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;)V
    .locals 1

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;->binding:Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getBinding$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;->binding:Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;->binding:Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;->buildKey()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
