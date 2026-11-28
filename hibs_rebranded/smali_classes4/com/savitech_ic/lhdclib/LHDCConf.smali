.class public final Lcom/savitech_ic/lhdclib/LHDCConf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/savitech_ic/lhdclib/LHDCConf;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public BitsPerSample:I

.field public Channels:I

.field public DataRate:I

.field public QualityTable:[B

.field public SampleRate:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCConf$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCConf$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCConf;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0xac44

    .line 13
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    const/16 v0, 0x10

    .line 14
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    const/4 v0, 0x2

    .line 15
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->Channels:I

    const/16 v0, 0x1f4

    .line 16
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->DataRate:I

    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->QualityTable:[B

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0xac44

    .line 2
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    const/16 v0, 0x10

    .line 3
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    const/4 v0, 0x2

    .line 4
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->Channels:I

    const/16 v0, 0x1f4

    .line 5
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->DataRate:I

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->QualityTable:[B

    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    .line 8
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->Channels:I

    .line 10
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->DataRate:I

    .line 11
    invoke-virtual {p1}, Landroid/os/Parcel;->createByteArray()[B

    move-result-object p1

    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->QualityTable:[B

    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    .line 10
    .line 11
    iget v1, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 16
    .line 17
    iget v1, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->Channels:I

    .line 22
    .line 23
    iget v1, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->Channels:I

    .line 24
    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->DataRate:I

    .line 28
    .line 29
    iget v1, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->DataRate:I

    .line 30
    .line 31
    if-ne v0, v1, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->QualityTable:[B

    .line 34
    .line 35
    iget-object p1, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->QualityTable:[B

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_0
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method public getBytesPerSample()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    div-int/lit8 v0, v0, 0x8

    .line 8
    .line 9
    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget p2, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->Channels:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget p2, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->DataRate:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->QualityTable:[B

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByteArray([B)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
