.class Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/HLSTransferFileHelper;->registerSmartLinkEventListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/HLSTransferFileHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/HLSTransferFileHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;->this$0:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSendFileDatas(II)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;->this$0:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mHLSendFilePath:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object p1, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i:[Ljava/lang/String;

    .line 13
    .line 14
    array-length p2, p1

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-ge v0, p2, :cond_4

    .line 17
    .line 18
    aget-object v1, p1, v0

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;->this$0:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 21
    .line 22
    iget-object v2, v2, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mHLSendFilePath:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingUri()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-nez p2, :cond_4

    .line 47
    .line 48
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->getPlayingCoverPath(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iget-object v0, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;->this$0:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 53
    .line 54
    iget-object v0, v0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mHLSendFilePath:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_4

    .line 61
    .line 62
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p2, p1}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    new-instance v0, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string v1, "[HL-"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 81
    .line 82
    .line 83
    move-result-wide v1

    .line 84
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v1, "]"

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 100
    .line 101
    new-instance v1, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v2, "tag-n debug 10-27 onSendFileDatas() audioPath:"

    .line 107
    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    if-eqz p2, :cond_1

    .line 122
    .line 123
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-nez v0, :cond_1

    .line 128
    .line 129
    invoke-virtual {p2, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1, p2}, LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 137
    .line 138
    .line 139
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;->this$0:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 140
    .line 141
    invoke-static {p1}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->access$000(Lcom/auraudio/music/helpers/HLSTransferFileHelper;)Landroid/app/Activity;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    if-nez p1, :cond_2

    .line 146
    .line 147
    return-void

    .line 148
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;->this$0:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 149
    .line 150
    invoke-static {p1}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->access$000(Lcom/auraudio/music/helpers/HLSTransferFileHelper;)Landroid/app/Activity;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    new-instance p2, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1$1;

    .line 155
    .line 156
    invoke-direct {p2, p0}, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1$1;-><init>(Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 160
    .line 161
    .line 162
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    new-instance p2, LH4/D;

    .line 167
    .line 168
    sget-object v0, LH4/D;->w:Ljava/lang/String;

    .line 169
    .line 170
    const/4 v1, -0x1

    .line 171
    invoke-direct {p2, v0, v1}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    new-instance p2, LJ4/r;

    .line 182
    .line 183
    sget v0, LJ4/r;->c:I

    .line 184
    .line 185
    invoke-direct {p2, v0}, LJ4/r;-><init>(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 193
    .line 194
    goto/16 :goto_0

    .line 195
    .line 196
    :cond_4
    :goto_1
    return-void
.end method

.method public onSendFileInit(ILjava/lang/String;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;->this$0:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 2
    .line 3
    iput-object p2, p1, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mUuid:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/hiby/music/smartlink/server/JNIManager;->getTransferPathInUUID(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iput-object p2, p1, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mHLSendFilePath:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method
