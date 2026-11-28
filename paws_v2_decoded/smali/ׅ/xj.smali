.class public final Lׅ/xj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:Z

.field public final synthetic B:I

.field public final X:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/xj;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/xj;->X:Ljava/lang/Object;

    iput-boolean p2, p0, Lׅ/xj;->A:Z

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/xj;->B:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/xj;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lׅ/xj;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/xj;->X:Ljava/lang/Object;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v2, Lcom/maxmpz/widget/list/PowerList;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/view/View;->isAccessibilityFocused()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x1000

    .line 18
    .line 19
    invoke-static {v0}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v2, v0}, Landroid/view/View;->sendAccessibilityEventUnchecked(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {v2, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    iput-boolean v1, p0, Lׅ/xj;->A:Z

    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    iget-boolean v0, p0, Lׅ/xj;->A:Z

    .line 33
    .line 34
    check-cast v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 35
    .line 36
    iget-object v3, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О:Lcom/maxmpz/widget/StateBus;

    .line 37
    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    invoke-interface {v3}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object v3, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->O:Lcom/maxmpz/widget/MsgBus;

    .line 48
    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 52
    .line 53
    .line 54
    :cond_2
    iget-object v3, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Р:Lׅ/vb1;

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    const/4 v5, 0x0

    .line 58
    if-eqz v3, :cond_5

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K()Lorg/json/JSONObject;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-static {}, Lׅ/vp0;->x()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3}, Lׅ/vb1;->o()Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    if-nez v7, :cond_3

    .line 72
    .line 73
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    new-instance v7, Lׅ/cg2;

    .line 78
    .line 79
    invoke-direct {v7, v3, v6, v4}, Lׅ/cg2;-><init>(Lׅ/vb1;Lorg/json/JSONObject;I)V

    .line 80
    .line 81
    .line 82
    invoke-static {v7}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 83
    .line 84
    .line 85
    :goto_0
    iget-object v6, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->p:Lׅ/ak;

    .line 86
    .line 87
    if-eqz v6, :cond_4

    .line 88
    .line 89
    invoke-static {}, Lׅ/vp0;->x()V

    .line 90
    .line 91
    .line 92
    iget-object v3, v3, Lׅ/vb1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 93
    .line 94
    invoke-virtual {v3, v6}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    iput-object v5, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->p:Lׅ/ak;

    .line 98
    .line 99
    :cond_4
    iput-object v5, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Р:Lׅ/vb1;

    .line 100
    .line 101
    :cond_5
    iget-object v3, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 102
    .line 103
    const-string v6, ""

    .line 104
    .line 105
    const-string v7, "CcPluginService"

    .line 106
    .line 107
    if-eqz v3, :cond_9

    .line 108
    .line 109
    invoke-static {}, Lׅ/vp0;->x()V

    .line 110
    .line 111
    .line 112
    iget-object v3, v3, Lׅ/qj;->А:Lׅ/ao1;

    .line 113
    .line 114
    iget-object v8, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р:Lׅ/z4;

    .line 115
    .line 116
    if-eqz v8, :cond_6

    .line 117
    .line 118
    invoke-virtual {v3, v8}, Lׅ/ao1;->х(Lׅ/z4;)V

    .line 119
    .line 120
    .line 121
    iput-object v5, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р:Lׅ/z4;

    .line 122
    .line 123
    :cond_6
    invoke-virtual {v3}, Lׅ/ao1;->А()Lׅ/rj;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    if-eqz v8, :cond_9

    .line 128
    .line 129
    :try_start_0
    const-string v9, "urn:x-cast:com.maxmpz.audioplayer"

    .line 130
    .line 131
    invoke-static {}, Lׅ/vp0;->x()V

    .line 132
    .line 133
    .line 134
    iget-object v10, v8, Lׅ/rj;->y:Lׅ/hi2;

    .line 135
    .line 136
    if-eqz v10, :cond_7

    .line 137
    .line 138
    invoke-virtual {v10, v9}, Lׅ/hi2;->у(Ljava/lang/String;)Lׅ/ew0;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :catch_0
    move-exception v9

    .line 143
    invoke-static {v7, v6, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 144
    .line 145
    .line 146
    :cond_7
    :goto_1
    iget-object v9, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->h:Lׅ/bk;

    .line 147
    .line 148
    if-eqz v9, :cond_8

    .line 149
    .line 150
    :try_start_1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 151
    .line 152
    .line 153
    iget-object v8, v8, Lׅ/rj;->A:Ljava/util/HashSet;

    .line 154
    .line 155
    invoke-virtual {v8, v9}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :catch_1
    move-exception v8

    .line 160
    invoke-static {v7, v6, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 161
    .line 162
    .line 163
    :goto_2
    iput-object v5, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->h:Lׅ/bk;

    .line 164
    .line 165
    :cond_8
    if-nez v0, :cond_9

    .line 166
    .line 167
    invoke-virtual {v3, v4}, Lׅ/ao1;->B(Z)V

    .line 168
    .line 169
    .line 170
    :cond_9
    iput-object v5, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->h:Lׅ/bk;

    .line 171
    .line 172
    if-nez v0, :cond_a

    .line 173
    .line 174
    iget-object v0, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 175
    .line 176
    const v3, 0x7f0d03d8

    .line 177
    .line 178
    .line 179
    const/4 v4, 0x5

    .line 180
    invoke-interface {v0, v3, v4, v1, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_a
    iget-object v0, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->g:Landroid/net/wifi/WifiManager$WifiLock;

    .line 184
    .line 185
    if-eqz v0, :cond_b

    .line 186
    .line 187
    :try_start_2
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 188
    .line 189
    .line 190
    goto :goto_3

    .line 191
    :catchall_0
    move-exception v0

    .line 192
    invoke-static {v7, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 193
    .line 194
    .line 195
    :goto_3
    iput-object v5, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->g:Landroid/net/wifi/WifiManager$WifiLock;

    .line 196
    .line 197
    :cond_b
    return-void

    .line 198
    nop

    .line 199
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
