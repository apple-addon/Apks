.class public Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/teleal/cling/transport/spi/StreamClientConfiguration;


# instance fields
.field private connectionTimeoutSeconds:I

.field private dataReadTimeoutSeconds:I

.field private usePersistentConnections:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->usePersistentConnections:Z

    .line 6
    .line 7
    const/4 v0, 0x5

    .line 8
    iput v0, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->connectionTimeoutSeconds:I

    .line 9
    .line 10
    iput v0, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->dataReadTimeoutSeconds:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getConnectionTimeoutSeconds()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->connectionTimeoutSeconds:I

    .line 2
    .line 3
    return v0
.end method

.method public getDataReadTimeoutSeconds()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->dataReadTimeoutSeconds:I

    .line 2
    .line 3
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

.method public isUsePersistentConnections()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->usePersistentConnections:Z

    .line 2
    .line 3
    return v0
.end method

.method public setConnectionTimeoutSeconds(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->connectionTimeoutSeconds:I

    .line 2
    .line 3
    return-void
.end method

.method public setDataReadTimeoutSeconds(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->dataReadTimeoutSeconds:I

    .line 2
    .line 3
    return-void
.end method

.method public setUsePersistentConnections(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/teleal/cling/transport/impl/StreamClientConfigurationImpl;->usePersistentConnections:Z

    .line 2
    .line 3
    return-void
.end method
