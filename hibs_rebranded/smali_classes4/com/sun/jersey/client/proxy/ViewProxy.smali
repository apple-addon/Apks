.class public interface abstract Lcom/sun/jersey/client/proxy/ViewProxy;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public abstract asyncView(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/AsyncClientHandler;)Ljava/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            "Lcom/sun/jersey/api/client/async/AsyncClientHandler;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract asyncView(Ljava/lang/Object;Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/AsyncClientHandler;)Ljava/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            "Lcom/sun/jersey/api/client/async/AsyncClientHandler;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract view(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/ClientHandler;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            "Lcom/sun/jersey/api/client/ClientHandler;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract view(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract view(Ljava/lang/Object;Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/ClientHandler;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            "Lcom/sun/jersey/api/client/ClientHandler;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract view(Ljava/lang/Object;Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ")TT;"
        }
    .end annotation
.end method
