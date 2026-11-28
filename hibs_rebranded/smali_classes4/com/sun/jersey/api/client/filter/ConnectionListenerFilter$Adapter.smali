.class final Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter$Adapter;
.super Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Adapter"
.end annotation


# instance fields
.field private final listener:Lcom/sun/jersey/api/client/filter/ContainerListener;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/ClientRequestAdapter;Lcom/sun/jersey/api/client/filter/ContainerListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;-><init>(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter$Adapter;->listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public adapt(Lcom/sun/jersey/api/client/ClientRequest;Ljava/io/OutputStream;)Ljava/io/OutputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;->getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1, p1, p2}, Lcom/sun/jersey/api/client/ClientRequestAdapter;->adapt(Lcom/sun/jersey/api/client/ClientRequest;Ljava/io/OutputStream;)Ljava/io/OutputStream;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lcom/sun/jersey/api/client/filter/ConnectionListenerFilter$Adapter;->listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2}, Lcom/sun/jersey/api/client/filter/ReportingOutputStream;-><init>(Ljava/io/OutputStream;Lcom/sun/jersey/api/client/filter/ContainerListener;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
