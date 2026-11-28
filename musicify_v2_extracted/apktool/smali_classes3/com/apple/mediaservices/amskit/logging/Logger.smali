.class public final Lcom/apple/mediaservices/amskit/logging/Logger;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/logging/Logger$Companion;,
        Lcom/apple/mediaservices/amskit/logging/Logger$Level;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000 \u000c2\u00020\u0001:\u0002\u000b\u000cB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/logging/Logger;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;)V",
        "setLoggingLevel",
        "",
        "level",
        "Lcom/apple/mediaservices/amskit/logging/Logger$Level;",
        "getLoggingLevel",
        "Level",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/logging/Logger$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/logging/Logger$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger;->Companion:Lcom/apple/mediaservices/amskit/logging/Logger$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/logging/Logger;->internal:Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/logging/Logger;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;)V

    return-void
.end method

.method public static final get()Lcom/apple/mediaservices/amskit/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/logging/Logger;->Companion:Lcom/apple/mediaservices/amskit/logging/Logger$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/logging/Logger$Companion;->get()Lcom/apple/mediaservices/amskit/logging/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public final getLoggingLevel()Lcom/apple/mediaservices/amskit/logging/Logger$Level;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/logging/Logger;->internal:Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;->getLoggingLevel()B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->getEntries()Lhi/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->getValue()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-byte v2, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;->value:B

    .line 32
    .line 33
    if-ne v2, p0, :cond_0

    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 37
    .line 38
    const-string v0, "Collection contains no element matching the predicate."

    .line 39
    .line 40
    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0
.end method

.method public final setLoggingLevel(Lcom/apple/mediaservices/amskit/logging/Logger$Level;)V
    .locals 1

    .line 1
    const-string v0, "level"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/logging/Logger;->internal:Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->getValue()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-byte p1, p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;->value:B

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AMSCoreLogger;->setLoggingLevel(B)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
