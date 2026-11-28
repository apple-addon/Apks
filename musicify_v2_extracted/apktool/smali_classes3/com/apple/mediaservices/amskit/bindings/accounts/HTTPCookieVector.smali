.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u0006H\u0087 \u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\t\u001a\u00020\u0006H\u0087 \u00a2\u0006\u0004\u0008\t\u0010\u0008J\u001a\u0010\u000c\u001a\u00020\u00042\u0008\u0008\u0001\u0010\u000b\u001a\u00020\nH\u0086 \u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u000eH\u0087 \u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0012\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "",
        "allocate",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;",
        "begin",
        "()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;",
        "end",
        "",
        "i",
        "reserve",
        "(J)V",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
        "event",
        "emplaceBack",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)V",
        "LFj/i;",
        "asSequence",
        "()LFj/i;",
        "Iterator",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "vector<std::unique_ptr<AMSCore::HTTPCookie>>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "std"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "vector"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native allocate()V
.end method


# virtual methods
.method public final asSequence()LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LFj/l;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LFj/l;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final native begin()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native emplaceBack(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "",
                "std::unique_ptr<AMSCore::HTTPCookie>&&"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "emplace_back"
        }
    .end annotation
.end method

.method public final native end()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native reserve(J)V
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
.end method
