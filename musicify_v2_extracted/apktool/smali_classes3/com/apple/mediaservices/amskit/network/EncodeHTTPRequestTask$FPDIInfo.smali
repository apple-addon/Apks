.class public final Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "FPDIInfo"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000b\u0010\u0008\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;",
        "",
        "buyParams",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "getBuyParams",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "component1",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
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
.field private final buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->copy(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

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
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;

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
    check-cast p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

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

.method public final getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->hashCode()I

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
    const-string v1, "FPDIInfo(buyParams="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
