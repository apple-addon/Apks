.class public final Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0008\r\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B9\u0008\u0016\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00070\r\u00a2\u0006\u0004\u0008\u0004\u0010\u000eJ\u0008\u0010\u0019\u001a\u00020\u0007H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0011\u0010\u0008\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00070\r8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;)V",
        "channelCustomerId",
        "",
        "linkParams",
        "productCode",
        "response",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "supplementaryFields",
        "",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/Set;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;",
        "getChannelCustomerId",
        "()Ljava/lang/String;",
        "getLinkParams",
        "getProductCode",
        "getResponse",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getSupplementaryFields",
        "()Ljava/util/Set;",
        "toString",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;->internal:Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/Set;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "linkParams"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productCode"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "response"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "supplementaryFields"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p2}, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkParams;->make(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedChannelLinkParams;

    move-result-object p2

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p2

    invoke-interface {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    move-result-object p2

    move-object v2, p2

    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkParams;

    .line 3
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    move-result-object v4

    .line 4
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StringSet;

    invoke-direct {v5}, Lcom/apple/mediaservices/amskit/bindings/StringSet;-><init>()V

    .line 5
    invoke-interface {p5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    .line 6
    new-instance p5, Lorg/bytedeco/javacpp/BytePointer;

    invoke-direct {p5, p4}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v5, p5}, Lcom/apple/mediaservices/amskit/bindings/StringSet;->insert(Lorg/bytedeco/javacpp/BytePointer;)V

    sget-object p4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-interface {p5}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p0, v0

    .line 8
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    invoke-static {p5, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p1

    .line 9
    :cond_0
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;

    move-object v1, p1

    move-object v3, p3

    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/ChannelLinkParams;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/StringSet;)V

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;)V

    return-void
.end method


# virtual methods
.method public final getChannelCustomerId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;->internal:Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;->getChannelCustomerId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;->internal:Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLinkParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;->internal:Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;->getLinkParams()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkParams;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkParams;->getLinkParamsString()Lorg/bytedeco/javacpp/BytePointer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0

    .line 21
    :cond_1
    :goto_0
    const-string p0, ""

    .line 22
    .line 23
    return-object p0
.end method

.method public final getProductCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;->internal:Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;->getProductCode()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object p0

    .line 17
    :cond_1
    :goto_0
    const-string p0, ""

    .line 18
    .line 19
    return-object p0
.end method

.method public final getResponse()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;->internal:Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;->getResponse()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getSupplementaryFields()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult$supplementaryFields$it$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult$supplementaryFields$it$1;-><init>(Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;Lkotlin/coroutines/Continuation;)V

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
    invoke-static {p0}, LFj/t;->N(LFj/i;)Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;->internal:Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ToStringAdaptorChannelLink;->toString(Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
