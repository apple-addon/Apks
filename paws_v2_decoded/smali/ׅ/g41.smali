.class public final Lׅ/g41;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final synthetic B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/g41;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/g41;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    .line 1
    iget p1, p0, Lׅ/g41;->В:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/g41;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    packed-switch p1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object p1, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const-string v3, "android.intent.action.MEDIA_EJECT"

    .line 24
    .line 25
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    const-string v3, "android.intent.action.MEDIA_UNMOUNTED"

    .line 32
    .line 33
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    const-string v3, "android.intent.action.UMS_CONNECTED"

    .line 40
    .line 41
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    :cond_0
    if-eqz p2, :cond_1

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1}, Lׅ/o11;->Х()Lׅ/m22;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v3, p1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    if-lt v3, v1, :cond_1

    .line 66
    .line 67
    if-eqz p2, :cond_1

    .line 68
    .line 69
    iget-object v0, v0, Lׅ/m22;->у:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-static {v2, v0, v3, p2}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_1

    .line 80
    .line 81
    const/4 p2, 0x2

    .line 82
    invoke-static {p1, v1, v2, p2}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void

    .line 86
    :pswitch_0
    iget-object p1, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 87
    .line 88
    const p2, 0x7f0d015c

    .line 89
    .line 90
    .line 91
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const p2, 0x7f0d003c

    .line 96
    .line 97
    .line 98
    const/4 v3, 0x0

    .line 99
    invoke-interface {p1, p2, v2, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    sget-object p1, Lׅ/p20;->v0:Lׅ/mt1;

    .line 103
    .line 104
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 105
    .line 106
    if-eqz p1, :cond_3

    .line 107
    .line 108
    sget-object p1, Lׅ/p20;->t0:Lׅ/mt1;

    .line 109
    .line 110
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 111
    .line 112
    if-eqz p1, :cond_3

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f()J

    .line 115
    .line 116
    .line 117
    move-result-wide p1

    .line 118
    const-wide/16 v3, 0x0

    .line 119
    .line 120
    cmp-long v5, p1, v3

    .line 121
    .line 122
    if-lez v5, :cond_3

    .line 123
    .line 124
    iget-object p1, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 125
    .line 126
    invoke-virtual {p1}, Lׅ/zz0;->А()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    const-string p2, "mount event"

    .line 131
    .line 132
    const-string v3, "PlayerServiceCore"

    .line 133
    .line 134
    if-eqz p1, :cond_2

    .line 135
    .line 136
    const-string p1, "IGNORED resume_on_mount in phone"

    .line 137
    .line 138
    invoke-static {v1, v3, p2, p1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_2
    :try_start_0
    const-string p1, "RESUME resume_on_mount"

    .line 143
    .line 144
    invoke-static {v1, v3, p2, p1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string p1, "mountReceiver"

    .line 148
    .line 149
    invoke-virtual {v0, v2, v2, p1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b(ZZLjava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 150
    .line 151
    .line 152
    goto :goto_0

    .line 153
    :catchall_0
    move-exception p1

    .line 154
    const-string p2, ""

    .line 155
    .line 156
    invoke-static {v3, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 157
    .line 158
    .line 159
    :cond_3
    :goto_0
    return-void

    .line 160
    nop

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
