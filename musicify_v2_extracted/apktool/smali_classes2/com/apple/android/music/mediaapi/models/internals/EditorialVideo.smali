.class public final Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;
.implements Landroid/os/Parcelable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;,
        Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u0003879B-\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bB?\u0008\u0010\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\n\u0010\u0010J\'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0015\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 \u00a2\u0006\u0004\u0008!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0005H\u0007\u00a2\u0006\u0004\u0008#\u0010\u001bJ\u000f\u0010$\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008$\u0010\u001bJ\u001d\u0010(\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0006\u0010\'\u001a\u00020\u000c\u00a2\u0006\u0004\u0008(\u0010)J\r\u0010*\u001a\u00020\u000c\u00a2\u0006\u0004\u0008*\u0010+R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010,\u0012\u0004\u0008/\u00100\u001a\u0004\u0008-\u0010.R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u00101\u001a\u0004\u00082\u0010\u001bR(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u00103\u0012\u0004\u00086\u00100\u001a\u0004\u00084\u00105\u00a8\u0006:"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
        "Ljava/io/Serializable;",
        "Landroid/os/Parcelable;",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "previewFrame",
        "",
        "video",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/VideoFile;",
        "videoFile",
        "<init>",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/util/List;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/util/List;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lek/b;Ldk/e;)V",
        "write$Self",
        "getPreviewFrameImageUrl",
        "()Ljava/lang/String;",
        "getPreviewFrameArtworkBGColor",
        "Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "getPreviewFrameArtworkGradient",
        "()Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "",
        "getPreviewFrameTextGradient",
        "()[Ljava/lang/String;",
        "getVideoAssetUrl",
        "getHlsVideoUrl",
        "Landroid/os/Parcel;",
        "dest",
        "flags",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "getPreviewFrame",
        "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "getPreviewFrame$annotations",
        "()V",
        "Ljava/lang/String;",
        "getVideo",
        "Ljava/util/List;",
        "getVideoFile",
        "()Ljava/util/List;",
        "getVideoFile$annotations",
        "Companion",
        "Flavor",
        "$serializer",
        "SV_MediaApi_release"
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
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private final previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

.field private final video:Ljava/lang/String;

.field private final videoFile:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/VideoFile;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Creator;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Creator;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    new-instance v0, Lfk/e;

    .line 17
    .line 18
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/VideoFile$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/VideoFile$$serializer;

    .line 19
    .line 20
    invoke-direct {v0, v2}, Lfk/e;-><init>(Lbk/c;)V

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x3

    .line 24
    new-array v2, v2, [Lbk/c;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    aput-object v1, v2, v3

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    aput-object v1, v2, v3

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    aput-object v0, v2, v1

    .line 34
    .line 35
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->$childSerializers:[Lbk/c;

    .line 36
    .line 37
    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/util/List;Lfk/k0;)V
    .locals 2

    and-int/lit8 p5, p1, 0x3

    const/4 v0, 0x0

    const/4 v1, 0x3

    if-ne v1, p5, :cond_1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->video:Ljava/lang/String;

    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->videoFile:Ljava/util/List;

    return-void

    :cond_0
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->videoFile:Ljava/util/List;

    return-void

    :cond_1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v1, p0}, LJi/e;->h(IILdk/e;)V

    throw v0
.end method

.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/VideoFile;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->video:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->videoFile:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getPreviewFrame$annotations()V
    .locals 0
    .annotation runtime Lbk/h;
        with = Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getVideoFile$annotations()V
    .locals 0
    .annotation runtime Lbk/h;
    .end annotation

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->video:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->videoFile:Ljava/util/List;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    :goto_0
    const/4 v1, 0x2

    .line 31
    aget-object v0, v0, v1

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->videoFile:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method


# virtual methods
.method public final describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getHlsVideoUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->video:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviewFrameArtworkBGColor()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getPreviewFrameArtworkGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getPreviewFrameImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getPreviewFrameTextGradient()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextGradient()[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getVideo()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->video:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVideoAssetUrl()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->videoFile:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/VideoFile;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/VideoFile;->getAssetUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final getVideoFile()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/VideoFile;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->videoFile:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    .line 1
    const-string v0, "dest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->previewFrame:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->writeToParcel(Landroid/os/Parcel;I)V

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->video:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->videoFile:Ljava/util/List;

    .line 28
    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/VideoFile;

    .line 60
    .line 61
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/VideoFile;->writeToParcel(Landroid/os/Parcel;I)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    return-void
.end method
