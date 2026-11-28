.class public final Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0007\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;",
        "",
        "<init>",
        "()V",
        "match",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;",
        "url",
        "Ljava/net/URL;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "Type",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;->INSTANCE:Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;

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

.method public static synthetic a(Ljava/lang/Byte;)Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;->match$lambda$1(Ljava/lang/Byte;)Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final match$lambda$1(Ljava/lang/Byte;)Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;->getEntries()Lhi/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;->getValue$AMSKit_fullRelease()B

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {p0}, Ljava/lang/Byte;->byteValue()B

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-ne v2, v3, :cond_0

    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 33
    .line 34
    const-string v0, "Collection contains no element matching the predicate."

    .line 35
    .line 36
    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0
.end method


# virtual methods
.method public final match(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "url"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "bag"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->match(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/IBag;)Lcom/apple/mediaservices/amskit/bindings/ExpectedByte;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    new-instance p1, LEc/a;

    .line 30
    .line 31
    const/4 p2, 0x0

    .line 32
    invoke-direct {p1, p2}, LEc/a;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method
