.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$$serializer;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$Companion;
    }
.end annotation

.annotation runtime Lgk/q;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u001f\u0008\u0087\u0008\u0018\u0000 W2\u00020\u0001:\u0002XWB\u009f\u0001\u0012\u0010\u0008\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014B\u009d\u0001\u0008\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008\u0013\u0010\u0019J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010!J\u0012\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010!J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010!J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010!J\u0010\u0010+\u001a\u00020\u0011H\u00c6\u0003\u00a2\u0006\u0004\u0008+\u0010,J\u00aa\u0001\u0010-\u001a\u00020\u00002\u0010\u0008\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011H\u00c6\u0001\u00a2\u0006\u0004\u0008-\u0010.J\u0010\u0010/\u001a\u00020\u0003H\u00d6\u0001\u00a2\u0006\u0004\u0008/\u0010!J\u0010\u00100\u001a\u00020\u0015H\u00d6\u0001\u00a2\u0006\u0004\u00080\u00101J\u001a\u00103\u001a\u00020\n2\u0008\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u00083\u00104J\'\u0010=\u001a\u00020:2\u0006\u00105\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0001\u00a2\u0006\u0004\u0008;\u0010<R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010>\u001a\u0004\u0008?\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010>\u001a\u0004\u0008@\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010A\u0012\u0004\u0008C\u0010D\u001a\u0004\u0008B\u0010!R\"\u0010\u0008\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010A\u0012\u0004\u0008F\u0010D\u001a\u0004\u0008E\u0010!R\"\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u0010A\u0012\u0004\u0008H\u0010D\u001a\u0004\u0008G\u0010!R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010I\u0012\u0004\u0008J\u0010D\u001a\u0004\u0008\u000b\u0010%R\"\u0010\u000c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010A\u0012\u0004\u0008L\u0010D\u001a\u0004\u0008K\u0010!R\"\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\r\u0010A\u0012\u0004\u0008N\u0010D\u001a\u0004\u0008M\u0010!R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010A\u0012\u0004\u0008P\u0010D\u001a\u0004\u0008O\u0010!R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010A\u0012\u0004\u0008R\u0010D\u001a\u0004\u0008Q\u0010!R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010A\u0012\u0004\u0008T\u0010D\u001a\u0004\u0008S\u0010!R\u0017\u0010\u0012\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010U\u001a\u0004\u0008V\u0010,\u00a8\u0006Y"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
        "",
        "",
        "",
        "audioTraits",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
        "assets",
        "hlsKeyCertUrl",
        "hlsKeyServerUrl",
        "hlsPlaylistUrl",
        "",
        "isItunesStream",
        "keyServerProtocolType",
        "keySeverProtocolType",
        "mpHlsKeyCertUrl",
        "mpHlsKeyServerUrl",
        "mpHlsPlaylistUrl",
        "",
        "songId",
        "<init>",
        "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLfk/k0;)V",
        "flavor",
        "assetForFlavor",
        "(Ljava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
        "component1",
        "()Ljava/util/List;",
        "component2",
        "component3",
        "()Ljava/lang/String;",
        "component4",
        "component5",
        "component6",
        "()Ljava/lang/Boolean;",
        "component7",
        "component8",
        "component9",
        "component10",
        "component11",
        "component12",
        "()J",
        "copy",
        "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
        "toString",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaPlayback_fuseRelease",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/util/List;",
        "getAudioTraits",
        "getAssets",
        "Ljava/lang/String;",
        "getHlsKeyCertUrl",
        "getHlsKeyCertUrl$annotations",
        "()V",
        "getHlsKeyServerUrl",
        "getHlsKeyServerUrl$annotations",
        "getHlsPlaylistUrl",
        "getHlsPlaylistUrl$annotations",
        "Ljava/lang/Boolean;",
        "isItunesStream$annotations",
        "getKeyServerProtocolType",
        "getKeyServerProtocolType$annotations",
        "getKeySeverProtocolType",
        "getKeySeverProtocolType$annotations",
        "getMpHlsKeyCertUrl",
        "getMpHlsKeyCertUrl$annotations",
        "getMpHlsKeyServerUrl",
        "getMpHlsKeyServerUrl$annotations",
        "getMpHlsPlaylistUrl",
        "getMpHlsPlaylistUrl$annotations",
        "J",
        "getSongId",
        "Companion",
        "$serializer",
        "SV_MediaPlayback_fuseRelease"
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

.field public static final Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$Companion;


# instance fields
.field private final assets:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
            ">;"
        }
    .end annotation
.end field

.field private final audioTraits:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final hlsKeyCertUrl:Ljava/lang/String;

.field private final hlsKeyServerUrl:Ljava/lang/String;

.field private final hlsPlaylistUrl:Ljava/lang/String;

.field private final isItunesStream:Ljava/lang/Boolean;

.field private final keyServerProtocolType:Ljava/lang/String;

.field private final keySeverProtocolType:Ljava/lang/String;

.field private final mpHlsKeyCertUrl:Ljava/lang/String;

.field private final mpHlsKeyServerUrl:Ljava/lang/String;

.field private final mpHlsPlaylistUrl:Ljava/lang/String;

.field private final songId:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/e;

    .line 10
    .line 11
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    .line 12
    .line 13
    invoke-direct {v0, v2}, Lfk/e;-><init>(Lbk/c;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lfk/e;

    .line 17
    .line 18
    sget-object v3, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;

    .line 19
    .line 20
    invoke-direct {v2, v3}, Lfk/e;-><init>(Lbk/c;)V

    .line 21
    .line 22
    .line 23
    const/16 v3, 0xc

    .line 24
    .line 25
    new-array v3, v3, [Lbk/c;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    aput-object v0, v3, v4

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    aput-object v2, v3, v0

    .line 32
    .line 33
    const/4 v0, 0x2

    .line 34
    aput-object v1, v3, v0

    .line 35
    .line 36
    const/4 v0, 0x3

    .line 37
    aput-object v1, v3, v0

    .line 38
    .line 39
    const/4 v0, 0x4

    .line 40
    aput-object v1, v3, v0

    .line 41
    .line 42
    const/4 v0, 0x5

    .line 43
    aput-object v1, v3, v0

    .line 44
    .line 45
    const/4 v0, 0x6

    .line 46
    aput-object v1, v3, v0

    .line 47
    .line 48
    const/4 v0, 0x7

    .line 49
    aput-object v1, v3, v0

    .line 50
    .line 51
    const/16 v0, 0x8

    .line 52
    .line 53
    aput-object v1, v3, v0

    .line 54
    .line 55
    const/16 v0, 0x9

    .line 56
    .line 57
    aput-object v1, v3, v0

    .line 58
    .line 59
    const/16 v0, 0xa

    .line 60
    .line 61
    aput-object v1, v3, v0

    .line 62
    .line 63
    const/16 v0, 0xb

    .line 64
    .line 65
    aput-object v1, v3, v0

    .line 66
    .line 67
    sput-object v3, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->$childSerializers:[Lbk/c;

    .line 68
    .line 69
    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLfk/k0;)V
    .locals 3

    and-int/lit16 v0, p1, 0x800

    const/4 v1, 0x0

    const/16 v2, 0x800

    if-ne v2, v0, :cond_b

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    sget-object v2, Lbi/x;->a:Lbi/x;

    if-nez v0, :cond_0

    iput-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    :goto_9
    and-int/lit16 p1, p1, 0x400

    if-nez p1, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    :goto_a
    move-wide/from16 p1, p13

    goto :goto_b

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    goto :goto_a

    :goto_b
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    return-void

    :cond_b
    sget-object p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$$serializer;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v2, p0}, LJi/e;->h(IILdk/e;)V

    throw v1
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 7
    iput-object p5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 8
    iput-object p6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 9
    iput-object p7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 10
    iput-object p8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 11
    iput-object p9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 12
    iput-object p10, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 13
    iput-object p11, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 14
    iput-wide p12, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/g;)V
    .locals 17

    move/from16 v0, p14

    and-int/lit8 v1, v0, 0x1

    .line 15
    sget-object v2, Lbi/x;->a:Lbi/x;

    if-eqz v1, :cond_0

    move-object v4, v2

    goto :goto_0

    :cond_0
    move-object/from16 v4, p1

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    move-object v5, v2

    goto :goto_1

    :cond_1
    move-object/from16 v5, p2

    :goto_1
    and-int/lit8 v1, v0, 0x4

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    move-object v6, v2

    goto :goto_2

    :cond_2
    move-object/from16 v6, p3

    :goto_2
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_3

    move-object v7, v2

    goto :goto_3

    :cond_3
    move-object/from16 v7, p4

    :goto_3
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_4

    move-object v8, v2

    goto :goto_4

    :cond_4
    move-object/from16 v8, p5

    :goto_4
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_5

    move-object v9, v2

    goto :goto_5

    :cond_5
    move-object/from16 v9, p6

    :goto_5
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_6

    move-object v10, v2

    goto :goto_6

    :cond_6
    move-object/from16 v10, p7

    :goto_6
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_7

    move-object v11, v2

    goto :goto_7

    :cond_7
    move-object/from16 v11, p8

    :goto_7
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_8

    move-object v12, v2

    goto :goto_8

    :cond_8
    move-object/from16 v12, p9

    :goto_8
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_9

    move-object v13, v2

    goto :goto_9

    :cond_9
    move-object/from16 v13, p10

    :goto_9
    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_a

    move-object v14, v2

    :goto_a
    move-object/from16 v3, p0

    move-wide/from16 v15, p12

    goto :goto_b

    :cond_a
    move-object/from16 v14, p11

    goto :goto_a

    :goto_b
    invoke-direct/range {v3 .. v16}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;-><init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;
    .locals 14

    .line 1
    move/from16 v0, p14

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v1, p1

    .line 11
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move-object/from16 v2, p2

    .line 19
    .line 20
    :goto_1
    and-int/lit8 v3, v0, 0x4

    .line 21
    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_2
    move-object/from16 v3, p3

    .line 28
    .line 29
    :goto_2
    and-int/lit8 v4, v0, 0x8

    .line 30
    .line 31
    if-eqz v4, :cond_3

    .line 32
    .line 33
    iget-object v4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 34
    .line 35
    goto :goto_3

    .line 36
    :cond_3
    move-object/from16 v4, p4

    .line 37
    .line 38
    :goto_3
    and-int/lit8 v5, v0, 0x10

    .line 39
    .line 40
    if-eqz v5, :cond_4

    .line 41
    .line 42
    iget-object v5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 43
    .line 44
    goto :goto_4

    .line 45
    :cond_4
    move-object/from16 v5, p5

    .line 46
    .line 47
    :goto_4
    and-int/lit8 v6, v0, 0x20

    .line 48
    .line 49
    if-eqz v6, :cond_5

    .line 50
    .line 51
    iget-object v6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 52
    .line 53
    goto :goto_5

    .line 54
    :cond_5
    move-object/from16 v6, p6

    .line 55
    .line 56
    :goto_5
    and-int/lit8 v7, v0, 0x40

    .line 57
    .line 58
    if-eqz v7, :cond_6

    .line 59
    .line 60
    iget-object v7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 61
    .line 62
    goto :goto_6

    .line 63
    :cond_6
    move-object/from16 v7, p7

    .line 64
    .line 65
    :goto_6
    and-int/lit16 v8, v0, 0x80

    .line 66
    .line 67
    if-eqz v8, :cond_7

    .line 68
    .line 69
    iget-object v8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 70
    .line 71
    goto :goto_7

    .line 72
    :cond_7
    move-object/from16 v8, p8

    .line 73
    .line 74
    :goto_7
    and-int/lit16 v9, v0, 0x100

    .line 75
    .line 76
    if-eqz v9, :cond_8

    .line 77
    .line 78
    iget-object v9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 79
    .line 80
    goto :goto_8

    .line 81
    :cond_8
    move-object/from16 v9, p9

    .line 82
    .line 83
    :goto_8
    and-int/lit16 v10, v0, 0x200

    .line 84
    .line 85
    if-eqz v10, :cond_9

    .line 86
    .line 87
    iget-object v10, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 88
    .line 89
    goto :goto_9

    .line 90
    :cond_9
    move-object/from16 v10, p10

    .line 91
    .line 92
    :goto_9
    and-int/lit16 v11, v0, 0x400

    .line 93
    .line 94
    if-eqz v11, :cond_a

    .line 95
    .line 96
    iget-object v11, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 97
    .line 98
    goto :goto_a

    .line 99
    :cond_a
    move-object/from16 v11, p11

    .line 100
    .line 101
    :goto_a
    and-int/lit16 v0, v0, 0x800

    .line 102
    .line 103
    if-eqz v0, :cond_b

    .line 104
    .line 105
    iget-wide v12, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    .line 106
    .line 107
    move-wide/from16 p13, v12

    .line 108
    .line 109
    :goto_b
    move-object p1, p0

    .line 110
    move-object/from16 p2, v1

    .line 111
    .line 112
    move-object/from16 p3, v2

    .line 113
    .line 114
    move-object/from16 p4, v3

    .line 115
    .line 116
    move-object/from16 p5, v4

    .line 117
    .line 118
    move-object/from16 p6, v5

    .line 119
    .line 120
    move-object/from16 p7, v6

    .line 121
    .line 122
    move-object/from16 p8, v7

    .line 123
    .line 124
    move-object/from16 p9, v8

    .line 125
    .line 126
    move-object/from16 p10, v9

    .line 127
    .line 128
    move-object/from16 p11, v10

    .line 129
    .line 130
    move-object/from16 p12, v11

    .line 131
    .line 132
    goto :goto_c

    .line 133
    :cond_b
    move-wide/from16 p13, p12

    .line 134
    .line 135
    goto :goto_b

    .line 136
    :goto_c
    invoke-virtual/range {p1 .. p14}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->copy(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0
.end method

.method public static synthetic getHlsKeyCertUrl$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getHlsKeyServerUrl$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getHlsPlaylistUrl$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getKeyServerProtocolType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getKeySeverProtocolType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMpHlsKeyCertUrl$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMpHlsKeyServerUrl$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMpHlsPlaylistUrl$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isItunesStream$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaPlayback_fuseRelease(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;Lek/b;Ldk/e;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    :goto_0
    const/4 v1, 0x0

    .line 21
    aget-object v3, v0, v1

    .line 22
    .line 23
    iget-object v4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p1, p2, v1, v3, v4}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 36
    .line 37
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_3

    .line 42
    .line 43
    :goto_1
    const/4 v1, 0x1

    .line 44
    aget-object v0, v0, v1

    .line 45
    .line 46
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz v0, :cond_5

    .line 61
    .line 62
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 65
    .line 66
    const/4 v2, 0x2

    .line 67
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v0, :cond_7

    .line 80
    .line 81
    :goto_3
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 82
    .line 83
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 84
    .line 85
    const/4 v2, 0x3

    .line 86
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_8

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v0, :cond_9

    .line 99
    .line 100
    :goto_4
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 103
    .line 104
    const/4 v2, 0x4

    .line 105
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_a

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 116
    .line 117
    if-eqz v0, :cond_b

    .line 118
    .line 119
    :goto_5
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 120
    .line 121
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 122
    .line 123
    const/4 v2, 0x5

    .line 124
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_c

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 135
    .line 136
    if-eqz v0, :cond_d

    .line 137
    .line 138
    :goto_6
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 139
    .line 140
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 141
    .line 142
    const/4 v2, 0x6

    .line 143
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_e

    .line 151
    .line 152
    goto :goto_7

    .line 153
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 154
    .line 155
    if-eqz v0, :cond_f

    .line 156
    .line 157
    :goto_7
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 158
    .line 159
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 160
    .line 161
    const/4 v2, 0x7

    .line 162
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_10

    .line 170
    .line 171
    goto :goto_8

    .line 172
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 173
    .line 174
    if-eqz v0, :cond_11

    .line 175
    .line 176
    :goto_8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 177
    .line 178
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 179
    .line 180
    const/16 v2, 0x8

    .line 181
    .line 182
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_12

    .line 190
    .line 191
    goto :goto_9

    .line 192
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 193
    .line 194
    if-eqz v0, :cond_13

    .line 195
    .line 196
    :goto_9
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 197
    .line 198
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 199
    .line 200
    const/16 v2, 0x9

    .line 201
    .line 202
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_14

    .line 210
    .line 211
    goto :goto_a

    .line 212
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 213
    .line 214
    if-eqz v0, :cond_15

    .line 215
    .line 216
    :goto_a
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 217
    .line 218
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 219
    .line 220
    const/16 v2, 0xa

    .line 221
    .line 222
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    :cond_15
    const/16 v0, 0xb

    .line 226
    .line 227
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    .line 228
    .line 229
    invoke-interface {p1, p2, v0, v1, v2}, Lek/b;->S(Ldk/e;IJ)V

    .line 230
    .line 231
    .line 232
    return-void
.end method


# virtual methods
.method public final assetForFlavor(Ljava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;
    .locals 3

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    move-object v2, v1

    .line 28
    check-cast v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFlavor()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    move-object v0, v1

    .line 41
    :cond_1
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    .line 42
    .line 43
    :cond_2
    return-object v0
.end method

.method public final component1()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component11()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component12()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component2()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component8()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component9()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p13}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;-><init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 69
    .line 70
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    return v2

    .line 79
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_8

    .line 88
    .line 89
    return v2

    .line 90
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_9

    .line 99
    .line 100
    return v2

    .line 101
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_a

    .line 110
    .line 111
    return v2

    .line 112
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 113
    .line 114
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_b

    .line 121
    .line 122
    return v2

    .line 123
    :cond_b
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_c

    .line 132
    .line 133
    return v2

    .line 134
    :cond_c
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    .line 135
    .line 136
    iget-wide p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    .line 137
    .line 138
    cmp-long p0, v3, p0

    .line 139
    .line 140
    if-eqz p0, :cond_d

    .line 141
    .line 142
    return v2

    .line 143
    :cond_d
    return v0
.end method

.method public final getAssets()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAudioTraits()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHlsKeyCertUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHlsKeyServerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHlsPlaylistUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyServerProtocolType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeySeverProtocolType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMpHlsKeyCertUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMpHlsKeyServerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMpHlsPlaylistUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSongId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_1
    add-int/2addr v0, v2

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    move v2, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :goto_2
    add-int/2addr v0, v2

    .line 38
    mul-int/lit8 v0, v0, 0x1f

    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    move v2, v1

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    :goto_3
    add-int/2addr v0, v2

    .line 51
    mul-int/lit8 v0, v0, 0x1f

    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 54
    .line 55
    if-nez v2, :cond_4

    .line 56
    .line 57
    move v2, v1

    .line 58
    goto :goto_4

    .line 59
    :cond_4
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    :goto_4
    add-int/2addr v0, v2

    .line 64
    mul-int/lit8 v0, v0, 0x1f

    .line 65
    .line 66
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 67
    .line 68
    if-nez v2, :cond_5

    .line 69
    .line 70
    move v2, v1

    .line 71
    goto :goto_5

    .line 72
    :cond_5
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    :goto_5
    add-int/2addr v0, v2

    .line 77
    mul-int/lit8 v0, v0, 0x1f

    .line 78
    .line 79
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 80
    .line 81
    if-nez v2, :cond_6

    .line 82
    .line 83
    move v2, v1

    .line 84
    goto :goto_6

    .line 85
    :cond_6
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    :goto_6
    add-int/2addr v0, v2

    .line 90
    mul-int/lit8 v0, v0, 0x1f

    .line 91
    .line 92
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 93
    .line 94
    if-nez v2, :cond_7

    .line 95
    .line 96
    move v2, v1

    .line 97
    goto :goto_7

    .line 98
    :cond_7
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    :goto_7
    add-int/2addr v0, v2

    .line 103
    mul-int/lit8 v0, v0, 0x1f

    .line 104
    .line 105
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 106
    .line 107
    if-nez v2, :cond_8

    .line 108
    .line 109
    move v2, v1

    .line 110
    goto :goto_8

    .line 111
    :cond_8
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    :goto_8
    add-int/2addr v0, v2

    .line 116
    mul-int/lit8 v0, v0, 0x1f

    .line 117
    .line 118
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 119
    .line 120
    if-nez v2, :cond_9

    .line 121
    .line 122
    move v2, v1

    .line 123
    goto :goto_9

    .line 124
    :cond_9
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    :goto_9
    add-int/2addr v0, v2

    .line 129
    mul-int/lit8 v0, v0, 0x1f

    .line 130
    .line 131
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 132
    .line 133
    if-nez v2, :cond_a

    .line 134
    .line 135
    goto :goto_a

    .line 136
    :cond_a
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    :goto_a
    add-int/2addr v0, v1

    .line 141
    mul-int/lit8 v0, v0, 0x1f

    .line 142
    .line 143
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    .line 144
    .line 145
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    add-int/2addr p0, v0

    .line 150
    return p0
.end method

.method public final isItunesStream()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->audioTraits:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assets:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyCertUrl:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsKeyServerUrl:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->hlsPlaylistUrl:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->isItunesStream:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keyServerProtocolType:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->keySeverProtocolType:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyCertUrl:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsKeyServerUrl:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->mpHlsPlaylistUrl:Ljava/lang/String;

    .line 22
    .line 23
    iget-wide v11, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->songId:J

    .line 24
    .line 25
    new-instance p0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v13, "PlaybackItem(audioTraits="

    .line 28
    .line 29
    invoke-direct {p0, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", assets="

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, ", hlsKeyCertUrl="

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, ", hlsKeyServerUrl="

    .line 49
    .line 50
    const-string v1, ", hlsPlaylistUrl="

    .line 51
    .line 52
    invoke-static {p0, v2, v0, v3, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v0, ", isItunesStream="

    .line 59
    .line 60
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v0, ", keyServerProtocolType="

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v0, ", keySeverProtocolType="

    .line 72
    .line 73
    const-string v1, ", mpHlsKeyCertUrl="

    .line 74
    .line 75
    invoke-static {p0, v6, v0, v7, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v0, ", mpHlsKeyServerUrl="

    .line 79
    .line 80
    const-string v1, ", mpHlsPlaylistUrl="

    .line 81
    .line 82
    invoke-static {p0, v8, v0, v9, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v0, ", songId="

    .line 89
    .line 90
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v0, ")"

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0
.end method
