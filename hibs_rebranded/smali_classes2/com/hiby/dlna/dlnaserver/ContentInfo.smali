.class public Lcom/hiby/dlna/dlnaserver/ContentInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/hiby/dlna/dlnaserver/ContentInfo;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public childCount:I

.field public id:Ljava/lang/String;

.field public mediaClasString:Ljava/lang/String;

.field public parentId:Ljava/lang/String;

.field public protocalInfo:Ljava/lang/String;

.field public realPath:Ljava/lang/String;

.field public resourceRtspUrl:Ljava/lang/String;

.field public resourceUrl:Ljava/lang/String;

.field public size:J

.field public thumbnailUrl:Ljava/lang/String;

.field public title:Ljava/lang/String;

.field public totalMatches:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/dlna/dlnaserver/ContentInfo$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/dlna/dlnaserver/ContentInfo$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    const/4 v1, -0x1

    .line 5
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->totalMatches:I

    .line 7
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    .line 9
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceUrl:Ljava/lang/String;

    .line 10
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceRtspUrl:Ljava/lang/String;

    .line 11
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    const-wide/16 v1, -0x1

    .line 12
    iput-wide v1, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->size:J

    .line 13
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->mediaClasString:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->realPath:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 3

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    .line 17
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    const/4 v1, -0x1

    .line 18
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    const/4 v1, 0x0

    .line 19
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->totalMatches:I

    .line 20
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    .line 21
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    .line 22
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceUrl:Ljava/lang/String;

    .line 23
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceRtspUrl:Ljava/lang/String;

    .line 24
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    const-wide/16 v1, -0x1

    .line 25
    iput-wide v1, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->size:J

    .line 26
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->mediaClasString:Ljava/lang/String;

    .line 27
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->realPath:Ljava/lang/String;

    .line 28
    invoke-virtual {p0, p1}, Lcom/hiby/dlna/dlnaserver/ContentInfo;->readFromParcel(Landroid/os/Parcel;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;Lcom/hiby/dlna/dlnaserver/ContentInfo$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/ContentInfo;-><init>(Landroid/os/Parcel;)V

    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public readFromParcel(Landroid/os/Parcel;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceUrl:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceRtspUrl:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->mediaClasString:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    iput-wide v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->size:J

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->realPath:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iput p1, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->totalMatches:I

    .line 72
    .line 73
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceUrl:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceRtspUrl:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->mediaClasString:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-wide v0, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->size:J

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->realPath:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget p2, p0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->totalMatches:I

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
