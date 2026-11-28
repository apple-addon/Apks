.class public final Lׅ/j51;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final synthetic B:Lcom/auris/audioplayer/player/PlayerServiceCore;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/player/PlayerServiceCore;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/j51;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/j51;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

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
    .locals 5

    .line 1
    iget p1, p0, Lׅ/j51;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/j51;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 7
    .line 8
    iget-object p1, p1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v1, "android.intent.action.MEDIA_EJECT"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    const-string v1, "android.intent.action.MEDIA_UNMOUNTED"

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    const-string v1, "android.intent.action.UMS_CONNECTED"

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    :cond_0
    if-eqz p2, :cond_1

    .line 46
    .line 47
    invoke-virtual {p2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p1}, Lׅ/p21;->Х()Lׅ/z22;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    const/4 v2, 0x1

    .line 64
    if-lt v1, v2, :cond_1

    .line 65
    .line 66
    if-eqz p2, :cond_1

    .line 67
    .line 68
    iget-object v0, v0, Lׅ/z22;->у:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    const/4 v3, 0x0

    .line 75
    invoke-static {v3, v0, v1, p2}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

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
    invoke-static {p1, v2, v3, p2}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void

    .line 86
    :pswitch_0
    const-string p1, "PlayerServiceCore"

    .line 87
    .line 88
    iget-object p2, p0, Lׅ/j51;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 89
    .line 90
    iget-object p2, p2, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 91
    .line 92
    const v0, 0x7f0d015c

    .line 93
    .line 94
    .line 95
    invoke-static {p2, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    const/4 v0, 0x0

    .line 100
    const v1, 0x7f0d003c

    .line 101
    .line 102
    .line 103
    const/4 v2, 0x0

    .line 104
    invoke-interface {p2, v1, v2, v2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    sget-object p2, Lׅ/b40;->u0:Lׅ/xu1;

    .line 108
    .line 109
    iget-boolean p2, p2, Lׅ/ih;->А:Z

    .line 110
    .line 111
    if-eqz p2, :cond_2

    .line 112
    .line 113
    sget-object p2, Lׅ/b40;->s0:Lׅ/xu1;

    .line 114
    .line 115
    iget-boolean p2, p2, Lׅ/ih;->А:Z

    .line 116
    .line 117
    if-eqz p2, :cond_2

    .line 118
    .line 119
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 120
    .line 121
    .line 122
    move-result-wide v0

    .line 123
    sget-wide v3, Lׅ/cm2;->Р:J

    .line 124
    .line 125
    sub-long/2addr v0, v3

    .line 126
    const-wide/16 v3, 0x7530

    .line 127
    .line 128
    cmp-long p2, v0, v3

    .line 129
    .line 130
    if-gtz p2, :cond_2

    .line 131
    .line 132
    :try_start_0
    const-string p2, "mount event"

    .line 133
    .line 134
    const-string v0, "RESUME resume_on_mount"

    .line 135
    .line 136
    const/4 v1, 0x1

    .line 137
    invoke-static {v1, p1, p2, v0}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object p2, p0, Lׅ/j51;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 141
    .line 142
    const-string v0, "mountReceiver"

    .line 143
    .line 144
    invoke-virtual {p2, v2, v2, v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->с(ZZLjava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :catchall_0
    move-exception p2

    .line 149
    const-string v0, ""

    .line 150
    .line 151
    invoke-static {p1, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 152
    .line 153
    .line 154
    :cond_2
    :goto_0
    return-void

    .line 155
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
