.class public Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/reactivestreams/Subscriber;
.implements LS5/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lorg/reactivestreams/Subscriber<",
        "TT;>;",
        "LS5/a;"
    }
.end annotation


# static fields
.field private static final HTTP_BAD_REQUEST:I = 0x190

.field private static final HTTP_FORBIDDEN:I = 0x193

.field private static final HTTP_INTERNAL_SERVER_ERROR:I = 0x1f4

.field private static final HTTP_NOT_FOUND:I = 0x194

.field private static final HTTP_TIMEOUT:I = 0x198

.field private static final MSG_BAD_REQUEST:Ljava/lang/String; = "\u8bf7\u6c42\u53c2\u6570\u9519\u8bef"

.field private static final MSG_FORBIDDEN:Ljava/lang/String; = "\u670d\u52a1\u5668\u62d2\u7edd\u8bf7\u6c42"

.field private static final MSG_NETWORK_CONNECTION_ERROR:Ljava/lang/String; = "\u7f51\u7edc\u8fde\u63a5\u4e0d\u53ef\u7528\uff0c\u8bf7\u68c0\u67e5\u6216\u7a0d\u540e\u91cd\u8bd5"

.field private static final MSG_NETWORK_ERROR:Ljava/lang/String; = "\u7f51\u7edc\u9519\u8bef"

.field private static final MSG_NOT_FOUND:Ljava/lang/String; = "\u8bbf\u95ee\u7684\u5730\u5740\u4e0d\u5b58\u5728"

.field private static final MSG_SERVER_ERROR:Ljava/lang/String; = "\u670d\u52a1\u5668\u9519\u8bef"

.field private static final MSG_TIME_OUT:Ljava/lang/String; = "\u7f51\u7edc\u8bf7\u6c42\u8d85\u65f6"

.field private static final MSG_UNKNOWN_ERROR:Ljava/lang/String; = "Ops\uff0c\u597d\u50cf\u51fa\u9519\u4e86~"


# instance fields
.field private downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

.field private mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LV5/a;",
            ">;"
        }
    .end annotation
.end field

.field private subscription:Lorg/reactivestreams/Subscription;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getListener()LV5/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, LV5/a;

    .line 30
    .line 31
    invoke-virtual {v0}, LV5/a;->onStart()V

    .line 32
    .line 33
    .line 34
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->START:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setState(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method

.method private resolveException(Ljava/lang/Throwable;)V
    .locals 9

    .line 1
    move-object v0, p1

    .line 2
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v8, v0

    .line 13
    move-object v0, p1

    .line 14
    move-object p1, v8

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of p1, v0, Lo7/c;

    .line 17
    .line 18
    const-string v1, "\u670d\u52a1\u5668\u9519\u8bef"

    .line 19
    .line 20
    const-string v2, "\u7f51\u7edc\u8bf7\u6c42\u8d85\u65f6"

    .line 21
    .line 22
    const/4 v3, -0x1

    .line 23
    const-string v4, "\u7f51\u7edc\u9519\u8bef"

    .line 24
    .line 25
    const/16 v5, 0x194

    .line 26
    .line 27
    if-eqz p1, :cond_6

    .line 28
    .line 29
    check-cast v0, Lo7/c;

    .line 30
    .line 31
    invoke-virtual {v0}, Lo7/c;->a()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const/16 v0, 0x193

    .line 36
    .line 37
    const/16 v6, 0x1f4

    .line 38
    .line 39
    const/16 v7, 0x190

    .line 40
    .line 41
    if-eq p1, v7, :cond_2

    .line 42
    .line 43
    const/16 v7, 0x198

    .line 44
    .line 45
    if-eq p1, v7, :cond_1

    .line 46
    .line 47
    if-eq p1, v6, :cond_5

    .line 48
    .line 49
    if-eq p1, v0, :cond_3

    .line 50
    .line 51
    if-eq p1, v5, :cond_4

    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_b

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, LV5/a;

    .line 68
    .line 69
    invoke-virtual {p1, v4, v3}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_1

    .line 73
    .line 74
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-eqz p1, :cond_b

    .line 81
    .line 82
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, LV5/a;

    .line 89
    .line 90
    invoke-virtual {p1, v2, v7}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_1

    .line 94
    .line 95
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_3

    .line 102
    .line 103
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 104
    .line 105
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, LV5/a;

    .line 110
    .line 111
    const-string v2, "\u8bf7\u6c42\u53c2\u6570\u9519\u8bef"

    .line 112
    .line 113
    invoke-virtual {p1, v2, v7}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 114
    .line 115
    .line 116
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-eqz p1, :cond_4

    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    check-cast p1, LV5/a;

    .line 131
    .line 132
    const-string v2, "\u670d\u52a1\u5668\u62d2\u7edd\u8bf7\u6c42"

    .line 133
    .line 134
    invoke-virtual {p1, v2, v0}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 135
    .line 136
    .line 137
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-eqz p1, :cond_5

    .line 144
    .line 145
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 146
    .line 147
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    check-cast p1, LV5/a;

    .line 152
    .line 153
    const-string v0, "\u8bbf\u95ee\u7684\u5730\u5740\u4e0d\u5b58\u5728"

    .line 154
    .line 155
    invoke-virtual {p1, v0, v5}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 156
    .line 157
    .line 158
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 159
    .line 160
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    if-eqz p1, :cond_b

    .line 165
    .line 166
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 167
    .line 168
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    check-cast p1, LV5/a;

    .line 173
    .line 174
    invoke-virtual {p1, v1, v6}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 175
    .line 176
    .line 177
    goto/16 :goto_1

    .line 178
    .line 179
    :cond_6
    instance-of p1, v0, Ljava/net/SocketTimeoutException;

    .line 180
    .line 181
    if-eqz p1, :cond_7

    .line 182
    .line 183
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 184
    .line 185
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    if-eqz p1, :cond_b

    .line 190
    .line 191
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    check-cast p1, LV5/a;

    .line 198
    .line 199
    invoke-virtual {p1, v2, v3}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 200
    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_7
    instance-of p1, v0, Ljava/net/ConnectException;

    .line 204
    .line 205
    if-eqz p1, :cond_8

    .line 206
    .line 207
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 208
    .line 209
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    if-eqz p1, :cond_b

    .line 214
    .line 215
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 216
    .line 217
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    check-cast p1, LV5/a;

    .line 222
    .line 223
    const/4 v0, -0x2

    .line 224
    invoke-virtual {p1, v4, v0}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_8
    instance-of p1, v0, Ljava/net/UnknownHostException;

    .line 229
    .line 230
    if-eqz p1, :cond_9

    .line 231
    .line 232
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 233
    .line 234
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    if-eqz p1, :cond_b

    .line 239
    .line 240
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    check-cast p1, LV5/a;

    .line 247
    .line 248
    const-string v0, "\u7f51\u7edc\u8fde\u63a5\u4e0d\u53ef\u7528\uff0c\u8bf7\u68c0\u67e5\u6216\u7a0d\u540e\u91cd\u8bd5"

    .line 249
    .line 250
    invoke-virtual {p1, v0, v5}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 251
    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_9
    instance-of p1, v0, Ljava/net/SocketException;

    .line 255
    .line 256
    if-eqz p1, :cond_a

    .line 257
    .line 258
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 259
    .line 260
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    if-eqz p1, :cond_b

    .line 265
    .line 266
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 267
    .line 268
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    check-cast p1, LV5/a;

    .line 273
    .line 274
    const/4 v0, -0x4

    .line 275
    invoke-virtual {p1, v1, v0}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 276
    .line 277
    .line 278
    goto :goto_1

    .line 279
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    if-eqz p1, :cond_b

    .line 284
    .line 285
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 286
    .line 287
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    if-eqz p1, :cond_b

    .line 292
    .line 293
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 294
    .line 295
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    check-cast p1, LV5/a;

    .line 300
    .line 301
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    const/4 v1, -0x5

    .line 306
    invoke-virtual {p1, v0, v1}, LV5/a;->onError(Ljava/lang/String;I)V

    .line 307
    .line 308
    .line 309
    :cond_b
    :goto_1
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LV5/a;

    .line 16
    .line 17
    invoke-virtual {v0}, LV5/a;->onComplete()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->FINISH:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setState(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->resolveException(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->ERROR:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setState(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LV5/a;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LV5/a;->onNext(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/Subscription;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->subscription:Lorg/reactivestreams/Subscription;

    .line 2
    .line 3
    const-wide v0, 0x7fffffffffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/Subscription;->request(J)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setCancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->subscription:Lorg/reactivestreams/Subscription;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/reactivestreams/Subscription;->cancel()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public update(JJZ)V
    .locals 2

    .line 1
    iget-object p5, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 2
    .line 3
    invoke-virtual {p5}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getCountLength()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    cmp-long p5, v0, p3

    .line 8
    .line 9
    if-lez p5, :cond_0

    .line 10
    .line 11
    iget-object p5, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 12
    .line 13
    invoke-virtual {p5}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getCountLength()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    sub-long/2addr v0, p3

    .line 18
    add-long/2addr p1, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p5, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 21
    .line 22
    invoke-virtual {p5, p3, p4}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setCountLength(J)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->downInfo:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 26
    .line 27
    invoke-virtual {p3, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setReadLength(J)V

    .line 28
    .line 29
    .line 30
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->mSubscriberOnNextListener:Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    invoke-virtual {p3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    if-eqz p3, :cond_1

    .line 37
    .line 38
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, Lja/l;->p3(Ljava/lang/Object;)Lja/l;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p1, p2}, Lja/l;->f4(Lja/J;)Lja/l;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance p2, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;

    .line 55
    .line 56
    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lja/l;->Z5(Lra/g;)Loa/c;

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method
