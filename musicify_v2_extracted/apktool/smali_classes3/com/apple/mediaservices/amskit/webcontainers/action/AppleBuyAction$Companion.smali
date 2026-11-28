.class public final Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u0004j\u0002`\t\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function2;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;",
        "makeFactory",
        "()Loi/p;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;->makeFactory$lambda$1(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;->makeFactory$lambda$1$lambda$0(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final makeFactory$lambda$1(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebClientContext;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->makeBuyAction(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance p1, LBa/q;

    .line 28
    .line 29
    const/4 v0, 0x6

    .line 30
    invoke-direct {p1, v0}, LBa/q;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method private static final makeFactory$lambda$1$lambda$0(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final makeFactory()Loi/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/p<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcb/c0;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-direct {p0, v0}, Lcb/c0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method
