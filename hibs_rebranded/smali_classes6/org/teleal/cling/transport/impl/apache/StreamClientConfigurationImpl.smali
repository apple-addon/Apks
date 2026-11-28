.class public Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/teleal/cling/transport/spi/StreamClientConfiguration;


# instance fields
.field private connectionTimeoutSeconds:I

.field private contentCharset:Ljava/lang/String;

.field private dataReadTimeoutSeconds:I

.field private maxTotalConnections:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x400

    .line 5
    .line 6
    iput v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->maxTotalConnections:I

    .line 7
    .line 8
    const/4 v0, 0x5

    .line 9
    iput v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->connectionTimeoutSeconds:I

    .line 10
    .line 11
    iput v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->dataReadTimeoutSeconds:I

    .line 12
    .line 13
    const-string v0, "UTF-8"

    .line 14
    .line 15
    iput-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->contentCharset:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public getConnectionTimeoutSeconds()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->connectionTimeoutSeconds:I

    .line 2
    .line 3
    return v0
.end method

.method public getContentCharset()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->contentCharset:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDataReadTimeoutSeconds()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->dataReadTimeoutSeconds:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaxTotalConnections()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->maxTotalConnections:I

    .line 2
    .line 3
    return v0
.end method

.method public getRequestRetryCount()I
    .locals 1

    const/4 v0, -0x1

    return v0
.end method

.method public getSocketBufferSize()I
    .locals 1

    const/4 v0, -0x1

    return v0
.end method

.method public getStaleCheckingEnabled()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public getUserAgentValue(II)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/model/ServerClientTokens;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lorg/teleal/cling/model/ServerClientTokens;-><init>(II)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lorg/teleal/cling/model/ServerClientTokens;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setConnectionTimeoutSeconds(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->connectionTimeoutSeconds:I

    .line 2
    .line 3
    return-void
.end method

.method public setContentCharset(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->contentCharset:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDataReadTimeoutSeconds(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->dataReadTimeoutSeconds:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaxTotalConnections(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->maxTotalConnections:I

    .line 2
    .line 3
    return-void
.end method
