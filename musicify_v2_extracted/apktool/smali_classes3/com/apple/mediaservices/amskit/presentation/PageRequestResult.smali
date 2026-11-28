.class public final Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;)V",
        "()V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;",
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


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;

    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;-><init>()V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;->internal:Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;

    return-void
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;->internal:Lcom/apple/mediaservices/amskit/bindings/PageRequestResult;

    .line 2
    .line 3
    return-object p0
.end method
