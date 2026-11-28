.class public interface abstract Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IBuild"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008`\u0018\u0000 \u00082\u00020\u0001:\u0001\u0008R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0007\u0010\u0005\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\t\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;",
        "",
        "manufacturer",
        "",
        "getManufacturer",
        "()Ljava/lang/String;",
        "model",
        "getModel",
        "Companion",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->Companion:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract getManufacturer()Ljava/lang/String;
.end method

.method public abstract getModel()Ljava/lang/String;
.end method
