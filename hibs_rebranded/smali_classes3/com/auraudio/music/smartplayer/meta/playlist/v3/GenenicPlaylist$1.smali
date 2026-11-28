.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->execCook(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

.field final synthetic val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

.field final synthetic val$index:I

.field final synthetic val$isPlayNext:Z

.field final synthetic val$prepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$index:I

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$isPlayNext:Z

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$prepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$102(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;I)I

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$202(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Z)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    if-nez p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->setCookedAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 25
    .line 26
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onComplete()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    const/4 p2, -0x2

    .line 31
    if-ne p1, p2, :cond_2

    .line 32
    .line 33
    const/16 p1, 0x105

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_2
    const/4 p2, -0x3

    .line 38
    if-ne p1, p2, :cond_3

    .line 39
    .line 40
    const/16 p1, 0x106

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :cond_3
    const/4 p2, -0x4

    .line 45
    if-ne p1, p2, :cond_4

    .line 46
    .line 47
    const/16 p1, 0x107

    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :cond_4
    const/4 p2, -0x6

    .line 52
    if-ne p1, p2, :cond_5

    .line 53
    .line 54
    const/16 p1, 0x109

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_5
    const/16 p2, -0x9

    .line 58
    .line 59
    if-ne p1, p2, :cond_6

    .line 60
    .line 61
    const/16 p1, 0x108

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_6
    const/16 p2, -0xb

    .line 65
    .line 66
    if-ne p1, p2, :cond_7

    .line 67
    .line 68
    const/16 p1, 0x114

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_7
    const/16 p2, -0xc

    .line 72
    .line 73
    if-ne p1, p2, :cond_8

    .line 74
    .line 75
    const/16 p1, 0x115

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_8
    const/16 p2, -0x10

    .line 79
    .line 80
    if-ne p1, p2, :cond_9

    .line 81
    .line 82
    const/16 p1, 0x119

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_9
    const/16 p2, -0x11

    .line 86
    .line 87
    if-ne p1, p2, :cond_a

    .line 88
    .line 89
    const/16 p1, 0x120

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_a
    const/4 p2, -0x7

    .line 93
    if-ne p1, p2, :cond_b

    .line 94
    .line 95
    const/16 p1, 0x110

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_b
    const/4 p2, -0x8

    .line 99
    if-ne p1, p2, :cond_c

    .line 100
    .line 101
    const/16 p1, 0x111

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_c
    const/16 p2, -0xa

    .line 105
    .line 106
    if-ne p1, p2, :cond_d

    .line 107
    .line 108
    const/16 p1, 0x113

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_d
    const/16 p2, -0xe

    .line 112
    .line 113
    if-ne p1, p2, :cond_e

    .line 114
    .line 115
    const/16 p1, 0x117

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_e
    const/16 p2, -0xf

    .line 119
    .line 120
    if-ne p1, p2, :cond_f

    .line 121
    .line 122
    const/16 p1, 0x118

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_f
    const/16 p2, 0x121

    .line 126
    .line 127
    if-ne p1, p2, :cond_10

    .line 128
    .line 129
    const/16 p1, 0x121

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 133
    .line 134
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 135
    .line 136
    const/16 p3, 0x103

    .line 137
    .line 138
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$300(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 143
    .line 144
    iget p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$index:I

    .line 145
    .line 146
    invoke-static {p2, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$400(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;II)Z

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    if-eqz p2, :cond_11

    .line 151
    .line 152
    return-void

    .line 153
    :cond_11
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 154
    .line 155
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$500(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    if-eqz p2, :cond_12

    .line 160
    .line 161
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 162
    .line 163
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$500(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 168
    .line 169
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$index:I

    .line 170
    .line 171
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 172
    .line 173
    iget-boolean v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$isPlayNext:Z

    .line 174
    .line 175
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$prepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 176
    .line 177
    move v2, p1

    .line 178
    invoke-interface/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;->onError(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    if-eqz p2, :cond_12

    .line 183
    .line 184
    return-void

    .line 185
    :cond_12
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 186
    .line 187
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onError(I)V

    .line 188
    .line 189
    .line 190
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 191
    .line 192
    .line 193
    move-result-object p2

    .line 194
    const/4 p3, 0x1

    .line 195
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$isPlayNext:Z

    .line 196
    .line 197
    invoke-virtual {p2, p1, p3, v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showErrorPlayDialog(IZZ)V

    .line 198
    .line 199
    .line 200
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    new-instance p3, Lcom/auraudio/music/smartplayer/event/CookErrorEvent;

    .line 205
    .line 206
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 207
    .line 208
    invoke-direct {p3, v0, p1}, Lcom/auraudio/music/smartplayer/event/CookErrorEvent;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2, p3}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    return-void
.end method
