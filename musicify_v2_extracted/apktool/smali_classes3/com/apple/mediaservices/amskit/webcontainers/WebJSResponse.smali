.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u000c\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;",
        "internal",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)V",
        "Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;",
        "LHj/a;",
        "getDuration-UwyO8pc",
        "()J",
        "duration",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getBody",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "body",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;",
        "getRequest",
        "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;",
        "request",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)V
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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getBody()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;->getBody()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getDuration-UwyO8pc()J
    .locals 2

    .line 1
    sget v0, LHj/a;->d:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;->getDuration()Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;->count()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 14
    .line 15
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    return-wide v0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRequest()Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;->getRequest()Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getRequest(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;-><init>(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method
