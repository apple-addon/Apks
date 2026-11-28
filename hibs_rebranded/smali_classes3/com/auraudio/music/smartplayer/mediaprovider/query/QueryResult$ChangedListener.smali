.class public interface abstract Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ChangedListener"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public abstract onChangeStart(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public abstract onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public abstract onChangedError(Ljava/lang/Throwable;)V
.end method
