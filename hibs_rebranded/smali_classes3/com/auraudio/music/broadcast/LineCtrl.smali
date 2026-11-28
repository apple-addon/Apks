.class public Lcom/auraudio/music/broadcast/LineCtrl;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/broadcast/LineCtrl$a;,
        Lcom/auraudio/music/broadcast/LineCtrl$b;
    }
.end annotation


# static fields
.field public static c:I = 0x0

.field public static final d:I = 0xc8

.field public static final e:I = 0xc9

.field public static final f:I = 0x64

.field public static g:I = 0x0

.field public static h:Z = false

.field public static i:I = 0x0

.field public static j:Ljava/util/List; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/broadcast/LineCtrl$b;",
            ">;"
        }
    .end annotation
.end field

.field public static k:Lcom/auraudio/music/tools/LineHandler$UpDataCount; = null

.field public static l:Landroid/content/Intent; = null

.field public static final m:Ljava/lang/String; = "LineCtrl"


# instance fields
.field public a:Lcom/auraudio/music/tools/LineHandler;

.field public b:Landroid/os/Message;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/broadcast/LineCtrl;->j:Ljava/util/List;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput-object v0, Lcom/auraudio/music/broadcast/LineCtrl;->l:Landroid/content/Intent;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/LineHandler;->getInstance()Lcom/auraudio/music/tools/LineHandler;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/broadcast/LineCtrl;->a:Lcom/auraudio/music/tools/LineHandler;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/LineHandler;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/broadcast/LineCtrl;->f(Lcom/auraudio/music/tools/LineHandler;I)V

    return-void
.end method

.method public static synthetic b(ILcom/auraudio/music/tools/LineHandler;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/broadcast/LineCtrl;->e(ILcom/auraudio/music/tools/LineHandler;)V

    return-void
.end method

.method public static synthetic c()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/broadcast/LineCtrl;->j:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static d()I
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/music/broadcast/LineCtrl;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic e(ILcom/auraudio/music/tools/LineHandler;)V
    .locals 3

    .line 1
    sget v0, Lcom/auraudio/music/broadcast/LineCtrl;->c:I

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/Message;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    const/16 v2, 0xc9

    .line 16
    .line 17
    iput v2, v0, Landroid/os/Message;->what:I

    .line 18
    .line 19
    const-string v2, "key_count"

    .line 20
    .line 21
    invoke-virtual {v1, v2, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    sput p0, Lcom/auraudio/music/broadcast/LineCtrl;->c:I

    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/tools/LineHandler;I)V
    .locals 3

    .line 1
    sget v0, Lcom/auraudio/music/broadcast/LineCtrl;->c:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, LS4/b;

    .line 10
    .line 11
    invoke-direct {v0, p1, p0}, LS4/b;-><init>(ILcom/auraudio/music/tools/LineHandler;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v1, 0x1f4

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public static g(Lcom/auraudio/music/tools/LineHandler;Landroid/content/Context;Landroid/content/Intent;)V
    .locals 8

    .line 1
    sget-object v0, Lcom/auraudio/music/broadcast/LineCtrl;->k:Lcom/auraudio/music/tools/LineHandler$UpDataCount;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LS4/a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LS4/a;-><init>(Lcom/auraudio/music/tools/LineHandler;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/broadcast/LineCtrl;->k:Lcom/auraudio/music/tools/LineHandler$UpDataCount;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/broadcast/LineCtrl;->k:Lcom/auraudio/music/tools/LineHandler$UpDataCount;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/auraudio/music/tools/LineHandler;->setupdataCountListener(Lcom/auraudio/music/tools/LineHandler$UpDataCount;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "android.intent.action.MEDIA_BUTTON"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    const-string v0, "hiby_media_button_action"

    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-void

    .line 43
    :cond_2
    :goto_0
    const-string v0, "android.intent.extra.KEY_EVENT"

    .line 44
    .line 45
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/view/KeyEvent;

    .line 50
    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getEventTime()J

    .line 59
    .line 60
    .line 61
    move-result-wide v2

    .line 62
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getDownTime()J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    sub-long/2addr v2, v4

    .line 67
    const-wide/16 v4, 0x1f4

    .line 68
    .line 69
    const/4 v6, 0x1

    .line 70
    cmp-long v7, v2, v4

    .line 71
    .line 72
    if-lez v7, :cond_9

    .line 73
    .line 74
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-nez p0, :cond_4

    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    const/16 p0, 0x58

    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    if-ne v1, p0, :cond_6

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getAction()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-nez p0, :cond_5

    .line 95
    .line 96
    invoke-static {}, Lcom/auraudio/music/broadcast/LineCtrl$a;->b()I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    sput p0, Lcom/auraudio/music/broadcast/LineCtrl;->g:I

    .line 101
    .line 102
    sput-boolean v6, Lcom/auraudio/music/broadcast/LineCtrl;->h:Z

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_5
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getAction()I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    if-ne p0, v6, :cond_8

    .line 110
    .line 111
    sget p0, Lcom/auraudio/music/broadcast/LineCtrl;->g:I

    .line 112
    .line 113
    invoke-static {p0}, Lcom/auraudio/music/broadcast/LineCtrl$a;->a(I)V

    .line 114
    .line 115
    .line 116
    sput-boolean p1, Lcom/auraudio/music/broadcast/LineCtrl;->h:Z

    .line 117
    .line 118
    sput p1, Lcom/auraudio/music/broadcast/LineCtrl;->i:I

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_6
    const/16 p0, 0x57

    .line 122
    .line 123
    if-ne v1, p0, :cond_8

    .line 124
    .line 125
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getAction()I

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-nez p0, :cond_7

    .line 130
    .line 131
    invoke-static {}, Lcom/auraudio/music/broadcast/LineCtrl$a;->d()I

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    sput p0, Lcom/auraudio/music/broadcast/LineCtrl;->g:I

    .line 136
    .line 137
    sput-boolean v6, Lcom/auraudio/music/broadcast/LineCtrl;->h:Z

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_7
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getAction()I

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    if-ne p0, v6, :cond_8

    .line 145
    .line 146
    sget p0, Lcom/auraudio/music/broadcast/LineCtrl;->g:I

    .line 147
    .line 148
    invoke-static {p0}, Lcom/auraudio/music/broadcast/LineCtrl$a;->a(I)V

    .line 149
    .line 150
    .line 151
    sput-boolean p1, Lcom/auraudio/music/broadcast/LineCtrl;->h:Z

    .line 152
    .line 153
    sput p1, Lcom/auraudio/music/broadcast/LineCtrl;->i:I

    .line 154
    .line 155
    :cond_8
    :goto_1
    return-void

    .line 156
    :cond_9
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getAction()I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-ne v0, v6, :cond_b

    .line 161
    .line 162
    sput-object p2, Lcom/auraudio/music/broadcast/LineCtrl;->l:Landroid/content/Intent;

    .line 163
    .line 164
    const/16 p2, 0x4f

    .line 165
    .line 166
    if-ne v1, p2, :cond_a

    .line 167
    .line 168
    sget p1, Lcom/auraudio/music/broadcast/LineCtrl;->c:I

    .line 169
    .line 170
    add-int/2addr p1, v6

    .line 171
    sput p1, Lcom/auraudio/music/broadcast/LineCtrl;->c:I

    .line 172
    .line 173
    const/16 p1, 0xc8

    .line 174
    .line 175
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 176
    .line 177
    .line 178
    new-instance p2, Landroid/os/Message;

    .line 179
    .line 180
    invoke-direct {p2}, Landroid/os/Message;-><init>()V

    .line 181
    .line 182
    .line 183
    new-instance v0, Landroid/os/Bundle;

    .line 184
    .line 185
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 186
    .line 187
    .line 188
    iput p1, p2, Landroid/os/Message;->what:I

    .line 189
    .line 190
    const-string p1, "key_count"

    .line 191
    .line 192
    sget v1, Lcom/auraudio/music/broadcast/LineCtrl;->c:I

    .line 193
    .line 194
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p2, v0}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 201
    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_a
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    const/16 v0, 0x64

    .line 209
    .line 210
    iput v0, p2, Landroid/os/Message;->what:I

    .line 211
    .line 212
    new-instance v0, Landroid/os/Bundle;

    .line 213
    .line 214
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 215
    .line 216
    .line 217
    const-string v4, "key_code"

    .line 218
    .line 219
    invoke-virtual {v0, v4, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 220
    .line 221
    .line 222
    const-string v1, "event_time"

    .line 223
    .line 224
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p2, v0}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 228
    .line 229
    .line 230
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->line_ctrl:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v0, v1, p1, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 237
    .line 238
    .line 239
    move-result p1

    .line 240
    if-eqz p1, :cond_b

    .line 241
    .line 242
    invoke-virtual {p0, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 243
    .line 244
    .line 245
    :cond_b
    :goto_2
    return-void
.end method

.method public static h(Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    sget-object v2, Lcom/auraudio/music/broadcast/LineCtrl;->j:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    sget-object v2, Lcom/auraudio/music/broadcast/LineCtrl;->j:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/auraudio/music/broadcast/LineCtrl$b;

    .line 18
    .line 19
    invoke-interface {v2}, Lcom/auraudio/music/broadcast/LineCtrl$b;->getTag()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    sget-object p0, Lcom/auraudio/music/broadcast/LineCtrl;->j:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {p0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return v0
.end method

.method public static i(Lcom/auraudio/music/broadcast/LineCtrl$b;)V
    .locals 4

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, Lcom/auraudio/music/broadcast/LineCtrl;->j:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/auraudio/music/broadcast/LineCtrl$b;

    .line 22
    .line 23
    invoke-interface {v2}, Lcom/auraudio/music/broadcast/LineCtrl$b;->getTag()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {p0}, Lcom/auraudio/music/broadcast/LineCtrl$b;->getTag()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    if-nez v1, :cond_3

    .line 40
    .line 41
    sget-object v0, Lcom/auraudio/music/broadcast/LineCtrl;->j:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    :cond_3
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/LineCtrl;->a:Lcom/auraudio/music/tools/LineHandler;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/broadcast/LineCtrl;->g(Lcom/auraudio/music/tools/LineHandler;Landroid/content/Context;Landroid/content/Intent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->isOrderedBroadcast()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->abortBroadcast()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
