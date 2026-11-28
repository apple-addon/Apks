.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# instance fields
.field private handler:LG6/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 5
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;->allocate()V

    return-void
.end method

.method public constructor <init>(LG6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;->handler:LG6/a;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;->allocate()V

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;)V
    .locals 10
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;->handler:LG6/a;

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    if-eqz p1, :cond_8

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventNative;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_8

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventNative;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventNative;->eventType()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Lw6/c$a;->a(I)Lw6/c$a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lw6/c$a;->REVISION_NUMBER_UPDATE:Lw6/c$a;

    .line 26
    .line 27
    if-ne v0, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEventSRef;->castToRevisionNumberUpdateEvent(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEventSRef;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent;->oldRevisionNumber()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    int-to-long v2, v0

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent;->newRevisionNumber()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    int-to-long v4, v0

    .line 51
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent;->lastCloudSyncDate()J

    .line 56
    .line 57
    .line 58
    move-result-wide v6

    .line 59
    new-instance v1, Lw6/a;

    .line 60
    .line 61
    invoke-direct/range {v1 .. v7}, Lw6/a;-><init>(JJJ)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    sget-object v1, Lw6/c$a;->ENTITY_CHANGE_EVENT:Lw6/c$a;

    .line 69
    .line 70
    if-ne v0, v1, :cond_1

    .line 71
    .line 72
    invoke-static {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef;->castToEntityChangeEvent(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;->error()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->getMediaErrorCode()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;->result()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult$CloudEntityChangeResult;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult$CloudEntityChangeResult;->getCloudCommandID()J

    .line 96
    .line 97
    .line 98
    move-result-wide v0

    .line 99
    new-instance p1, Lw6/b;

    .line 100
    .line 101
    invoke-direct {p1, v0, v1}, Lw6/b;-><init>(J)V

    .line 102
    .line 103
    .line 104
    :goto_0
    move-object v1, p1

    .line 105
    goto :goto_1

    .line 106
    :cond_1
    sget-object v1, Lw6/c$a;->FORCE_REFRESH:Lw6/c$a;

    .line 107
    .line 108
    if-ne v0, v1, :cond_2

    .line 109
    .line 110
    invoke-static {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef;->castToEntityChangeEvent(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;->eventType()I

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEventSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;->result()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult$CloudEntityChangeResult;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult$CloudEntityChangeResult;->getCloudCommandID()J

    .line 130
    .line 131
    .line 132
    move-result-wide v1

    .line 133
    new-instance p1, Lw6/b;

    .line 134
    .line 135
    invoke-direct {p1, v1, v2}, Lw6/b;-><init>(J)V

    .line 136
    .line 137
    .line 138
    iput-object v0, p1, Lw6/c;->a:Lw6/c$a;

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_2
    const/4 v1, 0x0

    .line 142
    :goto_1
    if-eqz v1, :cond_8

    .line 143
    .line 144
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;->handler:LG6/a;

    .line 145
    .line 146
    check-cast p0, LA6/i;

    .line 147
    .line 148
    iget-object p0, p0, LA6/i;->b:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 151
    .line 152
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    iget-object p1, v1, Lw6/c;->a:Lw6/c$a;

    .line 156
    .line 157
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    iget-object p1, v1, Lw6/c;->a:Lw6/c$a;

    .line 161
    .line 162
    sget-object v0, Lw6/c$a;->ENTITY_CHANGE_EVENT:Lw6/c$a;

    .line 163
    .line 164
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->r:LXh/b;

    .line 165
    .line 166
    if-eq p1, v0, :cond_7

    .line 167
    .line 168
    sget-object v0, Lw6/c$a;->FORCE_REFRESH:Lw6/c$a;

    .line 169
    .line 170
    if-ne p1, v0, :cond_3

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_3
    move-object p1, v1

    .line 174
    check-cast p1, Lw6/a;

    .line 175
    .line 176
    iget-wide v3, p1, Lw6/a;->c:J

    .line 177
    .line 178
    iget-wide v5, p1, Lw6/a;->b:J

    .line 179
    .line 180
    cmp-long v0, v3, v5

    .line 181
    .line 182
    if-lez v0, :cond_4

    .line 183
    .line 184
    const/4 v0, 0x1

    .line 185
    goto :goto_2

    .line 186
    :cond_4
    const/4 v0, 0x0

    .line 187
    :goto_2
    iget-object v5, p0, Lcom/apple/android/medialibrary/library/a;->l:Ljava/util/concurrent/atomic/AtomicLong;

    .line 188
    .line 189
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 190
    .line 191
    .line 192
    move-result-wide v6

    .line 193
    const-wide/16 v8, 0x0

    .line 194
    .line 195
    cmp-long v6, v6, v8

    .line 196
    .line 197
    if-eqz v6, :cond_5

    .line 198
    .line 199
    if-eqz v0, :cond_6

    .line 200
    .line 201
    :cond_5
    invoke-virtual {v5, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 202
    .line 203
    .line 204
    iget-object v5, p0, Lcom/apple/android/medialibrary/library/a;->c:Landroid/content/Context;

    .line 205
    .line 206
    invoke-static {v5}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    iget-object v5, v5, LL6/a;->a:Landroid/content/SharedPreferences;

    .line 211
    .line 212
    invoke-interface {v5}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    const-string v6, "cloud_revision"

    .line 217
    .line 218
    invoke-interface {v5, v6, v3, v4}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 223
    .line 224
    .line 225
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->m:Ljava/util/concurrent/atomic/AtomicLong;

    .line 226
    .line 227
    iget-wide v3, p1, Lw6/a;->d:J

    .line 228
    .line 229
    invoke-virtual {p0, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 230
    .line 231
    .line 232
    :cond_6
    invoke-virtual {v2}, LXh/b;->p()Z

    .line 233
    .line 234
    .line 235
    if-eqz v0, :cond_8

    .line 236
    .line 237
    invoke-virtual {v2}, LXh/b;->p()Z

    .line 238
    .line 239
    .line 240
    move-result p0

    .line 241
    if-eqz p0, :cond_8

    .line 242
    .line 243
    invoke-virtual {v2, v1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :cond_7
    :goto_3
    move-object p0, v1

    .line 248
    check-cast p0, Lw6/b;

    .line 249
    .line 250
    invoke-virtual {v2}, LXh/b;->p()Z

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2}, LXh/b;->p()Z

    .line 254
    .line 255
    .line 256
    move-result p0

    .line 257
    if-eqz p0, :cond_8

    .line 258
    .line 259
    invoke-virtual {v2, v1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    :cond_8
    return-void
.end method
