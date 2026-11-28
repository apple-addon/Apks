.class public final Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JI\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\nj\u0004\u0018\u0001`\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u0006\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LQj/j0;",
        "Ljava/lang/ref/WeakReference;",
        "Landroid/content/Context;",
        "activityContextHint",
        "Lkotlin/Function2;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;",
        "makeFactory",
        "(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;->INSTANCE:Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;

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


# virtual methods
.method public final makeFactory(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;)",
            "Loi/p<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-string p0, "amsKit"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "activityContextHint"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getAndroidOptions$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AndroidOptions;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/AndroidOptions;->getBillingMode()Lcom/apple/mediaservices/amskit/BillingMode;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    aget p0, v0, p0

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    if-eq p0, v0, :cond_2

    .line 29
    .line 30
    const/4 p1, 0x2

    .line 31
    if-eq p0, p1, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x3

    .line 34
    if-ne p0, p1, :cond_0

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    return-object p0

    .line 38
    :cond_0
    new-instance p0, Lai/n;

    .line 39
    .line 40
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    sget-object p0, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;->makeFactory()Loi/p;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_2
    sget-object p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;

    .line 52
    .line 53
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;->makeFactory(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method
