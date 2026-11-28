.class public final enum Lcom/apple/android/music/playback/model/PlaybackInitiationMode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/playback/model/PlaybackInitiationMode;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0000\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\r\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/PlaybackInitiationMode;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue",
        "()I",
        "INITIALIZED",
        "PLAYER",
        "PLAYER_RESTORATION",
        "USER_TAP_ITEM",
        "USER_TAP_PLAY",
        "USER_TAP_SKIP",
        "isUserInitiated",
        "",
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
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

.field public static final enum INITIALIZED:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

.field public static final enum PLAYER:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

.field public static final enum PLAYER_RESTORATION:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

.field public static final enum USER_TAP_ITEM:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

.field public static final enum USER_TAP_PLAY:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

.field public static final enum USER_TAP_SKIP:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/playback/model/PlaybackInitiationMode;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->INITIALIZED:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER_RESTORATION:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_ITEM:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_PLAY:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_SKIP:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    const-string v2, "INITIALIZED"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->INITIALIZED:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 14
    .line 15
    const/16 v1, 0xc8

    .line 16
    .line 17
    const-string v2, "PLAYER"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 26
    .line 27
    const/16 v1, 0xc9

    .line 28
    .line 29
    const-string v2, "PLAYER_RESTORATION"

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER_RESTORATION:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 38
    .line 39
    const/16 v1, 0x12c

    .line 40
    .line 41
    const-string v2, "USER_TAP_ITEM"

    .line 42
    .line 43
    const/4 v3, 0x3

    .line 44
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_ITEM:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 50
    .line 51
    const/16 v1, 0x12d

    .line 52
    .line 53
    const-string v2, "USER_TAP_PLAY"

    .line 54
    .line 55
    const/4 v3, 0x4

    .line 56
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_PLAY:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 62
    .line 63
    const/16 v1, 0x12e

    .line 64
    .line 65
    const-string v2, "USER_TAP_SKIP"

    .line 66
    .line 67
    const/4 v3, 0x5

    .line 68
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_SKIP:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 72
    .line 73
    invoke-static {}, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->$values()[Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->$VALUES:[Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->$ENTRIES:Lhi/a;

    .line 84
    .line 85
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/playback/model/PlaybackInitiationMode;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/playback/model/PlaybackInitiationMode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/playback/model/PlaybackInitiationMode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->$VALUES:[Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final isUserInitiated()Z
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_ITEM:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_PLAY:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_SKIP:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method
