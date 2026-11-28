.class public LW4/a$a;
.super Landroid/telephony/PhoneStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LW4/a;


# direct methods
.method public constructor <init>(LW4/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/telephony/PhoneStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCallStateChanged(ILjava/lang/String;)V
    .locals 2

    .line 1
    const/4 p2, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 6
    .line 7
    iget-object p1, p1, LW4/a;->b:Landroid/content/Context;

    .line 8
    .line 9
    const-string v0, "audio"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/media/AudioManager;

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_6

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 35
    .line 36
    iput p2, p1, LW4/a;->c:I

    .line 37
    .line 38
    goto/16 :goto_1

    .line 39
    .line 40
    :cond_0
    const/4 v1, 0x2

    .line 41
    if-ne p1, v1, :cond_3

    .line 42
    .line 43
    iget-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_2

    .line 54
    .line 55
    iget-object v1, p0, LW4/a$a;->a:LW4/a;

    .line 56
    .line 57
    iget-boolean v1, v1, LW4/a;->a:Z

    .line 58
    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const/4 v0, 0x0

    .line 63
    :cond_2
    :goto_0
    iput-boolean v0, p1, LW4/a;->a:Z

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_6

    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 83
    .line 84
    iput p2, p1, LW4/a;->c:I

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    if-nez p1, :cond_6

    .line 88
    .line 89
    iget-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 90
    .line 91
    iget-boolean v0, p1, LW4/a;->a:Z

    .line 92
    .line 93
    const-string v1, "PAUSE"

    .line 94
    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    iput-boolean p2, p1, LW4/a;->a:Z

    .line 98
    .line 99
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    iget-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 118
    .line 119
    iget p1, p1, LW4/a;->c:I

    .line 120
    .line 121
    if-nez p1, :cond_4

    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play()V

    .line 128
    .line 129
    .line 130
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_5

    .line 147
    .line 148
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    const-string p2, "STOP"

    .line 161
    .line 162
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-nez p1, :cond_5

    .line 167
    .line 168
    iget-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 169
    .line 170
    iget p1, p1, LW4/a;->c:I

    .line 171
    .line 172
    if-nez p1, :cond_5

    .line 173
    .line 174
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play()V

    .line 179
    .line 180
    .line 181
    :cond_5
    iget-object p1, p0, LW4/a$a;->a:LW4/a;

    .line 182
    .line 183
    const/4 p2, -0x1

    .line 184
    iput p2, p1, LW4/a;->c:I

    .line 185
    .line 186
    :cond_6
    :goto_1
    return-void
.end method
