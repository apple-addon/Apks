.class public final Lcom/apple/android/music/common/views/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/a$a;
    }
.end annotation


# static fields
.field public static final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lt8/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/common/SwipingAddDownloadStateButton;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lt8/d;->SERVICE_CANCEL_ALL:Lt8/d;

    .line 2
    .line 3
    sget-object v1, Lt8/d;->SERVICE_COMPLETE_ALL:Lt8/d;

    .line 4
    .line 5
    sget-object v2, Lt8/d;->SERVICE_OUT_OF_STORAGE:Lt8/d;

    .line 6
    .line 7
    sget-object v3, Lt8/d;->SERVICE_PAUSED:Lt8/d;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lt8/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/common/views/a;->b:Ljava/util/Set;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/common/SwipingAddDownloadStateButton;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/a;->a:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/a;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/high16 v1, -0x40800000    # -1.0f

    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;F)V

    .line 19
    .line 20
    .line 21
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getHandler()Landroid/os/Handler;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    new-instance v1, Lcom/apple/android/music/commerce/fragments/L;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/fragments/L;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void

    .line 41
    :cond_2
    sget-object v1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/a;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/a;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getBinding()Landroidx/databinding/ViewDataBinding;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz p0, :cond_3

    .line 51
    .line 52
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const/16 v0, 0x157

    .line 57
    .line 58
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    :cond_3
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 8

    .line 1
    const-string v0, "newState"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/views/a;->a:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    sget-object v3, Lt8/d;->SERVICE_DOWNLOAD_NUMBER_UPDATE:Lt8/d;

    .line 31
    .line 32
    if-ne p2, v3, :cond_2

    .line 33
    .line 34
    goto/16 :goto_4

    .line 35
    .line 36
    :cond_2
    const/4 v3, 0x3

    .line 37
    const/4 v4, 0x2

    .line 38
    const/4 v5, 0x1

    .line 39
    if-eqz p1, :cond_8

    .line 40
    .line 41
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    :cond_3
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    if-eqz v2, :cond_16

    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-nez v1, :cond_4

    .line 59
    .line 60
    goto/16 :goto_4

    .line 61
    .line 62
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide v1

    .line 66
    iget-wide v6, p1, Lt8/b;->c:J

    .line 67
    .line 68
    cmp-long p1, v1, v6

    .line 69
    .line 70
    if-nez p1, :cond_16

    .line 71
    .line 72
    sget-object p1, Lt8/d;->CANCEL:Lt8/d;

    .line 73
    .line 74
    if-ne p2, p1, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/a;->a()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_5
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    check-cast p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 88
    .line 89
    if-nez p0, :cond_6

    .line 90
    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :cond_6
    sget-object p1, Lcom/apple/android/music/common/views/a$a;->a:[I

    .line 94
    .line 95
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    aget p1, p1, v0

    .line 100
    .line 101
    packed-switch p1, :pswitch_data_0

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :pswitch_0
    invoke-virtual {p0, v5}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :pswitch_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->f()V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :pswitch_2
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-eqz p1, :cond_7

    .line 131
    .line 132
    invoke-virtual {p1, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 133
    .line 134
    .line 135
    :cond_7
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :pswitch_4
    invoke-virtual {p0, v5}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_8
    if-eqz v2, :cond_16

    .line 144
    .line 145
    sget-object p1, Lcom/apple/android/music/common/views/a;->b:Ljava/util/Set;

    .line 146
    .line 147
    invoke-interface {p1, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-eqz p1, :cond_16

    .line 152
    .line 153
    sget-object p1, Lcom/apple/android/music/common/views/a$a;->a:[I

    .line 154
    .line 155
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    aget p1, p1, v0

    .line 160
    .line 161
    const/4 v0, 0x4

    .line 162
    if-eq p1, v5, :cond_a

    .line 163
    .line 164
    if-eq p1, v4, :cond_9

    .line 165
    .line 166
    if-eq p1, v3, :cond_9

    .line 167
    .line 168
    if-eq p1, v0, :cond_9

    .line 169
    .line 170
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/a;->a()V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :cond_a
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 182
    .line 183
    .line 184
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->f()Lt8/d;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    const/4 p1, 0x0

    .line 192
    if-eqz p0, :cond_c

    .line 193
    .line 194
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    if-eqz p0, :cond_c

    .line 199
    .line 200
    iget-object p2, v1, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->f:Ljava/lang/ref/WeakReference;

    .line 201
    .line 202
    if-eqz p2, :cond_b

    .line 203
    .line 204
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    check-cast p2, Lt8/e;

    .line 209
    .line 210
    if-eqz p2, :cond_b

    .line 211
    .line 212
    invoke-virtual {p2, p0}, Lt8/e;->c(Ljava/lang/String;)Z

    .line 213
    .line 214
    .line 215
    move-result p0

    .line 216
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    goto :goto_0

    .line 221
    :cond_b
    const/4 p0, 0x0

    .line 222
    :goto_0
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 223
    .line 224
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result p0

    .line 228
    goto :goto_1

    .line 229
    :cond_c
    move p0, p1

    .line 230
    :goto_1
    iget-object p2, v1, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->f:Ljava/lang/ref/WeakReference;

    .line 231
    .line 232
    if-eqz p2, :cond_e

    .line 233
    .line 234
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    check-cast p2, Lt8/e;

    .line 239
    .line 240
    if-eqz p2, :cond_e

    .line 241
    .line 242
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    iget-object p2, p2, Lt8/e;->a:Ljava/util/HashMap;

    .line 251
    .line 252
    invoke-virtual {p2, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p2

    .line 256
    check-cast p2, Lt8/d;

    .line 257
    .line 258
    if-eqz p2, :cond_e

    .line 259
    .line 260
    sget-object v6, Lt8/d;->ERROR:Lt8/d;

    .line 261
    .line 262
    if-eq p2, v6, :cond_d

    .line 263
    .line 264
    sget-object v6, Lt8/d;->CANCEL:Lt8/d;

    .line 265
    .line 266
    if-ne p2, v6, :cond_e

    .line 267
    .line 268
    :cond_d
    move p0, p1

    .line 269
    :cond_e
    iget-object p2, v1, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->f:Ljava/lang/ref/WeakReference;

    .line 270
    .line 271
    if-eqz p2, :cond_f

    .line 272
    .line 273
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object p2

    .line 277
    check-cast p2, Lt8/e;

    .line 278
    .line 279
    if-eqz p2, :cond_f

    .line 280
    .line 281
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    invoke-virtual {p2, v6}, Lt8/e;->b(Ljava/lang/String;)Z

    .line 290
    .line 291
    .line 292
    move-result p2

    .line 293
    if-ne p2, v5, :cond_f

    .line 294
    .line 295
    move p2, v5

    .line 296
    goto :goto_2

    .line 297
    :cond_f
    move p2, p1

    .line 298
    :goto_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    if-eqz v6, :cond_10

    .line 309
    .line 310
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 311
    .line 312
    .line 313
    :cond_10
    sget v6, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->L:I

    .line 314
    .line 315
    if-eqz p0, :cond_12

    .line 316
    .line 317
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    if-eqz p0, :cond_11

    .line 322
    .line 323
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 324
    .line 325
    .line 326
    move-result p0

    .line 327
    if-ne p0, v5, :cond_11

    .line 328
    .line 329
    invoke-virtual {v1, v3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 330
    .line 331
    .line 332
    goto :goto_3

    .line 333
    :cond_11
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 334
    .line 335
    .line 336
    goto :goto_3

    .line 337
    :cond_12
    if-eqz p2, :cond_14

    .line 338
    .line 339
    invoke-virtual {v1, v4}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 343
    .line 344
    .line 345
    move-result-object p0

    .line 346
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->g(Ljava/lang/String;)F

    .line 351
    .line 352
    .line 353
    move-result p0

    .line 354
    const/4 p2, 0x0

    .line 355
    cmpl-float p2, p0, p2

    .line 356
    .line 357
    if-lez p2, :cond_13

    .line 358
    .line 359
    move v5, p1

    .line 360
    :cond_13
    invoke-virtual {v1, v2, p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;F)V

    .line 361
    .line 362
    .line 363
    goto :goto_3

    .line 364
    :cond_14
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    if-eqz p0, :cond_15

    .line 369
    .line 370
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 371
    .line 372
    .line 373
    move-result p0

    .line 374
    if-ne p0, v5, :cond_15

    .line 375
    .line 376
    invoke-virtual {v1, v5}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 377
    .line 378
    .line 379
    goto :goto_3

    .line 380
    :cond_15
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 381
    .line 382
    .line 383
    :goto_3
    if-eqz v5, :cond_16

    .line 384
    .line 385
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 386
    .line 387
    .line 388
    :cond_16
    :goto_4
    return-void

    .line 389
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/a;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-wide v2, v0

    .line 33
    :goto_1
    cmp-long v0, v2, v0

    .line 34
    .line 35
    if-lez v0, :cond_2

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/4 v0, 0x0

    .line 40
    :goto_2
    if-eqz p0, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    :cond_3
    if-eqz p0, :cond_4

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    :cond_4
    return v0
.end method
