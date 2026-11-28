.class public Lcom/auraudio/music/helpers/SamplerateDateGetHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;,
        Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;
    }
.end annotation


# static fields
.field private static mInstance:Lcom/auraudio/music/helpers/SamplerateDateGetHelper;


# instance fields
.field private TAG:Ljava/lang/String;

.field private mSampleRateMesageHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

.field private mSampleRateMessageLocalAndOlineHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

.field private mSampleRateRoonHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "SamplerateDateGetHelper"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mInstance:Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mInstance:Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mInstance:Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_7

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMessageLocalAndOlineHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 27
    .line 28
    invoke-direct {v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMessageLocalAndOlineHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMesageHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->closeHelper()V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMesageHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 41
    .line 42
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateRoonHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->closeHelper()V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateRoonHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 50
    .line 51
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMessageLocalAndOlineHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateRoonHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 55
    .line 56
    if-nez v0, :cond_4

    .line 57
    .line 58
    new-instance v0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;

    .line 59
    .line 60
    invoke-direct {v0}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateRoonHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 64
    .line 65
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMesageHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 66
    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->closeHelper()V

    .line 70
    .line 71
    .line 72
    iput-object v1, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMesageHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 73
    .line 74
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMessageLocalAndOlineHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 75
    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->closeHelper()V

    .line 79
    .line 80
    .line 81
    iput-object v1, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMessageLocalAndOlineHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 82
    .line 83
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateRoonHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 84
    .line 85
    return-object v0

    .line 86
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMesageHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 87
    .line 88
    if-nez v0, :cond_8

    .line 89
    .line 90
    new-instance v0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 91
    .line 92
    invoke-direct {v0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMesageHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 96
    .line 97
    :cond_8
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMessageLocalAndOlineHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 98
    .line 99
    if-eqz v0, :cond_9

    .line 100
    .line 101
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->closeHelper()V

    .line 102
    .line 103
    .line 104
    iput-object v1, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMessageLocalAndOlineHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 105
    .line 106
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateRoonHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 107
    .line 108
    if-eqz v0, :cond_a

    .line 109
    .line 110
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->closeHelper()V

    .line 111
    .line 112
    .line 113
    iput-object v1, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateRoonHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 114
    .line 115
    :cond_a
    iget-object v0, p0, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->mSampleRateMesageHLHelper:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 116
    .line 117
    return-object v0
.end method
