.class public final synthetic LQ7/j;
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
    iput p2, p0, LQ7/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LQ7/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LQ7/j;->c:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget-object v0, p0, LQ7/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LQ7/j;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LQ7/j;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LS/t1;

    .line 11
    .line 12
    new-instance p0, LS/H;

    .line 13
    .line 14
    check-cast v1, LS/k1;

    .line 15
    .line 16
    invoke-direct {p0, v1, p1}, LS/H;-><init>(LS/t1;LS/t1;)V

    .line 17
    .line 18
    .line 19
    check-cast v0, Lx0/i0;

    .line 20
    .line 21
    iget-object p1, v0, Lx0/i0;->a:Lz0/C0;

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 30
    .line 31
    const-string p0, "_connection"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast v0, Lo9/c;

    .line 37
    .line 38
    iget-object p0, v0, Lo9/c;->c:Lo9/c$b;

    .line 39
    .line 40
    check-cast v1, Lo9/f;

    .line 41
    .line 42
    invoke-virtual {p0, p1, v1}, Landroidx/room/e;->handle(Lo5/a;Ljava/lang/Object;)I

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_1
    check-cast p1, Lo1/L0;

    .line 49
    .line 50
    instance-of p0, p1, Lh0/a;

    .line 51
    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    check-cast p1, Lh0/a;

    .line 55
    .line 56
    iget-object p0, p1, Lh0/a;->L:LCk/W;

    .line 57
    .line 58
    check-cast v0, LK/F;

    .line 59
    .line 60
    invoke-virtual {v0, p0}, LK/F;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    instance-of p0, p1, Lh0/d;

    .line 65
    .line 66
    if-eqz p0, :cond_1

    .line 67
    .line 68
    check-cast p1, Lh0/d;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    check-cast v1, Lh0/j$a;

    .line 74
    .line 75
    const/4 p0, 0x0

    .line 76
    invoke-virtual {v1, p0}, Lh0/j$a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 80
    .line 81
    return-object p0

    .line 82
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string p1, "TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode."

    .line 85
    .line 86
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p0

    .line 90
    :pswitch_2
    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 91
    .line 92
    check-cast p1, Lo5/a;

    .line 93
    .line 94
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;

    .line 95
    .line 96
    invoke-static {v0, v1, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->k(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)Lkotlin/Unit;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 102
    .line 103
    const-string p0, "it"

    .line 104
    .line 105
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    new-instance p0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 109
    .line 110
    check-cast v0, Ljava/lang/Exception;

    .line 111
    .line 112
    const/4 p1, 0x3

    .line 113
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 114
    .line 115
    .line 116
    check-cast v1, LY9/f;

    .line 117
    .line 118
    iget-object p1, v1, LY9/f;->a:Ljava/lang/String;

    .line 119
    .line 120
    iget-object p1, v1, LY9/f;->c:Ljava/util/AbstractSet;

    .line 121
    .line 122
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_2

    .line 131
    .line 132
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 137
    .line 138
    invoke-interface {v0, v1, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 143
    .line 144
    return-object p0

    .line 145
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 146
    .line 147
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 148
    .line 149
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    instance-of p0, p1, Ljava/util/concurrent/CancellationException;

    .line 153
    .line 154
    if-eqz p0, :cond_3

    .line 155
    .line 156
    check-cast p1, Ljava/util/concurrent/CancellationException;

    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    instance-of p0, p0, LQ7/n$b;

    .line 163
    .line 164
    if-eqz p0, :cond_3

    .line 165
    .line 166
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 167
    .line 168
    check-cast v1, Landroid/content/Context;

    .line 169
    .line 170
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    check-cast v0, LR7/a;

    .line 174
    .line 175
    invoke-static {v0, v1}, LQ7/n$a;->a(LR7/a;Landroid/content/Context;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    return-object p0

    .line 181
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
