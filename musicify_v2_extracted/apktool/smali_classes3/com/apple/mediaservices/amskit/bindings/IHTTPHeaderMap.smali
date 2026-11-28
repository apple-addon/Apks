.class public final Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;,
        Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0083 \u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\n\u001a\u00020\tH\u0083 \u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0010\u0010\u000c\u001a\u00020\tH\u0083 \u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rH\u0086 \u00a2\u0006\u0004\u0008\u000e\u0010\u0003J$\u0010\u0010\u001a\u00020\r2\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u0004H\u0086 \u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00150\u0012\u00a2\u0006\u0004\u0008\u0013\u0010\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "",
        "key",
        "Lcom/apple/mediaservices/amskit/bindings/IteratorPair;",
        "equalRange",
        "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IteratorPair;",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;",
        "begin",
        "()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;",
        "end",
        "",
        "allocate",
        "value",
        "emplace",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "LFj/i;",
        "asSequence",
        "(Ljava/lang/String;)LFj/i;",
        "Lkotlin/Pair;",
        "()LFj/i;",
        "Companion",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/URL Handling/HTTPHeaderMap.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->Companion:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static final asSequence$lambda$1$lambda$0(Lkotlin/Pair;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/String;

    .line 11
    .line 12
    return-object p0
.end method

.method private final native begin()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method private final native end()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method private final native equalRange(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IteratorPair;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "equal_range"
        }
    .end annotation
.end method

.method public static synthetic u(Lkotlin/Pair;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->asSequence$lambda$1$lambda$0(Lkotlin/Pair;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final native allocate()V
.end method

.method public final asSequence()LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->Companion:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->begin()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    move-result-object v1

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->end()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;->iteratorToSequence$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;)LFj/i;

    move-result-object p0

    return-object p0
.end method

.method public final asSequence(Ljava/lang/String;)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LFj/i<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->equalRange(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IteratorPair;

    move-result-object p0

    .line 2
    :try_start_0
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->Companion:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IteratorPair;->first()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    move-result-object v0

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IteratorPair;->second()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;->iteratorToSequence$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;)LFj/i;

    move-result-object p1

    new-instance v0, LC9/d;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LC9/d;-><init>(I)V

    invoke-static {p1, v0}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    return-object p1

    :catchall_0
    move-exception p1

    .line 4
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    invoke-static {p0, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final native emplace(Ljava/lang/String;Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method
