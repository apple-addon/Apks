.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->execCook(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;ILcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;

.field final synthetic val$isPlayNext:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$1;->val$isPlayNext:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->setCookedAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;

    .line 7
    .line 8
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 p2, -0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    const/16 p1, 0x105

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p2, -0x3

    .line 19
    if-ne p1, p2, :cond_2

    .line 20
    .line 21
    const/16 p1, 0x106

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 p2, -0x4

    .line 25
    if-ne p1, p2, :cond_3

    .line 26
    .line 27
    const/16 p1, 0x107

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_3
    const/4 p2, -0x6

    .line 31
    if-ne p1, p2, :cond_4

    .line 32
    .line 33
    const/16 p1, 0x109

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_4
    const/16 p2, -0xb

    .line 37
    .line 38
    if-ne p1, p2, :cond_5

    .line 39
    .line 40
    const/16 p1, 0x114

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_5
    const/16 p2, -0xc

    .line 44
    .line 45
    if-ne p1, p2, :cond_6

    .line 46
    .line 47
    const/16 p1, 0x115

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_6
    const/16 p2, -0x10

    .line 51
    .line 52
    if-ne p1, p2, :cond_7

    .line 53
    .line 54
    const/16 p1, 0x119

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_7
    const/16 p2, -0x11

    .line 58
    .line 59
    if-ne p1, p2, :cond_8

    .line 60
    .line 61
    const/16 p1, 0x120

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_8
    const/16 p2, -0x9

    .line 65
    .line 66
    if-ne p1, p2, :cond_9

    .line 67
    .line 68
    const/16 p1, 0x108

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_9
    const/16 p2, -0xe

    .line 72
    .line 73
    if-ne p1, p2, :cond_a

    .line 74
    .line 75
    const/16 p1, 0x117

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_a
    const/16 p2, -0xf

    .line 79
    .line 80
    if-ne p1, p2, :cond_b

    .line 81
    .line 82
    const/16 p1, 0x118

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_b
    const/16 p1, 0x101

    .line 86
    .line 87
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;

    .line 88
    .line 89
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;->onError()V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    const/4 p3, 0x1

    .line 97
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$1;->val$isPlayNext:Z

    .line 98
    .line 99
    invoke-virtual {p2, p1, p3, v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showErrorPlayDialog(IZZ)V

    .line 100
    .line 101
    .line 102
    return-void
.end method
