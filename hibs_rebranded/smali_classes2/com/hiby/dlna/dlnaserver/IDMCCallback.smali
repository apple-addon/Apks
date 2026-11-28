.class public interface abstract Lcom/hiby/dlna/dlnaserver/IDMCCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/dlna/dlnaserver/IDMCCallback$_Parcel;,
        Lcom/hiby/dlna/dlnaserver/IDMCCallback$Stub;,
        Lcom/hiby/dlna/dlnaserver/IDMCCallback$Default;
    }
.end annotation


# static fields
.field public static final DESCRIPTOR:Ljava/lang/String; = "com.hiby.dlna.dlnaserver.IDMCCallback"


# virtual methods
.method public abstract ContentNotify(Ljava/lang/String;III)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation
.end method

.method public abstract DeviceNotify(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation
.end method

.method public abstract PlayStatusNotify(Ljava/lang/String;Lcom/hiby/dlna/dlnaserver/RenderStatus;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation
.end method
