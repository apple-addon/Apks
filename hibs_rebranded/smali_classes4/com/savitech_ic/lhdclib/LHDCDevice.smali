.class public final Lcom/savitech_ic/lhdclib/LHDCDevice;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/savitech_ic/lhdclib/LHDCDevice;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field protected FWVer:Ljava/lang/String;

.field protected Manufacturer:Ljava/lang/String;

.field protected ModelName:Ljava/lang/String;

.field protected VendorSpecific:Ljava/lang/String;

.field protected final btdev:Landroid/bluetooth/BluetoothDevice;

.field protected deviceName:Ljava/lang/String;

.field private final id:Landroid/os/ParcelUuid;

.field protected maxBitRate:I

.field protected protocolString:Ljava/lang/String;

.field protected sessionConnected:Z

.field protected svcMessenger:Landroid/os/Messenger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCDevice$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCDevice$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCDevice;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/bluetooth/BluetoothDevice;)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x13
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->deviceName:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->FWVer:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->Manufacturer:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->ModelName:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->VendorSpecific:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->protocolString:Ljava/lang/String;

    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->sessionConnected:Z

    .line 9
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->svcMessenger:Landroid/os/Messenger;

    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->maxBitRate:I

    .line 11
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->btdev:Landroid/bluetooth/BluetoothDevice;

    .line 12
    new-instance v0, Landroid/os/ParcelUuid;

    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object p1

    invoke-static {p1}, Ljava/util/UUID;->nameUUIDFromBytes([B)Ljava/util/UUID;

    move-result-object p1

    invoke-direct {v0, p1}, Landroid/os/ParcelUuid;-><init>(Ljava/util/UUID;)V

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->id:Landroid/os/ParcelUuid;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 2

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->deviceName:Ljava/lang/String;

    .line 15
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->FWVer:Ljava/lang/String;

    .line 16
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->Manufacturer:Ljava/lang/String;

    .line 17
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->ModelName:Ljava/lang/String;

    .line 18
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->VendorSpecific:Ljava/lang/String;

    .line 19
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->protocolString:Ljava/lang/String;

    const/4 v1, 0x0

    .line 20
    iput-boolean v1, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->sessionConnected:Z

    .line 21
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->svcMessenger:Landroid/os/Messenger;

    const/4 v0, -0x1

    .line 22
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->maxBitRate:I

    .line 23
    const-class v0, Landroid/os/ParcelUuid;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/os/ParcelUuid;

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->id:Landroid/os/ParcelUuid;

    .line 24
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->deviceName:Ljava/lang/String;

    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->FWVer:Ljava/lang/String;

    .line 26
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->Manufacturer:Ljava/lang/String;

    .line 27
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->ModelName:Ljava/lang/String;

    .line 28
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->VendorSpecific:Ljava/lang/String;

    .line 29
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->protocolString:Ljava/lang/String;

    .line 30
    const-class v0, Landroid/bluetooth/BluetoothDevice;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothDevice;

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->btdev:Landroid/bluetooth/BluetoothDevice;

    .line 31
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    iput-boolean v1, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->sessionConnected:Z

    .line 32
    const-class v0, Landroid/os/Messenger;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/os/Messenger;

    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->svcMessenger:Landroid/os/Messenger;

    .line 33
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    iput p1, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->maxBitRate:I

    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->id:Landroid/os/ParcelUuid;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/os/ParcelUuid;->getUuid()Ljava/util/UUID;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object p1, p1, Lcom/savitech_ic/lhdclib/LHDCDevice;->id:Landroid/os/ParcelUuid;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/os/ParcelUuid;->getUuid()Ljava/util/UUID;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Ljava/util/UUID;->compareTo(Ljava/util/UUID;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public getBTAddr()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->btdev:Landroid/bluetooth/BluetoothDevice;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getDeviceName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->deviceName:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->btdev:Landroid/bluetooth/BluetoothDevice;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    return-object v0
.end method

.method public getFWVer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->FWVer:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getManufacturer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->Manufacturer:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaxBitRate()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->maxBitRate:I

    .line 2
    .line 3
    return v0
.end method

.method public getModelName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->ModelName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProtocolString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->protocolString:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVendorSpecific()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->VendorSpecific:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isSessionOpened()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->sessionConnected:Z

    .line 2
    .line 3
    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->id:Landroid/os/ParcelUuid;

    .line 2
    .line 3
    invoke-virtual {p1, v0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->deviceName:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->FWVer:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->Manufacturer:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->ModelName:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->VendorSpecific:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->protocolString:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->btdev:Landroid/bluetooth/BluetoothDevice;

    .line 37
    .line 38
    invoke-virtual {p1, v0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 39
    .line 40
    .line 41
    iget-boolean v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->sessionConnected:Z

    .line 42
    .line 43
    int-to-byte v0, v0

    .line 44
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->svcMessenger:Landroid/os/Messenger;

    .line 48
    .line 49
    invoke-virtual {p1, v0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 50
    .line 51
    .line 52
    iget p2, p0, Lcom/savitech_ic/lhdclib/LHDCDevice;->maxBitRate:I

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
