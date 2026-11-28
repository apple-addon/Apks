.class public final Lcom/apple/mediaservices/amskit/presentation/PageRequest;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0008\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/presentation/PageRequest;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/PageRequest;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/PageRequest;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/PageRequest;",
        "url",
        "Ljava/net/URL;",
        "getUrl",
        "()Ljava/net/URL;",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/PageRequest;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/PageRequest;)V
    .locals 1

    .line 1
    const-string v0, "internal"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/presentation/PageRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/PageRequest;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/PageRequest;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/presentation/PageRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/PageRequest;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUrl()Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/presentation/PageRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/PageRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PageRequest;->getURL()Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->toURL$AMSKit_fullRelease()Ljava/net/URL;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
