.class public final Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;",
        "",
        "<init>",
        "()V",
        "DEFAULT_CERTIFICATE_URL",
        "",
        "DEFAULT_RADIO_CERTIFICATE_URL",
        "DEFAULT_LICENSE_SERVER_URL",
        "DEFAULT_ASSET_ID",
        "KEY_SERVER_PROTOCOL_STANDARD",
        "KEY_SERVER_PROTOCOL_SIMPLIFIED",
        "KEY_SERVER_PROTOCOL_WEBPLAYBACK",
        "DEFAULT_SERVER_PROTOCOL",
        "DEFAULT_KEY_FORMAT",
        "DEFAULT_KEY_FORMAT_VERSION",
        "DEFAULT_SHARED_LICENSE_KEY_URI",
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
.field static final synthetic $$INSTANCE:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;

.field public static final DEFAULT_ASSET_ID:Ljava/lang/String; = "0"

.field public static final DEFAULT_CERTIFICATE_URL:Ljava/lang/String; = "https://s.mzstatic.com/skdtool_2021_certbundle.bin"

.field public static final DEFAULT_KEY_FORMAT:Ljava/lang/String; = "com.apple.streamingkeydelivery"

.field public static final DEFAULT_KEY_FORMAT_VERSION:Ljava/lang/String; = "1"

.field public static final DEFAULT_LICENSE_SERVER_URL:Ljava/lang/String; = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"

.field public static final DEFAULT_RADIO_CERTIFICATE_URL:Ljava/lang/String; = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"

.field public static final DEFAULT_SERVER_PROTOCOL:Ljava/lang/String; = "simplified"

.field public static final DEFAULT_SHARED_LICENSE_KEY_URI:Ljava/lang/String; = "skd://itunes.apple.com/P000000000/s1/e1"

.field public static final KEY_SERVER_PROTOCOL_SIMPLIFIED:Ljava/lang/String; = "simplified"

.field public static final KEY_SERVER_PROTOCOL_STANDARD:Ljava/lang/String; = "standard"

.field public static final KEY_SERVER_PROTOCOL_WEBPLAYBACK:Ljava/lang/String; = "webplayback"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;->$$INSTANCE:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;

    .line 7
    .line 8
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
