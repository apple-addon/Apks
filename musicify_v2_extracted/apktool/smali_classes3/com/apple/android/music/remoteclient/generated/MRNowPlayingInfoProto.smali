.class public final Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_NowPlayingInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_NowPlayingInfoProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const-string v0, "\n\u0016MRNowPlayingInfo.proto\u001a\u0012MRRepeatMode.proto\u001a\u0013MRShuffleMode.proto\"\u00cf\u0003\n\u0016NowPlayingInfoProtobuf\u0012\r\n\u0005album\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006artist\u0018\u0002 \u0001(\t\u0012\u0010\n\u0008duration\u0018\u0003 \u0001(\u0001\u0012\u0013\n\u000belapsedTime\u0018\u0004 \u0001(\u0001\u0012\u0014\n\u000cplaybackRate\u0018\u0005 \u0001(\u0002\u0012\'\n\nrepeatMode\u0018\u0006 \u0001(\u000e2\u0013.RepeatModeProtobuf\u0012)\n\u000bshuffleMode\u0018\u0007 \u0001(\u000e2\u0014.ShuffleModeProtobuf\u0012\u0011\n\ttimestamp\u0018\u0008 \u0001(\u0001\u0012\r\n\u0005title\u0018\t \u0001(\t\u0012\u0018\n\u0010uniqueIdentifier\u0018\n \u0001(\u0004\u0012\u0017\n\u000fisExplicitTrack\u0018\u000b \u0001(\u0008\u0012\u0012\n\nisMusicApp\u0018\u000c \u0001(\u0008\u0012\u001e\n\u0016radioStationIdentifier\u0018\r \u0001(\u0003\u0012\u0018\n\u0010radioStationHash\u0018\u000e \u0001(\t\u0012\u0018\n\u0010radioStationName\u0018\u000f \u0001(\t\u0012\u0019\n\u0011artworkDataDigest\u0018\u0010 \u0001(\u000c\u0012\u0014\n\u000cisAlwaysLive\u0018\u0011 \u0001(\u0008\u0012\u0017\n\u000fisAdvertisement\u0018\u0012 \u0001(\u0008BI\n.com.apple.android.music.remoteclient.generatedB\u0015MRNowPlayingInfoProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRepeatModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRShuffleModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    filled-new-array {v1, v2}, [Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->internal_static_NowPlayingInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 41
    .line 42
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 43
    .line 44
    const-string v18, "IsAlwaysLive"

    .line 45
    .line 46
    const-string v19, "IsAdvertisement"

    .line 47
    .line 48
    const-string v2, "Album"

    .line 49
    .line 50
    const-string v3, "Artist"

    .line 51
    .line 52
    const-string v4, "Duration"

    .line 53
    .line 54
    const-string v5, "ElapsedTime"

    .line 55
    .line 56
    const-string v6, "PlaybackRate"

    .line 57
    .line 58
    const-string v7, "RepeatMode"

    .line 59
    .line 60
    const-string v8, "ShuffleMode"

    .line 61
    .line 62
    const-string v9, "Timestamp"

    .line 63
    .line 64
    const-string v10, "Title"

    .line 65
    .line 66
    const-string v11, "UniqueIdentifier"

    .line 67
    .line 68
    const-string v12, "IsExplicitTrack"

    .line 69
    .line 70
    const-string v13, "IsMusicApp"

    .line 71
    .line 72
    const-string v14, "RadioStationIdentifier"

    .line 73
    .line 74
    const-string v15, "RadioStationHash"

    .line 75
    .line 76
    const-string v16, "RadioStationName"

    .line 77
    .line 78
    const-string v17, "ArtworkDataDigest"

    .line 79
    .line 80
    filled-new-array/range {v2 .. v19}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->internal_static_NowPlayingInfoProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 88
    .line 89
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRepeatModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRShuffleModeProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getDescriptor()Lcom/google/protobuf/q$h;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
