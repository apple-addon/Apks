.class public final Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Factory"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;",
        "",
        "androidContext",
        "Landroid/content/Context;",
        "<init>",
        "(Landroid/content/Context;)V",
        "getAndroidContext",
        "()Landroid/content/Context;",
        "run",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "data",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "ignore",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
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
.field private final androidContext:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "androidContext"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;->androidContext:Landroid/content/Context;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getAndroidContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;->androidContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final run(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ignore"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, Lorg/json/JSONObject;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {p1, v0, v1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p1, "actionClass"

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "AMSOpenApplicationAction"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    const-string p1, "bundleIdentifier"

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;->androidContext:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    const-string v0, "getPackageManager(...)"

    .line 49
    .line 50
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, p1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    if-nez p2, :cond_0

    .line 58
    .line 59
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 62
    .line 63
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->notFound:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 64
    .line 65
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 66
    .line 67
    const-string p2, "failed to get intent for bundleIdentifier="

    .line 68
    .line 69
    invoke-static {p2, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 v6, 0x0

    .line 75
    const/4 v4, 0x0

    .line 76
    const/16 v7, 0x38

    .line 77
    .line 78
    const/4 v8, 0x0

    .line 79
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :cond_0
    const/high16 p1, 0x10000000

    .line 88
    .line 89
    invoke-virtual {p2, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 93
    .line 94
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction;

    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;->androidContext:Landroid/content/Context;

    .line 97
    .line 98
    invoke-direct {v0, p2, p0}, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction;-><init>(Landroid/content/Intent;Landroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 107
    .line 108
    const-string p1, "incorrect action class"

    .line 109
    .line 110
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p0
.end method
