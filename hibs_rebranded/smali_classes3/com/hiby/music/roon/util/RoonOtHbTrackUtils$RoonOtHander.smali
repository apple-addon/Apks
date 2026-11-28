.class Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RoonOtHander"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget p1, p1, Landroid/os/Message;->what:I

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :pswitch_0
    const-string p1, "sample_type"

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v1, "bits"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const-string v2, "sample_rate"

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const-string v3, "channnels"

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-static {v3, p1, v1, v2, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$800(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Ljava/lang/String;III)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :pswitch_1
    const-string p1, "loop"

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string v1, "play_state"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "shuffles_tate"

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v2, p1, v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$700(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Ljava/lang/String;Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_2
    const-string p1, "music_message_posiiton"

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0, p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$600(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;I)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :pswitch_3
    const-string p1, "music_icon_data"

    .line 85
    .line 86
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const-string v1, "music_icon_dalalength"

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    const-string v2, "music_icon_type"

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-static {v2, p1, v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$500(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;[BILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :pswitch_4
    const-string p1, "music_message_name"

    .line 111
    .line 112
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const-string v1, "music_message_artist"

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    const-string v2, "music_message_album"

    .line 123
    .line 124
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    const-string v3, "muisc_message_length"

    .line 129
    .line 130
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-static {v3, p1, v1, v2, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$400(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :pswitch_5
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$300(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :pswitch_6
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-static {p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$200(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V

    .line 155
    .line 156
    .line 157
    :goto_0
    return-void

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x3e8
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
