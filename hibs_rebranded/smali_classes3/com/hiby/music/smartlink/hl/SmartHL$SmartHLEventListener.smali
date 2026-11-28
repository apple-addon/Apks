.class public interface abstract Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/hl/SmartHL;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "SmartHLEventListener"
.end annotation


# virtual methods
.method public abstract onActionCallBack(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
.end method

.method public abstract onClose(I)I
.end method

.method public abstract onConnectionCallBack(IILcom/hiby/music/smartlink/hl/ExtraArgs;)I
.end method

.method public abstract onNotifyCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
.end method

.method public abstract onOpen(Ljava/lang/String;I)I
.end method

.method public abstract onRead(I[BI)I
.end method

.method public abstract onWrite(I[BI)I
.end method
