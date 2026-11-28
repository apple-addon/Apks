.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest$Companion;",
        "",
        "<init>",
        "()V",
        "make",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;",
        "service",
        "",
        "options",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "logKey",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest$Companion;-><init>()V

    return-void
.end method

.method public static synthetic make$default(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest$Companion;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest$Companion;->make(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final make(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;
    .locals 0

    .line 1
    const-string p0, "service"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "options"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p1, p0, p3}, Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;->make(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance p1, Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;

    .line 20
    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;-><init>(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method
