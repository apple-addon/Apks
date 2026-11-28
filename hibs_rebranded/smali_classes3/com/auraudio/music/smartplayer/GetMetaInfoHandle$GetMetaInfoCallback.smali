.class public interface abstract Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "GetMetaInfoCallback"
.end annotation


# virtual methods
.method public abstract onComplete(Ljava/lang/String;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onErr(Ljava/lang/String;I)V
.end method
