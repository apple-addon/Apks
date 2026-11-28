.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;
    }
.end annotation

.annotation runtime Lgk/q;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u001e\u0008\u0087\u0008\u0018\u0000 S2\u00020\u0001:\u0002STB\u0083\u0001\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0010\u0008\u0002\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\u0013\u0010\u0014B\u0083\u0001\u0008\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u000e\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0004\u0008!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010&J\u0012\u0010\'\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0004\u0008\'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010&J\u008c\u0001\u0010*\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00082\u0010\u0008\u0002\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u00c6\u0001\u00a2\u0006\u0004\u0008*\u0010+J\u0010\u0010,\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008,\u0010\u001aJ\u0010\u0010-\u001a\u00020\u000eH\u00d6\u0001\u00a2\u0006\u0004\u0008-\u0010.J\u001a\u00100\u001a\u00020\u00082\u0008\u0010/\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u00080\u00101J\'\u0010:\u001a\u0002072\u0006\u00102\u001a\u00020\u00002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0001\u00a2\u0006\u0004\u00088\u00109R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010;\u0012\u0004\u0008=\u0010>\u001a\u0004\u0008<\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010;\u001a\u0004\u0008?\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010@\u001a\u0004\u0008A\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010;\u001a\u0004\u0008B\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010C\u001a\u0004\u0008D\u0010 R(\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010E\u0012\u0004\u0008G\u0010>\u001a\u0004\u0008F\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010H\u001a\u0004\u0008I\u0010$R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010J\u001a\u0004\u0008K\u0010&R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010L\u0012\u0004\u0008N\u0010>\u001a\u0004\u0008M\u0010(R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010J\u001a\u0004\u0008O\u0010&R\u0011\u0010R\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010Q\u00a8\u0006U"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "",
        "",
        "keyBag",
        "subKeyBag",
        "",
        "leaseDurationInSeconds",
        "ckc",
        "",
        "offlineSlotAvailable",
        "",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
        "playbackItemList",
        "status",
        "",
        "failureType",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;",
        "error",
        "httpStatusCode",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;Lfk/k0;)V",
        "component1",
        "()Ljava/lang/String;",
        "component2",
        "component3",
        "()D",
        "component4",
        "component5",
        "()Ljava/lang/Boolean;",
        "component6",
        "()Ljava/util/List;",
        "component7",
        "()Ljava/lang/Double;",
        "component8",
        "()Ljava/lang/Integer;",
        "component9",
        "()Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;",
        "component10",
        "copy",
        "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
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
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getKeyBag",
        "getKeyBag$annotations",
        "()V",
        "getSubKeyBag",
        "D",
        "getLeaseDurationInSeconds",
        "getCkc",
        "Ljava/lang/Boolean;",
        "getOfflineSlotAvailable",
        "Ljava/util/List;",
        "getPlaybackItemList",
        "getPlaybackItemList$annotations",
        "Ljava/lang/Double;",
        "getStatus",
        "Ljava/lang/Integer;",
        "getFailureType",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;",
        "getError",
        "getError$annotations",
        "getHttpStatusCode",
        "getDidEndLease",
        "()Z",
        "didEndLease",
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

.field public static final Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;

.field public static final LEASE_ERROR_ABUSE:I = 0xbf6

.field public static final LEASE_ERROR_AGE_VERIFICATION_REQUIRED:I = 0xeba

.field public static final LEASE_ERROR_CONNECTION_ERROR:I = -0x1

.field public static final LEASE_ERROR_EXPIRED_LICENSE_TOKEN:I = 0x7d2

.field public static final LEASE_ERROR_EXPIRED_TOKEN:I = 0x7f2

.field public static final LEASE_ERROR_FAIRPLAY_IMPORT_ERROR:I = -0x3

.field public static final LEASE_ERROR_NO_LEASE:I = 0xbf4

.field public static final LEASE_ERROR_RESPONSE_ERROR:I = -0x2

.field public static final LEASE_ERROR_SLOT:I = 0xbf3

.field private static final LEASE_ERROR_SLOT_LIMIT:I = 0xc0c

.field public static final LEASE_ERROR_SUBSCRIPTION_EXPIRED:I = 0xbf7

.field public static final UNKNOWN_ERROR:I


# instance fields
.field private final ckc:Ljava/lang/String;

.field private final error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

.field private final failureType:Ljava/lang/Integer;

.field private final httpStatusCode:Ljava/lang/Integer;

.field private final keyBag:Ljava/lang/String;

.field private final leaseDurationInSeconds:D

.field private final offlineSlotAvailable:Ljava/lang/Boolean;

.field private final playbackItemList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
            ">;"
        }
    .end annotation
.end field

.field private final status:Ljava/lang/Double;

.field private final subKeyBag:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v1, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;

    .line 9
    .line 10
    new-instance v1, Lfk/e;

    .line 11
    .line 12
    sget-object v3, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$$serializer;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$$serializer;

    .line 13
    .line 14
    invoke-direct {v1, v3}, Lfk/e;-><init>(Lbk/c;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lbk/a;

    .line 18
    .line 19
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 20
    .line 21
    const-class v5, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 22
    .line 23
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    new-array v5, v0, [Lbk/c;

    .line 28
    .line 29
    invoke-direct {v3, v4, v5}, Lbk/a;-><init>(Lvi/d;[Lbk/c;)V

    .line 30
    .line 31
    .line 32
    const/16 v4, 0xa

    .line 33
    .line 34
    new-array v4, v4, [Lbk/c;

    .line 35
    .line 36
    aput-object v2, v4, v0

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    aput-object v2, v4, v0

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    aput-object v2, v4, v0

    .line 43
    .line 44
    const/4 v0, 0x3

    .line 45
    aput-object v2, v4, v0

    .line 46
    .line 47
    const/4 v0, 0x4

    .line 48
    aput-object v2, v4, v0

    .line 49
    .line 50
    const/4 v0, 0x5

    .line 51
    aput-object v1, v4, v0

    .line 52
    .line 53
    const/4 v0, 0x6

    .line 54
    aput-object v2, v4, v0

    .line 55
    .line 56
    const/4 v0, 0x7

    .line 57
    aput-object v2, v4, v0

    .line 58
    .line 59
    const/16 v0, 0x8

    .line 60
    .line 61
    aput-object v3, v4, v0

    .line 62
    .line 63
    const/16 v0, 0x9

    .line 64
    .line 65
    aput-object v2, v4, v0

    .line 66
    .line 67
    sput-object v4, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->$childSerializers:[Lbk/c;

    .line 68
    .line 69
    return-void
.end method

.method public constructor <init>()V
    .locals 14

    .line 1
    const/16 v12, 0x3ff

    const/4 v13, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v13}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;-><init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p13, p1, 0x1

    const/4 v0, 0x0

    if-nez p13, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    const-wide p2, 0x4082c00000000000L    # 600.0

    iput-wide p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    goto :goto_2

    :cond_2
    iput-wide p4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    goto :goto_4

    :cond_4
    iput-object p7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    .line 3
    sget-object p2, Lbi/x;->a:Lbi/x;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    goto :goto_5

    :cond_5
    iput-object p8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    const-wide/16 p2, 0x0

    .line 5
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    goto :goto_6

    :cond_6
    iput-object p9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    goto :goto_7

    :cond_7
    iput-object p10, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    goto :goto_8

    :cond_8
    iput-object p11, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    :goto_8
    and-int/lit16 p1, p1, 0x200

    if-nez p1, :cond_9

    const/4 p1, -0x1

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    return-void

    :cond_9
    iput-object p12, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "D",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
            ">;",
            "Ljava/lang/Double;",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;",
            "Ljava/lang/Integer;",
            ")V"
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    .line 11
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    .line 12
    iput-wide p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 13
    iput-object p5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 14
    iput-object p6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 15
    iput-object p7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 16
    iput-object p8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 17
    iput-object p9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 18
    iput-object p10, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 19
    iput-object p11, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V
    .locals 10

    move/from16 v0, p12

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object p1, v2

    :cond_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    move-object p2, v2

    :cond_1
    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_2

    const-wide v3, 0x4082c00000000000L    # 600.0

    goto :goto_0

    :cond_2
    move-wide v3, p3

    :goto_0
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_3

    move-object v1, v2

    goto :goto_1

    :cond_3
    move-object v1, p5

    :goto_1
    and-int/lit8 v5, v0, 0x10

    if-eqz v5, :cond_4

    move-object v5, v2

    goto :goto_2

    :cond_4
    move-object/from16 v5, p6

    :goto_2
    and-int/lit8 v6, v0, 0x20

    if-eqz v6, :cond_5

    .line 20
    sget-object v6, Lbi/x;->a:Lbi/x;

    goto :goto_3

    :cond_5
    move-object/from16 v6, p7

    :goto_3
    and-int/lit8 v7, v0, 0x40

    if-eqz v7, :cond_6

    const-wide/16 v7, 0x0

    .line 21
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v7

    goto :goto_4

    :cond_6
    move-object/from16 v7, p8

    :goto_4
    and-int/lit16 v8, v0, 0x80

    if-eqz v8, :cond_7

    move-object v8, v2

    goto :goto_5

    :cond_7
    move-object/from16 v8, p9

    :goto_5
    and-int/lit16 v9, v0, 0x100

    if-eqz v9, :cond_8

    goto :goto_6

    :cond_8
    move-object/from16 v2, p10

    :goto_6
    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_9

    const/4 v0, -0x1

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 p12, v0

    :goto_7
    move-object p3, p2

    move-object/from16 p6, v1

    move-object/from16 p11, v2

    move-wide p4, v3

    move-object/from16 p7, v5

    move-object/from16 p8, v6

    move-object/from16 p9, v7

    move-object/from16 p10, v8

    move-object p2, p1

    move-object p1, p0

    goto :goto_8

    :cond_9
    move-object/from16 p12, p11

    goto :goto_7

    .line 23
    :goto_8
    invoke-direct/range {p1 .. p12}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;-><init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;
    .locals 0

    .line 1
    and-int/lit8 p13, p12, 0x1

    .line 2
    .line 3
    if-eqz p13, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p13, p12, 0x2

    .line 8
    .line 9
    if-eqz p13, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p13, p12, 0x4

    .line 14
    .line 15
    if-eqz p13, :cond_2

    .line 16
    .line 17
    iget-wide p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p13, p12, 0x8

    .line 20
    .line 21
    if-eqz p13, :cond_3

    .line 22
    .line 23
    iget-object p5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p13, p12, 0x10

    .line 26
    .line 27
    if-eqz p13, :cond_4

    .line 28
    .line 29
    iget-object p6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p13, p12, 0x20

    .line 32
    .line 33
    if-eqz p13, :cond_5

    .line 34
    .line 35
    iget-object p7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p13, p12, 0x40

    .line 38
    .line 39
    if-eqz p13, :cond_6

    .line 40
    .line 41
    iget-object p8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 42
    .line 43
    :cond_6
    and-int/lit16 p13, p12, 0x80

    .line 44
    .line 45
    if-eqz p13, :cond_7

    .line 46
    .line 47
    iget-object p9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 48
    .line 49
    :cond_7
    and-int/lit16 p13, p12, 0x100

    .line 50
    .line 51
    if-eqz p13, :cond_8

    .line 52
    .line 53
    iget-object p10, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 54
    .line 55
    :cond_8
    and-int/lit16 p12, p12, 0x200

    .line 56
    .line 57
    if-eqz p12, :cond_9

    .line 58
    .line 59
    iget-object p11, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 60
    .line 61
    :cond_9
    move-object p12, p10

    .line 62
    move-object p13, p11

    .line 63
    move-object p10, p8

    .line 64
    move-object p11, p9

    .line 65
    move-object p8, p6

    .line 66
    move-object p9, p7

    .line 67
    move-object p7, p5

    .line 68
    move-wide p5, p3

    .line 69
    move-object p3, p1

    .line 70
    move-object p4, p2

    .line 71
    move-object p2, p0

    .line 72
    invoke-virtual/range {p2 .. p13}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->copy(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method

.method public static synthetic getError$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getKeyBag$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getPlaybackItemList$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaPlayback_fuseRelease(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lek/b;Ldk/e;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 49
    .line 50
    const-wide v3, 0x4082c00000000000L    # 600.0

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Double;->compare(DD)I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_5

    .line 60
    .line 61
    :goto_2
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 62
    .line 63
    const/4 v3, 0x2

    .line 64
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->N(Ldk/e;ID)V

    .line 65
    .line 66
    .line 67
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_6

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 75
    .line 76
    if-eqz v1, :cond_7

    .line 77
    .line 78
    :goto_3
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 79
    .line 80
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 81
    .line 82
    const/4 v3, 0x3

    .line 83
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_8

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 94
    .line 95
    if-eqz v1, :cond_9

    .line 96
    .line 97
    :goto_4
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 98
    .line 99
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 100
    .line 101
    const/4 v3, 0x4

    .line 102
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_a

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 113
    .line 114
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 115
    .line 116
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_b

    .line 121
    .line 122
    :goto_5
    const/4 v1, 0x5

    .line 123
    aget-object v2, v0, v1

    .line 124
    .line 125
    iget-object v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_c

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 138
    .line 139
    const-wide/16 v2, 0x0

    .line 140
    .line 141
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-nez v1, :cond_d

    .line 150
    .line 151
    :goto_6
    sget-object v1, Lfk/t;->a:Lfk/t;

    .line 152
    .line 153
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 154
    .line 155
    const/4 v3, 0x6

    .line 156
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_e

    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 167
    .line 168
    if-eqz v1, :cond_f

    .line 169
    .line 170
    :goto_7
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 171
    .line 172
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 173
    .line 174
    const/4 v3, 0x7

    .line 175
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_10

    .line 183
    .line 184
    goto :goto_8

    .line 185
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 186
    .line 187
    if-eqz v1, :cond_11

    .line 188
    .line 189
    :goto_8
    const/16 v1, 0x8

    .line 190
    .line 191
    aget-object v0, v0, v1

    .line 192
    .line 193
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 194
    .line 195
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_12

    .line 203
    .line 204
    goto :goto_9

    .line 205
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 206
    .line 207
    if-nez v0, :cond_13

    .line 208
    .line 209
    goto :goto_9

    .line 210
    :cond_13
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    const/4 v1, -0x1

    .line 215
    if-eq v0, v1, :cond_14

    .line 216
    .line 217
    :goto_9
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 218
    .line 219
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 220
    .line 221
    const/16 v1, 0x9

    .line 222
    .line 223
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_14
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/lang/Double;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component8()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component9()Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "D",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
            ">;",
            "Ljava/lang/Double;",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;",
            "Ljava/lang/Integer;",
            ")",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p11}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;-><init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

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
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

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
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 36
    .line 37
    iget-wide v5, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 38
    .line 39
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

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
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 69
    .line 70
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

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
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 80
    .line 81
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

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
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 91
    .line 92
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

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
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 102
    .line 103
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 113
    .line 114
    iget-object p1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-nez p0, :cond_b

    .line 121
    .line 122
    return v2

    .line 123
    :cond_b
    return v0
.end method

.method public final getCkc()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDidEndLease()Z
    .locals 4

    .line 1
    const/16 v0, 0xbf3

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0xbf4

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/16 v2, 0xbf6

    .line 14
    .line 15
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/16 v3, 0xc0c

    .line 20
    .line 21
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/Iterable;

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-static {v0, p0}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    return p0
.end method

.method public final getError()Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFailureType()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHttpStatusCode()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyBag()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLeaseDurationInSeconds()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getOfflineSlotAvailable()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaybackItemList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStatus()Ljava/lang/Double;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubKeyBag()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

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
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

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
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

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
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 28
    .line 29
    invoke-static {v2, v3}, Ljava/lang/Double;->hashCode(D)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    add-int/2addr v2, v0

    .line 34
    mul-int/lit8 v2, v2, 0x1f

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 37
    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    move v0, v1

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    :goto_2
    add-int/2addr v2, v0

    .line 47
    mul-int/lit8 v2, v2, 0x1f

    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 50
    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    move v0, v1

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    :goto_3
    add-int/2addr v2, v0

    .line 60
    mul-int/lit8 v2, v2, 0x1f

    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 63
    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    move v0, v1

    .line 67
    goto :goto_4

    .line 68
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    :goto_4
    add-int/2addr v2, v0

    .line 73
    mul-int/lit8 v2, v2, 0x1f

    .line 74
    .line 75
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 76
    .line 77
    if-nez v0, :cond_5

    .line 78
    .line 79
    move v0, v1

    .line 80
    goto :goto_5

    .line 81
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    :goto_5
    add-int/2addr v2, v0

    .line 86
    mul-int/lit8 v2, v2, 0x1f

    .line 87
    .line 88
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 89
    .line 90
    if-nez v0, :cond_6

    .line 91
    .line 92
    move v0, v1

    .line 93
    goto :goto_6

    .line 94
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    :goto_6
    add-int/2addr v2, v0

    .line 99
    mul-int/lit8 v2, v2, 0x1f

    .line 100
    .line 101
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 102
    .line 103
    if-nez v0, :cond_7

    .line 104
    .line 105
    move v0, v1

    .line 106
    goto :goto_7

    .line 107
    :cond_7
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;->hashCode()I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    :goto_7
    add-int/2addr v2, v0

    .line 112
    mul-int/lit8 v2, v2, 0x1f

    .line 113
    .line 114
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 115
    .line 116
    if-nez p0, :cond_8

    .line 117
    .line 118
    goto :goto_8

    .line 119
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    :goto_8
    add-int/2addr v2, v1

    .line 124
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->keyBag:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->subKeyBag:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->leaseDurationInSeconds:D

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->ckc:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->offlineSlotAvailable:Ljava/lang/Boolean;

    .line 10
    .line 11
    iget-object v6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->playbackItemList:Ljava/util/List;

    .line 12
    .line 13
    iget-object v7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->status:Ljava/lang/Double;

    .line 14
    .line 15
    iget-object v8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->failureType:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->error:Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 20
    .line 21
    const-string v10, "LeasePlaybackResponse(keyBag="

    .line 22
    .line 23
    const-string v11, ", subKeyBag="

    .line 24
    .line 25
    const-string v12, ", leaseDurationInSeconds="

    .line 26
    .line 27
    invoke-static {v10, v0, v11, v1, v12}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v1, ", ckc="

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, ", offlineSlotAvailable="

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, ", playbackItemList="

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v1, ", status="

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, ", failureType="

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, ", error="

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v1, ", httpStatusCode="

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string p0, ")"

    .line 91
    .line 92
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0
.end method
