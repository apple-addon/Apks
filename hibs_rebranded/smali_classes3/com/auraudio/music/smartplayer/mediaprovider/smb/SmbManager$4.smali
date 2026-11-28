.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$5;->$SwitchMap$com$hiby$music$smartplayer$mediaprovider$smb$SmbManager$SmbMessage:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :pswitch_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)Ljava/lang/Exception;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_0

    .line 30
    .line 31
    :pswitch_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 36
    .line 37
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_status_not_a_directory:I

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :pswitch_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 57
    .line 58
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_status_bad_network_name:I

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :pswitch_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 78
    .line 79
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_v1_not_supported:I

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_0

    .line 93
    .line 94
    :pswitch_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 99
    .line 100
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_status_request_not_accepted:I

    .line 105
    .line 106
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_0

    .line 114
    .line 115
    :pswitch_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 120
    .line 121
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_connection_failed:I

    .line 126
    .line 127
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :pswitch_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v1, "TIMEOUT"

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :pswitch_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 150
    .line 151
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_pwd_err:I

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    :pswitch_8
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    const-string v1, "LOGIN FAILED"

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :pswitch_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 179
    .line 180
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_unknown_err:I

    .line 185
    .line 186
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :pswitch_a
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 199
    .line 200
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_connect_refused:I

    .line 205
    .line 206
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    goto :goto_0

    .line 214
    :pswitch_b
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 219
    .line 220
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->smb_no_permission:I

    .line 225
    .line 226
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 234
    .line 235
    if-eqz v0, :cond_0

    .line 236
    .line 237
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 238
    .line 239
    .line 240
    :cond_0
    return-void

    .line 241
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_7
        :pswitch_7
        :pswitch_8
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onProgress(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onProgress(Ljava/util/Map;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onSuccess(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
