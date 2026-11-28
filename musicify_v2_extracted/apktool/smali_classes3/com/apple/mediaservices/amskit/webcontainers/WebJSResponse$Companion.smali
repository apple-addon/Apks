.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J+\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;",
        "request",
        "",
        "body",
        "LHj/a;",
        "duration",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;",
        "make-SxA4cEA",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;[BJ)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "make",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;->make_SxA4cEA$lambda$0(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final make_SxA4cEA$lambda$0(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final make-SxA4cEA(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;[BJ)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;",
            "[BJ)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "request"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "body"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 16
    .line 17
    invoke-direct {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    .line 18
    .line 19
    .line 20
    new-instance p2, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 21
    .line 22
    invoke-static {p3, p4}, LHj/a;->n(J)J

    .line 23
    .line 24
    .line 25
    move-result-wide p3

    .line 26
    invoke-direct {p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;-><init>(J)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;->make(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)Lcom/apple/mediaservices/amskit/bindings/ExpectedWebJSResponse;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    new-instance p1, LO4/x;

    .line 38
    .line 39
    const/16 p2, 0x9

    .line 40
    .line 41
    invoke-direct {p1, p2}, LO4/x;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method
