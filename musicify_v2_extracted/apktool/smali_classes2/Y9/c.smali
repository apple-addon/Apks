.class public final synthetic LY9/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LY9/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LY9/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LY9/c;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LY9/c;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LY9/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    const-string v0, "$this$clearAndSetSemantics"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LY9/c;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getValue()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, " "

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, LY9/c;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v2, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, LY9/c;->d:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_0
    iget-object v0, p0, LY9/c;->d:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;

    .line 72
    .line 73
    check-cast p1, Lo5/a;

    .line 74
    .line 75
    iget-object v1, p0, LY9/c;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v1, Ljava/lang/String;

    .line 78
    .line 79
    iget-object p0, p0, LY9/c;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p0, Landroidx/room/z;

    .line 82
    .line 83
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->f(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lo5/a;)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :pswitch_1
    check-cast p1, Landroidx/lifecycle/C;

    .line 89
    .line 90
    iget-object v0, p0, LY9/c;->b:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, Landroidx/navigation/fragment/FragmentNavigator;

    .line 93
    .line 94
    iget-object v1, v0, Landroidx/navigation/fragment/FragmentNavigator;->f:Ljava/util/ArrayList;

    .line 95
    .line 96
    iget-object v2, p0, LY9/c;->c:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v2, Landroidx/fragment/app/o;

    .line 99
    .line 100
    const/4 v3, 0x0

    .line 101
    if-eqz v1, :cond_1

    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_1

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_3

    .line 119
    .line 120
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, Lkotlin/Pair;

    .line 125
    .line 126
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-eqz v4, :cond_2

    .line 139
    .line 140
    const/4 v3, 0x1

    .line 141
    :cond_3
    :goto_1
    if-eqz p1, :cond_4

    .line 142
    .line 143
    if-nez v3, :cond_4

    .line 144
    .line 145
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    sget-object v2, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 158
    .line 159
    invoke-virtual {v1, v2}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_4

    .line 164
    .line 165
    iget-object p0, p0, LY9/c;->d:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast p0, LO4/s;

    .line 168
    .line 169
    iget-object v0, v0, Landroidx/navigation/fragment/FragmentNavigator;->h:LS/o1;

    .line 170
    .line 171
    invoke-virtual {v0, p0}, LS/o1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    check-cast p0, Landroidx/lifecycle/B;

    .line 176
    .line 177
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 178
    .line 179
    .line 180
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 184
    .line 185
    const-string v0, "listener"

    .line 186
    .line 187
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, LY9/c;->c:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 193
    .line 194
    invoke-static {v0}, Lba/a;->f(Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;)I

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    iget-object v1, p0, LY9/c;->d:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v1, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 201
    .line 202
    invoke-static {v1}, Lba/a;->f(Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;)I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    iget-object p0, p0, LY9/c;->b:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast p0, LY9/f;

    .line 209
    .line 210
    invoke-interface {p1, p0, v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V

    .line 211
    .line 212
    .line 213
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object p0

    .line 216
    nop

    .line 217
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
