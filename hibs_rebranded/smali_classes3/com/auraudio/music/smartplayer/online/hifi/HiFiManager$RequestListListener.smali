.class public interface abstract Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "RequestListListener"
.end annotation


# virtual methods
.method public abstract onFail(Ljava/lang/String;)V
.end method

.method public abstract onLoad()V
.end method

.method public abstract onSuccess(Lorg/json/JSONObject;)V
.end method
