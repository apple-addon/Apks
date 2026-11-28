.class public final Lcom/apple/android/music/playback/configuration/PlaybackAudioConfigurationImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/playback/configuration/PlaybackAudioConfigurationImpl;",
        "Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;",
        "<init>",
        "()V",
        "isCrossfadeSupported",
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public isCrossfadeSupported()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->Companion:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;->getSupportsCrossFade()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
