.class public Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private _id:I

.field private musicId:Ljava/lang/String;

.field private url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->musicId:Ljava/lang/String;

    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->url:Ljava/lang/String;

    .line 5
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->_id:I

    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getMusicId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->musicId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public get_id()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->_id:I

    .line 2
    .line 3
    return v0
.end method

.method public setMusicId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->musicId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public set_id(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->_id:I

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->musicId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->url:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->_id:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
