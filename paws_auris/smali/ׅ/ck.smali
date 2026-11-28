.class public final Lׅ/ck;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:Z

.field public final synthetic B:I

.field public final X:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/output/cc/CcPluginService;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/ck;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ck;->X:Ljava/lang/Object;

    iput-boolean p2, p0, Lׅ/ck;->A:Z

    return-void
.end method

.method public constructor <init>(Lcom/auris/widget/list/PowerList;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/ck;->B:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ck;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/ck;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ck;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/auris/widget/list/PowerList;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->isAccessibilityFocused()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/16 v1, 0x1000

    .line 17
    .line 18
    invoke-static {v1}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->sendAccessibilityEventUnchecked(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {v0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-boolean v0, p0, Lׅ/ck;->A:Z

    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    iget-boolean v0, p0, Lׅ/ck;->A:Z

    .line 33
    .line 34
    iget-object v1, p0, Lׅ/ck;->X:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lcom/auris/audioplayer/output/cc/CcPluginService;

    .line 37
    .line 38
    iget-object v2, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->О:Lcom/auris/widget/StateBus;

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    invoke-interface {v2}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v2, v1}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object v2, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->O:Lcom/auris/widget/MsgBus;

    .line 50
    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    invoke-interface {v2, v1}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object v2, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->Р:Lׅ/hd1;

    .line 57
    .line 58
    const/4 v3, 0x0

    .line 59
    if-eqz v2, :cond_5

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/auris/audioplayer/output/cc/CcPluginService;->K()Lorg/json/JSONObject;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-static {}, Lׅ/uh;->у()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Lׅ/hd1;->o()Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-nez v5, :cond_3

    .line 73
    .line 74
    invoke-static {}, Lׅ/hd1;->О()Lׅ/vx1;

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    new-instance v5, Lׅ/qg2;

    .line 79
    .line 80
    const/4 v6, 0x1

    .line 81
    invoke-direct {v5, v2, v4, v6}, Lׅ/qg2;-><init>(Lׅ/hd1;Lorg/json/JSONObject;I)V

    .line 82
    .line 83
    .line 84
    invoke-static {v5}, Lׅ/hd1;->C(Lׅ/ei2;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    iget-object v4, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->p:Lׅ/fk;

    .line 88
    .line 89
    if-eqz v4, :cond_4

    .line 90
    .line 91
    invoke-static {}, Lׅ/uh;->у()V

    .line 92
    .line 93
    .line 94
    iget-object v2, v2, Lׅ/hd1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 95
    .line 96
    invoke-virtual {v2, v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    iput-object v3, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->p:Lׅ/fk;

    .line 100
    .line 101
    :cond_4
    iput-object v3, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->Р:Lׅ/hd1;

    .line 102
    .line 103
    :cond_5
    iget-object v2, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->H:Lׅ/vj;

    .line 104
    .line 105
    const-string v4, ""

    .line 106
    .line 107
    const-string v5, "CcPluginService"

    .line 108
    .line 109
    if-eqz v2, :cond_9

    .line 110
    .line 111
    invoke-static {}, Lׅ/uh;->у()V

    .line 112
    .line 113
    .line 114
    iget-object v2, v2, Lׅ/vj;->А:Lׅ/np1;

    .line 115
    .line 116
    iget-object v6, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->р:Lׅ/c5;

    .line 117
    .line 118
    if-eqz v6, :cond_6

    .line 119
    .line 120
    invoke-virtual {v2, v6}, Lׅ/np1;->х(Lׅ/c5;)V

    .line 121
    .line 122
    .line 123
    iput-object v3, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->р:Lׅ/c5;

    .line 124
    .line 125
    :cond_6
    invoke-virtual {v2}, Lׅ/np1;->А()Lׅ/wj;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    if-eqz v6, :cond_9

    .line 130
    .line 131
    :try_start_0
    const-string v7, "urn:x-cast:com.auris.audioplayer"

    .line 132
    .line 133
    invoke-static {}, Lׅ/uh;->у()V

    .line 134
    .line 135
    .line 136
    iget-object v8, v6, Lׅ/wj;->y:Lׅ/ui2;

    .line 137
    .line 138
    if-eqz v8, :cond_7

    .line 139
    .line 140
    invoke-virtual {v8, v7}, Lׅ/ui2;->у(Ljava/lang/String;)Lׅ/kx0;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :catch_0
    move-exception v7

    .line 145
    invoke-static {v5, v4, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 146
    .line 147
    .line 148
    :cond_7
    :goto_1
    iget-object v7, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->h:Lׅ/gk;

    .line 149
    .line 150
    if-eqz v7, :cond_8

    .line 151
    .line 152
    :try_start_1
    invoke-static {}, Lׅ/uh;->у()V

    .line 153
    .line 154
    .line 155
    iget-object v6, v6, Lׅ/wj;->A:Ljava/util/HashSet;

    .line 156
    .line 157
    invoke-virtual {v6, v7}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :catch_1
    move-exception v6

    .line 162
    invoke-static {v5, v4, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 163
    .line 164
    .line 165
    :goto_2
    iput-object v3, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->h:Lׅ/gk;

    .line 166
    .line 167
    :cond_8
    if-nez v0, :cond_9

    .line 168
    .line 169
    const/4 v6, 0x1

    .line 170
    invoke-virtual {v2, v6}, Lׅ/np1;->B(Z)V

    .line 171
    .line 172
    .line 173
    :cond_9
    iput-object v3, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->h:Lׅ/gk;

    .line 174
    .line 175
    if-nez v0, :cond_a

    .line 176
    .line 177
    iget-object v0, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->о:Lcom/auris/widget/MsgBus;

    .line 178
    .line 179
    const/4 v2, 0x5

    .line 180
    const/4 v6, 0x0

    .line 181
    const v7, 0x7f0d03d8

    .line 182
    .line 183
    .line 184
    invoke-interface {v0, v7, v2, v6, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_a
    iget-object v0, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->g:Landroid/net/wifi/WifiManager$WifiLock;

    .line 188
    .line 189
    if-eqz v0, :cond_b

    .line 190
    .line 191
    :try_start_2
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :catchall_0
    move-exception v0

    .line 196
    invoke-static {v5, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 197
    .line 198
    .line 199
    :goto_3
    iput-object v3, v1, Lcom/auris/audioplayer/output/cc/CcPluginService;->g:Landroid/net/wifi/WifiManager$WifiLock;

    .line 200
    .line 201
    :cond_b
    return-void

    .line 202
    nop

    .line 203
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
