.class public interface abstract Lcom/sun/jersey/api/client/RequestBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Lcom/sun/jersey/api/client/RequestBuilder;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public varargs abstract accept([Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation
.end method

.method public varargs abstract accept([Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljavax/ws/rs/core/MediaType;",
            ")TT;"
        }
    .end annotation
.end method

.method public varargs abstract acceptLanguage([Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation
.end method

.method public varargs abstract acceptLanguage([Ljava/util/Locale;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/util/Locale;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract cookie(Ljavax/ws/rs/core/Cookie;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/Cookie;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract entity(Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract entity(Ljava/lang/Object;Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract entity(Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljavax/ws/rs/core/MediaType;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract header(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract type(Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MediaType;",
            ")TT;"
        }
    .end annotation
.end method
