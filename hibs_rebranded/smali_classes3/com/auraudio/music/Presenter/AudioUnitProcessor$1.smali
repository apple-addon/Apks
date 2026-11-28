.class Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;
.super Ljava/util/HashMap;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioUnitProcessor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/HashMap<",
        "Ljava/lang/String;",
        "Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$1;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$1;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "[ file ] : 0"

    .line 12
    .line 13
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$2;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$2;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "[ http ] : 0"

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$3;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$3;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "[ Format Adapter ] : 1"

    .line 32
    .line 33
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$4;

    .line 37
    .line 38
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$4;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "[ DSD Converter ] : 1"

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$5;

    .line 47
    .line 48
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$5;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "[ AAC Parser ] : 1"

    .line 52
    .line 53
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;

    .line 57
    .line 58
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 59
    .line 60
    .line 61
    const-string v0, "[ graphic_equalizer ] : 1"

    .line 62
    .line 63
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$7;

    .line 67
    .line 68
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$7;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 69
    .line 70
    .line 71
    const-string v0, "[ PEQ Combined ] : 1"

    .line 72
    .line 73
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;

    .line 77
    .line 78
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 79
    .line 80
    .line 81
    const-string v0, "[ MSEB ] : 1"

    .line 82
    .line 83
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;

    .line 87
    .line 88
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 89
    .line 90
    .line 91
    const-string v0, "[ dsp_chain ] : 1"

    .line 92
    .line 93
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$10;

    .line 97
    .line 98
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$10;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 99
    .line 100
    .line 101
    const-string v0, "[ Flac Demux ] : 1"

    .line 102
    .line 103
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$11;

    .line 107
    .line 108
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$11;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 109
    .line 110
    .line 111
    const-string v0, "[ Flac Decoder ] : 1"

    .line 112
    .line 113
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    new-instance p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$12;

    .line 117
    .line 118
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$12;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 119
    .line 120
    .line 121
    const-string v0, "[ DTS Parser ] : 1"

    .line 122
    .line 123
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    return-void
.end method
