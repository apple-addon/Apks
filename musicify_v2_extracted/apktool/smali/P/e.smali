.class public final synthetic LP/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LP/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LP/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LP/e;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LP/e;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LU0/c;

    .line 7
    .line 8
    iget-object p1, p0, LP/e;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Loi/a;

    .line 11
    .line 12
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x10

    .line 16
    .line 17
    iget-object p0, p0, LP/e;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, Ld1/a;

    .line 20
    .line 21
    invoke-interface {p0, p1}, Ld1/a;->a(I)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_0
    check-cast p1, LE1/L;

    .line 28
    .line 29
    iget-object v0, p0, LP/e;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, LE1/L;

    .line 32
    .line 33
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    iget-object p0, p0, LP/e;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Loi/l;

    .line 42
    .line 43
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 50
    .line 51
    const-string v0, "listener"

    .line 52
    .line 53
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, LP/e;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, LY9/f;

    .line 59
    .line 60
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackStateUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, LP/e;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getContentItemsList()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string v1, "getContentItemsList(...)"

    .line 72
    .line 73
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const-string v1, "getMetadata(...)"

    .line 87
    .line 88
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-static {p0}, Lba/a;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    const/16 v1, 0x1b

    .line 96
    .line 97
    if-eq p0, v1, :cond_1

    .line 98
    .line 99
    iget-boolean p0, v0, LY9/f;->l:Z

    .line 100
    .line 101
    if-eqz p0, :cond_2

    .line 102
    .line 103
    :cond_1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    const-string v1, "build(...)"

    .line 112
    .line 113
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, p0}, LY9/f;->e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 117
    .line 118
    .line 119
    :cond_2
    iget-object p0, v0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 120
    .line 121
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    invoke-interface {p0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-eqz p0, :cond_3

    .line 130
    .line 131
    invoke-interface {p1, v0, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onMetadataUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 132
    .line 133
    .line 134
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :pswitch_2
    check-cast p1, Li1/x;

    .line 138
    .line 139
    iget-wide v0, p1, Li1/x;->b:J

    .line 140
    .line 141
    iget-object v2, p0, LP/e;->b:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v2, LWi/v;

    .line 144
    .line 145
    iget-object v2, v2, LWi/v;->c:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v2, Lj1/b;

    .line 148
    .line 149
    iget-wide v3, p1, Li1/x;->c:J

    .line 150
    .line 151
    invoke-virtual {v2, v0, v1, v3, v4}, Lj1/b;->a(JJ)V

    .line 152
    .line 153
    .line 154
    const/4 v0, 0x0

    .line 155
    invoke-static {p1, v0}, LOc/c;->m(Li1/x;Z)J

    .line 156
    .line 157
    .line 158
    move-result-wide v0

    .line 159
    const/16 v2, 0x20

    .line 160
    .line 161
    shr-long/2addr v0, v2

    .line 162
    long-to-int v0, v0

    .line 163
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    iget-object p0, p0, LP/e;->c:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast p0, LWb/A;

    .line 170
    .line 171
    invoke-virtual {p0, v0}, LWb/A;->b(F)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1}, Li1/x;->a()V

    .line 175
    .line 176
    .line 177
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0

    .line 180
    :pswitch_3
    check-cast p1, Lo5/a;

    .line 181
    .line 182
    const-string v0, "_connection"

    .line 183
    .line 184
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iget-object v0, p0, LP/e;->b:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v0, LU5/W;

    .line 190
    .line 191
    iget-object v0, v0, LU5/W;->b:LU5/W$a;

    .line 192
    .line 193
    iget-object p0, p0, LP/e;->c:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast p0, LU5/T;

    .line 196
    .line 197
    invoke-virtual {v0, p1, p0}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 201
    .line 202
    return-object p0

    .line 203
    :pswitch_4
    check-cast p1, Ljava/lang/Float;

    .line 204
    .line 205
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    iget-object v0, p0, LP/e;->b:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v0, Lkotlin/jvm/internal/C;

    .line 212
    .line 213
    iget v1, v0, Lkotlin/jvm/internal/C;->a:F

    .line 214
    .line 215
    sub-float/2addr v1, p1

    .line 216
    iput v1, v0, Lkotlin/jvm/internal/C;->a:F

    .line 217
    .line 218
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    iget-object p0, p0, LP/e;->c:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast p0, Loi/l;

    .line 225
    .line 226
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 230
    .line 231
    return-object p0

    .line 232
    nop

    .line 233
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
