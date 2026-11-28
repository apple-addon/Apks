.class Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->startWifiTransferServer()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 7
    .param p1    # Lja/D;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Landroid/app/Activity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lcom/hiby/music/sdk/Util;->getDeviceName(Landroid/content/Context;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "deviceName"

    .line 17
    .line 18
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "version"

    .line 22
    .line 23
    const-string v1, "1.2"

    .line 24
    .line 25
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    new-instance v0, Lorg/json/JSONObject;

    .line 29
    .line 30
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string v0, "UTF-8"

    .line 38
    .line 39
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->isClosed()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 68
    .line 69
    new-instance v1, Ljava/net/DatagramSocket;

    .line 70
    .line 71
    invoke-direct {v1}, Ljava/net/DatagramSocket;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$102(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Ljava/net/DatagramSocket;)Ljava/net/DatagramSocket;

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const/16 v1, 0x7d0

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 89
    .line 90
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const/4 v1, 0x1

    .line 95
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V

    .line 96
    .line 97
    .line 98
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->getWifiIpAddress()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :cond_2
    const/4 v1, 0x0

    .line 105
    :goto_0
    const/4 v2, 0x0

    .line 106
    :try_start_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-ge v1, v3, :cond_4

    .line 111
    .line 112
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    check-cast v3, Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_3

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_3
    iget-object v4, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 126
    .line 127
    invoke-static {v4, v3}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-static {v3}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    new-instance v4, Ljava/net/DatagramPacket;

    .line 136
    .line 137
    array-length v5, p1

    .line 138
    const/16 v6, 0x112f

    .line 139
    .line 140
    invoke-direct {v4, p1, v5, v3, v6}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    .line 141
    .line 142
    .line 143
    iget-object v3, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 144
    .line 145
    invoke-static {v3}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v3, v4}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 150
    .line 151
    .line 152
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :catchall_0
    move-exception p1

    .line 156
    goto :goto_3

    .line 157
    :cond_4
    const-wide/16 v3, 0x3e8

    .line 158
    .line 159
    :try_start_1
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 160
    .line 161
    .line 162
    :try_start_2
    invoke-static {}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$300()Loa/c;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    if-eqz v1, :cond_5

    .line 167
    .line 168
    invoke-static {}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$300()Loa/c;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-interface {v1}, Loa/c;->isDisposed()Z

    .line 173
    .line 174
    .line 175
    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 176
    if-eqz v1, :cond_2

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :catch_0
    nop

    .line 180
    :cond_5
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 181
    .line 182
    invoke-static {p1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    if-eqz p1, :cond_6

    .line 187
    .line 188
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 189
    .line 190
    invoke-static {p1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {p1}, Ljava/net/DatagramSocket;->isClosed()Z

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    if-nez p1, :cond_6

    .line 199
    .line 200
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 201
    .line 202
    invoke-static {p1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {p1}, Ljava/net/DatagramSocket;->close()V

    .line 207
    .line 208
    .line 209
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 210
    .line 211
    invoke-static {p1, v2}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$102(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Ljava/net/DatagramSocket;)Ljava/net/DatagramSocket;

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 216
    .line 217
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    if-eqz v0, :cond_7

    .line 222
    .line 223
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 224
    .line 225
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->isClosed()Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-nez v0, :cond_7

    .line 234
    .line 235
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 236
    .line 237
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    .line 242
    .line 243
    .line 244
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 245
    .line 246
    invoke-static {v0, v2}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->access$102(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Ljava/net/DatagramSocket;)Ljava/net/DatagramSocket;

    .line 247
    .line 248
    .line 249
    throw p1
.end method
