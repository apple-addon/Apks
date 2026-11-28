.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanQualityAscPolicy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntrySelectPolicy;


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
.method public compare(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;)I
    .locals 2

    .line 2
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;

    .line 3
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;

    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->getBitDepth()I

    move-result v0

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->getBitDepth()I

    move-result v1

    if-le v0, v1, :cond_0

    const/4 p1, 0x1

    return p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->getBitDepth()I

    move-result p1

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->getBitDepth()I

    move-result p2

    if-ne p1, p2, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    const/4 p1, -0x1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanQualityAscPolicy;->compare(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;)I

    move-result p1

    return p1
.end method
