.class public Lcom/hiby/dlna/dlnaserver/RenderStatus;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/hiby/dlna/dlnaserver/RenderStatus;",
            ">;"
        }
    .end annotation
.end field

.field public static final STATE_NO_MEDIA_PRESENT:I = -0x1

.field public static final STATE_PAUSE_PLAYBACK:I = 0x2

.field public static final STATE_PLAYING:I = 0x1

.field public static final STATE_STOPPED:I


# instance fields
.field public duration:J

.field public durationString:Ljava/lang/String;

.field public errcode:I

.field public state:I

.field public stateString:Ljava/lang/String;

.field public statusString:Ljava/lang/String;

.field public urlString:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/dlna/dlnaserver/RenderStatus$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/dlna/dlnaserver/RenderStatus$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->urlString:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->stateString:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->statusString:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->durationString:Ljava/lang/String;

    const/4 v0, -0x1

    .line 7
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->state:I

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->errcode:I

    const-wide/16 v0, 0x0

    .line 9
    iput-wide v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->duration:J

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 2

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->urlString:Ljava/lang/String;

    .line 12
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->stateString:Ljava/lang/String;

    .line 13
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->statusString:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->durationString:Ljava/lang/String;

    const/4 v0, -0x1

    .line 15
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->state:I

    const/4 v0, 0x0

    .line 16
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->errcode:I

    const-wide/16 v0, 0x0

    .line 17
    iput-wide v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->duration:J

    .line 18
    invoke-virtual {p0, p1}, Lcom/hiby/dlna/dlnaserver/RenderStatus;->readFromParcel(Landroid/os/Parcel;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;Lcom/hiby/dlna/dlnaserver/RenderStatus$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/RenderStatus;-><init>(Landroid/os/Parcel;)V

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
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->urlString:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->stateString:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->statusString:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->durationString:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->state:I

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->errcode:I

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    iput-wide v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->duration:J

    .line 42
    .line 43
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->urlString:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->stateString:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->statusString:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->durationString:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget p2, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->state:I

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget p2, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->errcode:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 29
    .line 30
    .line 31
    iget-wide v0, p0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->duration:J

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
