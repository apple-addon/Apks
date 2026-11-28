.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageView;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/PageView$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageView;",
        "",
        "<init>",
        "()V",
        "isSupportedURL",
        "",
        "url",
        "",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/Bag;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "AMSUIKit_release"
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
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageView;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageView;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageView;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageView;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageView;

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

.method public static synthetic a(Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;)Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageView;->isSupportedURL$lambda$0(Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;)Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final isSupportedURL$lambda$0(Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;)Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method


# virtual methods
.method public final isSupportedURL(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/Bag;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;->INSTANCE:Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;

    .line 2
    .line 3
    new-instance p3, Ljava/net/URL;

    .line 4
    .line 5
    invoke-direct {p3, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p3, p2}, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;->match(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance p1, LSa/z;

    .line 13
    .line 14
    const/4 p2, 0x4

    .line 15
    invoke-direct {p1, p2}, LSa/z;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 34
    .line 35
    if-eqz p1, :cond_5

    .line 36
    .line 37
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    :goto_0
    check-cast p0, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 44
    .line 45
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    const/4 p1, -0x1

    .line 49
    if-nez p0, :cond_1

    .line 50
    .line 51
    move p0, p1

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    sget-object p2, Lcom/apple/mediaservices/amsuikit/pageview/PageView$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    aget p0, p2, p0

    .line 60
    .line 61
    :goto_1
    if-eq p0, p1, :cond_3

    .line 62
    .line 63
    const/4 p1, 0x1

    .line 64
    if-eq p0, p1, :cond_4

    .line 65
    .line 66
    const/4 p2, 0x2

    .line 67
    if-eq p0, p2, :cond_4

    .line 68
    .line 69
    const/4 p1, 0x3

    .line 70
    if-ne p0, p1, :cond_2

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    new-instance p0, Lai/n;

    .line 74
    .line 75
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_3
    :goto_2
    const/4 p1, 0x0

    .line 80
    :cond_4
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :cond_5
    new-instance p0, Lai/n;

    .line 86
    .line 87
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 88
    .line 89
    .line 90
    throw p0
.end method
