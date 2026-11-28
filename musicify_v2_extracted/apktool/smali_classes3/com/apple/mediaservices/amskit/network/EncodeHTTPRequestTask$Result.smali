.class public final Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b0\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"R\u0011\u0010$\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010#R\u0011\u0010(\u001a\u00020%8F\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;",
        "native",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)V",
        "",
        "key",
        "LFj/i;",
        "getHeader",
        "(Ljava/lang/String;)LFj/i;",
        "Lkotlin/Pair;",
        "getAllHeaders",
        "()LFj/i;",
        "",
        "array",
        "",
        "offset",
        "length",
        "",
        "getBody",
        "([BII)V",
        "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;",
        "getNative$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;",
        "",
        "bodySize",
        "J",
        "getBodySize",
        "()J",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;",
        "method",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;",
        "getMethod",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;",
        "()[B",
        "body",
        "Ljava/net/URL;",
        "getUrl",
        "()Ljava/net/URL;",
        "url",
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
.field private final bodySize:J

.field private final method:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

.field private final native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)V
    .locals 2

    .line 1
    const-string v0, "native"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;->getBodySize()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    int-to-long v0, v0

    .line 16
    iput-wide v0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->bodySize:J

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;->getMethod()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Connect:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-ne p1, v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Delete:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-ne p1, v1, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Get:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-ne p1, v1, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Head:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-ne p1, v1, :cond_3

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Options:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-ne p1, v1, :cond_4

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Patch:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-ne p1, v1, :cond_5

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_5
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Post:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-ne p1, v1, :cond_6

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_6
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Put:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-ne p1, v1, :cond_7

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_7
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Trace:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-ne p1, v1, :cond_8

    .line 101
    .line 102
    :goto_0
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->method:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 103
    .line 104
    return-void

    .line 105
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 106
    .line 107
    new-instance v0, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string v1, "Invalid method should never occur "

    .line 110
    .line 111
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p0
.end method


# virtual methods
.method public final getAllHeaders()LFj/i;
    .locals 0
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

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;->getHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->asSequence()LFj/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getBody([BII)V
    .locals 1

    const-string v0, "array"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;->getBody()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    :try_start_0
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/BytePointer;->get([BII)Lorg/bytedeco/javacpp/BytePointer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    return-void

    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception p2

    invoke-static {p0, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public final getBody()[B
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;->getBodySize()I

    move-result v0

    new-array v0, v0, [B

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;->getBody()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    :try_start_0
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/BytePointer;->get([B)Lorg/bytedeco/javacpp/BytePointer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    return-object v0

    :catchall_0
    move-exception v0

    .line 4
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v1

    invoke-static {p0, v0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public final getBodySize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->bodySize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getHeader(Ljava/lang/String;)LFj/i;
    .locals 1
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

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;->getHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->asSequence(Ljava/lang/String;)LFj/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final getMethod()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->method:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUrl()Ljava/net/URL;
    .locals 1

    .line 1
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->native:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;->getURL()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
