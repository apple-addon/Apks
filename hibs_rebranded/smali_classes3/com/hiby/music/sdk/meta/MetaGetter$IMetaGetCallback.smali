.class public interface abstract Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/meta/MetaGetter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IMetaGetCallback"
.end annotation


# virtual methods
.method public abstract onFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V
.end method

.method public abstract onSuccess(Lcom/hiby/music/sdk/MediaInfo;)V
.end method
