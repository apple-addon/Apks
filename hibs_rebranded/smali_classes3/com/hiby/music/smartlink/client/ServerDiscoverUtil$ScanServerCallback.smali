.class public interface abstract Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ScanServerCallback"
.end annotation


# virtual methods
.method public abstract onCancel()V
.end method

.method public abstract onDiscover(Lcom/hiby/music/smartlink/source/Address;)V
.end method

.method public abstract onFail(I)V
.end method

.method public abstract onFinish(I)V
.end method

.method public abstract onStart()V
.end method
