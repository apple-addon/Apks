.class public interface abstract Lcom/auraudio/subsonicapi/IData;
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
.method public abstract onData(Lretrofit2/Response;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Response<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public abstract onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
.end method

.method public abstract onStart()V
.end method
