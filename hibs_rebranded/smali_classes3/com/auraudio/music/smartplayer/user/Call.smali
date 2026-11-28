.class public interface abstract Lcom/auraudio/music/smartplayer/user/Call;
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
.method public abstract call()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract call(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public abstract call(ZLcom/auraudio/music/smartplayer/user/Callback;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public abstract cancel()Z
.end method
