.class interface abstract Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "FileListCallBack"
.end annotation


# virtual methods
.method public abstract onFail(Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V
.end method

.method public abstract onProgress(Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;>;)V"
        }
    .end annotation
.end method

.method public abstract onSuccess(Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;>;)V"
        }
    .end annotation
.end method
