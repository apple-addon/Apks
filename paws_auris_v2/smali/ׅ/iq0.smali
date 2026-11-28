.class public final Lׅ/iq0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/ul0;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/String;

.field public final synthetic x:Lׅ/ul0;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/iq0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/iq0;->x:Lׅ/ul0;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/iq0;->A:Lׅ/ul0;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/iq0;->X:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p4, p0, Lׅ/iq0;->y:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lׅ/iq0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/iq0;->A:Lׅ/ul0;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/os/Messenger;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lׅ/iq0;->x:Lׅ/ul0;

    .line 17
    .line 18
    iget-object v2, v1, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lׅ/kq0;

    .line 21
    .line 22
    iget-object v2, v2, Lׅ/kq0;->y:Lׅ/h9;

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lׅ/xp0;

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v1, "getMediaItem for callback that isn\'t registered id="

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lׅ/iq0;->X:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "MBServiceCompat"

    .line 49
    .line 50
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_0
    iget-object v1, v1, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, Lׅ/kq0;

    .line 57
    .line 58
    iget-object v2, p0, Lׅ/iq0;->y:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, Landroid/support/v4/os/ResultReceiver;

    .line 61
    .line 62
    iput-object v0, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 63
    .line 64
    const/4 v0, 0x2

    .line 65
    and-int/2addr v0, v0

    .line 66
    const/4 v3, 0x0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    const/4 v0, -0x1

    .line 70
    invoke-virtual {v2, v0, v3}, Landroid/support/v4/os/ResultReceiver;->B(ILandroid/os/Bundle;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    new-instance v0, Landroid/os/Bundle;

    .line 75
    .line 76
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v4, "media_item"

    .line 80
    .line 81
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 82
    .line 83
    .line 84
    const/4 v4, 0x0

    .line 85
    invoke-virtual {v2, v4, v0}, Landroid/support/v4/os/ResultReceiver;->B(ILandroid/os/Bundle;)V

    .line 86
    .line 87
    .line 88
    :goto_0
    iput-object v3, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 89
    .line 90
    :goto_1
    return-void

    .line 91
    :pswitch_0
    iget-object v0, p0, Lׅ/iq0;->A:Lׅ/ul0;

    .line 92
    .line 93
    iget-object v0, v0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, Landroid/os/Messenger;

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v1, p0, Lׅ/iq0;->x:Lׅ/ul0;

    .line 102
    .line 103
    iget-object v2, v1, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v2, Lׅ/kq0;

    .line 106
    .line 107
    iget-object v2, v2, Lׅ/kq0;->y:Lׅ/h9;

    .line 108
    .line 109
    invoke-virtual {v2, v0}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Lׅ/xp0;

    .line 114
    .line 115
    const-string v2, "MBServiceCompat"

    .line 116
    .line 117
    iget-object v3, p0, Lׅ/iq0;->X:Ljava/lang/String;

    .line 118
    .line 119
    if-nez v0, :cond_2

    .line 120
    .line 121
    new-instance v0, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string v1, "removeSubscription for callback that isn\'t registered id="

    .line 124
    .line 125
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_2
    iget-object v0, v0, Lׅ/xp0;->X:Ljava/util/HashMap;

    .line 140
    .line 141
    iget-object v1, v1, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v1, Lׅ/kq0;

    .line 144
    .line 145
    iget-object v4, p0, Lׅ/iq0;->y:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v4, Landroid/os/IBinder;

    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    const/4 v5, 0x0

    .line 153
    const/4 v6, 0x1

    .line 154
    const/4 v7, 0x0

    .line 155
    if-nez v4, :cond_4

    .line 156
    .line 157
    :try_start_0
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 161
    if-eqz v0, :cond_3

    .line 162
    .line 163
    const/4 v5, 0x1

    .line 164
    :cond_3
    :goto_2
    iput-object v7, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :catchall_0
    move-exception v0

    .line 168
    goto :goto_6

    .line 169
    :cond_4
    :try_start_1
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    check-cast v8, Ljava/util/List;

    .line 174
    .line 175
    if-eqz v8, :cond_3

    .line 176
    .line 177
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    :cond_5
    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 182
    .line 183
    .line 184
    move-result v10

    .line 185
    if-eqz v10, :cond_6

    .line 186
    .line 187
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v10

    .line 191
    check-cast v10, Lׅ/p21;

    .line 192
    .line 193
    iget-object v10, v10, Lׅ/p21;->В:Ljava/lang/Object;

    .line 194
    .line 195
    if-ne v4, v10, :cond_5

    .line 196
    .line 197
    invoke-interface {v9}, Ljava/util/Iterator;->remove()V

    .line 198
    .line 199
    .line 200
    const/4 v5, 0x1

    .line 201
    goto :goto_3

    .line 202
    :cond_6
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    if-nez v4, :cond_3

    .line 207
    .line 208
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :goto_4
    if-nez v5, :cond_7

    .line 213
    .line 214
    new-instance v0, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    const-string v1, "removeSubscription called for "

    .line 217
    .line 218
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v1, " which is not subscribed"

    .line 225
    .line 226
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    :cond_7
    :goto_5
    return-void

    .line 237
    :goto_6
    iput-object v7, v1, Lׅ/kq0;->K:Lׅ/xp0;

    .line 238
    .line 239
    throw v0

    .line 240
    nop

    .line 241
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
