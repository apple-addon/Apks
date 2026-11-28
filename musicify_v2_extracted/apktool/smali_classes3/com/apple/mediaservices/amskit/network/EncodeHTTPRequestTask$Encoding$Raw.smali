.class public final Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;
.super Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Raw"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000b\u0010\u0008\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;",
        "contentType",
        "",
        "<init>",
        "(Ljava/lang/String;)V",
        "getContentType",
        "()Ljava/lang/String;",
        "component1",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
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
.field private final contentType:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;->Raw:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;-><init>(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->contentType:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->contentType:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->copy(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->contentType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->contentType:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->contentType:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final getContentType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->contentType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->contentType:Ljava/lang/String;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Raw(contentType="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->contentType:Ljava/lang/String;

    .line 9
    .line 10
    const/16 v1, 0x29

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
