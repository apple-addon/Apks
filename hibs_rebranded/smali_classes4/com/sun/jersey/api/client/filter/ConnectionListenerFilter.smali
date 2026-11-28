.class public Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter;
.super Lcom/sun/jersey/api/client/filter/ClientFilter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter$Adapter;
    }
.end annotation


# instance fields
.field private final listenerFactory:Lcom/sun/jersey/api/client/filter/OnStartConnectionListener;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/filter/OnStartConnectionListener;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/filter/ClientFilter;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter;->listenerFactory:Lcom/sun/jersey/api/client/filter/OnStartConnectionListener;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v0, "ConnectionListenerFilter can\'t be initiated without OnStartConnectionListener"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method


# virtual methods
.method public handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter;->listenerFactory:Lcom/sun/jersey/api/client/filter/OnStartConnectionListener;

    .line 2
    .line 3
    new-instance v1, Lcom/sun/jersey/api/client/filter/ClientRequestContainer;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lcom/sun/jersey/api/client/filter/ClientRequestContainer;-><init>(Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lcom/sun/jersey/api/client/filter/OnStartConnectionListener;->onStart(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter$Adapter;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {v1, v2, v0}, Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter$Adapter;-><init>(Lcom/sun/jersey/api/client/ClientRequestAdapter;Lcom/sun/jersey/api/client/filter/ContainerListener;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v1}, Lcom/sun/jersey/api/client/ClientRequest;->setAdapter(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1, p1}, Lcom/sun/jersey/api/client/ClientHandler;->handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->hasEntity()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getEntityInputStream()Ljava/io/InputStream;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getLength()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    int-to-long v2, v2

    .line 47
    invoke-virtual {v0, v2, v3}, Lcom/sun/jersey/api/client/filter/ContainerListener;->onReceiveStart(J)V

    .line 48
    .line 49
    .line 50
    new-instance v2, Lcom/sun/jersey/api/client/filter/ReportingInputStream;

    .line 51
    .line 52
    invoke-direct {v2, v1, v0}, Lcom/sun/jersey/api/client/filter/ReportingInputStream;-><init>(Ljava/io/InputStream;Lcom/sun/jersey/api/client/filter/ContainerListener;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v2}, Lcom/sun/jersey/api/client/ClientResponse;->setEntityInputStream(Ljava/io/InputStream;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/ContainerListener;->onFinish()V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-object p1
.end method
