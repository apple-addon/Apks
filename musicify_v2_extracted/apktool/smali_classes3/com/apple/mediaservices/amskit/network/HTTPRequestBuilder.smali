.class public final Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\"\n\u0002\u0010\u0005\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0018\u0000 32\u00020\u0001:\u00013B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0008B\u0011\u0008\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0004\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\'\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u0019\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00102\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u001f\u0010 J\'\u0010!\u001a\u00020\u00122\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\u00a2\u0006\u0004\u0008!\u0010\u0014J\u0015\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010&\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008&\u0010\u0008J\u001b\u0010*\u001a\u00020\u00122\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020(0\'\u00a2\u0006\u0004\u0008*\u0010+J\u0015\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,\u00a2\u0006\u0004\u0008.\u0010/R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u00100\u001a\u0004\u00081\u00102\u00a8\u00064"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;",
        "internal",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;)V",
        "Ljava/net/URL;",
        "url",
        "(Ljava/net/URL;)V",
        "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
        "request",
        "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;)V",
        "build",
        "()Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
        "LFj/i;",
        "Lkotlin/Pair;",
        "",
        "headers",
        "",
        "withAdditionalHeaders",
        "(LFj/i;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "body",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;",
        "encoding",
        "withBody",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;)V",
        "",
        "([B)V",
        "name",
        "value",
        "withHeader",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "withHeaders",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;",
        "method",
        "withMethod",
        "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V",
        "withURL",
        "",
        "",
        "characters",
        "withURLAdditionalEncodedCharacters",
        "(Ljava/util/Set;)V",
        "",
        "useOnlyCacheData",
        "withUseOnlyCacheData",
        "(Z)V",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->Companion:Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/network/HTTPRequest;)V
    .locals 1

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;)V
    .locals 3

    const-string v0, "url"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->Companion:Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;

    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "toString(...)"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;->parse(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p1

    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    move-result-object p1

    const-string v1, "getOrThrow(...)"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;)V

    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/mediaservices/amskit/network/HTTPRequest;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->buildSPtr()Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestKt;->wrap(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 2
    .line 3
    return-object p0
.end method

.method public final withAdditionalHeaders(LFj/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "headers"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->Companion:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;->fromSequence$AMSKit_fullRelease(LFj/i;)Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withAdditionalHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    :catchall_1
    move-exception v0

    .line 27
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public final withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;)V
    .locals 1

    const-string v0, "body"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encoding"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    move-result-object p1

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;

    move-result-object p2

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;->getValue()B

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;B)V

    return-void
.end method

.method public final withBody([B)V
    .locals 1

    const-string v0, "body"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withBody(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    return-void

    :catchall_0
    move-exception p0

    .line 4
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception p1

    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public final withHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final withHeaders(LFj/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "headers"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->Companion:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;->fromSequence$AMSKit_fullRelease(LFj/i;)Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    :catchall_1
    move-exception v0

    .line 27
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public final withMethod(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withMethod(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final withURL(Ljava/net/URL;)V
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final withURLAdditionalEncodedCharacters(Ljava/util/Set;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Byte;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "characters"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/CharSet;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/CharSet;-><init>()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/Number;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Number;->byteValue()B

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CharSet;->insert(B)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withURLAdditionalEncodedCharacters(Lcom/apple/mediaservices/amskit/bindings/CharSet;)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :goto_1
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    :catchall_1
    move-exception p1

    .line 50
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public final withUseOnlyCacheData(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;->withUseOnlyCacheData(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
