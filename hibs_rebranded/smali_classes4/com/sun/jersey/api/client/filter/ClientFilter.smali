.class public abstract Lcom/sun/jersey/api/client/filter/ClientFilter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/ClientHandler;


# instance fields
.field private next:Lcom/sun/jersey/api/client/ClientHandler;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getNext()Lcom/sun/jersey/api/client/ClientHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ClientFilter;->next:Lcom/sun/jersey/api/client/ClientHandler;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;
        }
    .end annotation
.end method

.method public final setNext(Lcom/sun/jersey/api/client/ClientHandler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/ClientFilter;->next:Lcom/sun/jersey/api/client/ClientHandler;

    .line 2
    .line 3
    return-void
.end method
