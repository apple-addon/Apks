.class public Lcom/hiby/dlna/dlnaserver/DlnaDevice;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static AVT_TYPEString:Ljava/lang/String; = "urn:schemas-upnp-org:service:AVTransport:1"

.field public static CDS_TYPEString:Ljava/lang/String; = "urn:schemas-upnp-org:service:ContentDirectory:1"

.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/hiby/dlna/dlnaserver/DlnaDevice;",
            ">;"
        }
    .end annotation
.end field

.field public static final DEVICE_OFFLINE:I = 0x0

.field public static final DEVICE_ONLINE:I = 0x1

.field public static DEVICE_TYPE_DMR:I = 0x1

.field public static DEVICE_TYPE_DMRString:Ljava/lang/String; = "urn:schemas-upnp-org:device:MediaRenderer:1"

.field public static DEVICE_TYPE_DMS:I = 0x0

.field public static DEVICE_TYPE_DMSString:Ljava/lang/String; = "urn:schemas-upnp-org:device:MediaServer:1"

.field public static DEVICE_TYPE_UNKNOWN:I = -0x1

.field public static final DEVICE_UPDATED:I = 0x2


# instance fields
.field public bSupportRemoteDesktop:I

.field public baseUrlString:Ljava/lang/String;

.field public nameString:Ljava/lang/String;

.field public stateNow:I

.field public type:I

.field public typeString:Ljava/lang/String;

.field public udnString:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/dlna/dlnaserver/DlnaDevice$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    sget v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_UNKNOWN:I

    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 20
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 21
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 22
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    const/4 v0, 0x0

    .line 23
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 24
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->bSupportRemoteDesktop:I

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    sget v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_UNKNOWN:I

    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 28
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 29
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 30
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    const/4 v0, 0x0

    .line 31
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 32
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->bSupportRemoteDesktop:I

    .line 33
    invoke-virtual {p0, p1}, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->readFromParcel(Landroid/os/Parcel;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;Lcom/hiby/dlna/dlnaserver/DlnaDevice$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/DlnaDevice;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public constructor <init>(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_UNKNOWN:I

    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 9
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->bSupportRemoteDesktop:I

    .line 10
    iget-object v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 11
    iget-object v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 12
    iget-object v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 13
    iget-object v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    .line 14
    iget v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 15
    iget v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 16
    iget p1, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->bSupportRemoteDesktop:I

    iput p1, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->bSupportRemoteDesktop:I

    return-void
.end method


# virtual methods
.method public confirmTypes()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMSString:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMS:I

    .line 12
    .line 13
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 17
    .line 18
    sget-object v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMRString:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMR:I

    .line 27
    .line 28
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public readFromParcel(Landroid/os/Parcel;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    iput p1, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->bSupportRemoteDesktop:I

    .line 42
    .line 43
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget p2, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget p2, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 29
    .line 30
    .line 31
    iget p2, p0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->bSupportRemoteDesktop:I

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
