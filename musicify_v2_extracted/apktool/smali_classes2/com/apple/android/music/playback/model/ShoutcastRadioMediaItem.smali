.class public Lcom/apple/android/music/playback/model/ShoutcastRadioMediaItem;
.super Lcom/apple/android/music/playback/model/RadioMediaItem;
.source "MusicApp"


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Shoutcast:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;->setStreamType(Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
