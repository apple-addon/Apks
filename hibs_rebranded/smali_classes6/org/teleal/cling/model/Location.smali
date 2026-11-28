.class public Lorg/teleal/cling/model/Location;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected networkAddress:Lorg/teleal/cling/model/NetworkAddress;

.field protected path:Ljava/net/URI;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/model/NetworkAddress;Ljava/net/URI;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lorg/teleal/cling/model/Location;->networkAddress:Lorg/teleal/cling/model/NetworkAddress;

    .line 5
    .line 6
    iput-object p2, p0, Lorg/teleal/cling/model/Location;->path:Ljava/net/URI;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_4

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    check-cast p1, Lorg/teleal/cling/model/Location;

    .line 20
    .line 21
    iget-object v2, p0, Lorg/teleal/cling/model/Location;->networkAddress:Lorg/teleal/cling/model/NetworkAddress;

    .line 22
    .line 23
    iget-object v3, p1, Lorg/teleal/cling/model/Location;->networkAddress:Lorg/teleal/cling/model/NetworkAddress;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Lorg/teleal/cling/model/NetworkAddress;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    iget-object v2, p0, Lorg/teleal/cling/model/Location;->path:Ljava/net/URI;

    .line 33
    .line 34
    iget-object p1, p1, Lorg/teleal/cling/model/Location;->path:Ljava/net/URI;

    .line 35
    .line 36
    invoke-virtual {v2, p1}, Ljava/net/URI;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_3

    .line 41
    .line 42
    return v1

    .line 43
    :cond_3
    return v0

    .line 44
    :cond_4
    :goto_0
    return v1
.end method

.method public getNetworkAddress()Lorg/teleal/cling/model/NetworkAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/model/Location;->networkAddress:Lorg/teleal/cling/model/NetworkAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPath()Ljava/net/URI;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/model/Location;->path:Ljava/net/URI;

    .line 2
    .line 3
    return-object v0
.end method

.method public getURL()Ljava/net/URL;
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/model/Location;->networkAddress:Lorg/teleal/cling/model/NetworkAddress;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/teleal/cling/model/NetworkAddress;->getAddress()Ljava/net/InetAddress;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lorg/teleal/cling/model/Location;->networkAddress:Lorg/teleal/cling/model/NetworkAddress;

    .line 8
    .line 9
    invoke-virtual {v1}, Lorg/teleal/cling/model/NetworkAddress;->getPort()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lorg/teleal/cling/model/Location;->path:Ljava/net/URI;

    .line 14
    .line 15
    invoke-static {v0, v1, v2}, Lorg/teleal/common/util/URIUtil;->createAbsoluteURL(Ljava/net/InetAddress;ILjava/net/URI;)Ljava/net/URL;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/model/Location;->networkAddress:Lorg/teleal/cling/model/NetworkAddress;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/teleal/cling/model/NetworkAddress;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lorg/teleal/cling/model/Location;->path:Ljava/net/URI;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/net/URI;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0
.end method
