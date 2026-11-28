.class public Lcom/sun/jersey/api/client/UniformInterfaceException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field private final transient r:Lcom/sun/jersey/api/client/ClientResponse;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/ClientResponse;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/UniformInterfaceException;-><init>(Lcom/sun/jersey/api/client/ClientResponse;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/api/client/ClientResponse;Z)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->bufferEntity()V

    .line 4
    :cond_0
    iput-object p1, p0, Lcom/sun/jersey/api/client/UniformInterfaceException;->r:Lcom/sun/jersey/api/client/ClientResponse;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/sun/jersey/api/client/ClientResponse;)V
    .locals 1

    const/4 v0, 0x1

    .line 5
    invoke-direct {p0, p1, p2, v0}, Lcom/sun/jersey/api/client/UniformInterfaceException;-><init>(Ljava/lang/String;Lcom/sun/jersey/api/client/ClientResponse;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/sun/jersey/api/client/ClientResponse;Z)V
    .locals 0

    .line 6
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    if-eqz p3, :cond_0

    .line 7
    invoke-virtual {p2}, Lcom/sun/jersey/api/client/ClientResponse;->bufferEntity()V

    .line 8
    :cond_0
    iput-object p2, p0, Lcom/sun/jersey/api/client/UniformInterfaceException;->r:Lcom/sun/jersey/api/client/ClientResponse;

    return-void
.end method


# virtual methods
.method public getResponse()Lcom/sun/jersey/api/client/ClientResponse;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/UniformInterfaceException;->r:Lcom/sun/jersey/api/client/ClientResponse;

    .line 2
    .line 3
    return-object v0
.end method
