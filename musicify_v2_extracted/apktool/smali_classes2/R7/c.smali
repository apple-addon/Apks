.class public final LR7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "LR7/a;",
        "LR7/a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/Q0;

.field public final synthetic b:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

.field public final synthetic c:LR7/e;


# direct methods
.method public constructor <init>(LR7/e;Lcom/apple/android/music/common/Q0;Lcom/apple/android/music/model/notifications/BannerTargetLocation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR7/c;->c:LR7/e;

    .line 5
    .line 6
    iput-object p2, p0, LR7/c;->a:Lcom/apple/android/music/common/Q0;

    .line 7
    .line 8
    iput-object p3, p0, LR7/c;->b:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, LR7/a;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eq v0, v1, :cond_8

    .line 12
    .line 13
    iget-object v0, p0, LR7/c;->a:Lcom/apple/android/music/common/Q0;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/common/Q0;->a()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object v2, p0, LR7/c;->c:LR7/e;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    sget-object v1, LQb/a;->a:LQb/a;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, LQb/a;->i()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-static {}, LQb/a;->j()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    sget-object v0, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->Default:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 42
    .line 43
    iget-object p0, p0, LR7/c;->b:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 44
    .line 45
    if-eq p0, v0, :cond_1

    .line 46
    .line 47
    sget-object v0, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->Unknown:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 48
    .line 49
    if-eq p0, v0, :cond_1

    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getLocation()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-interface {v0, p0}, Lcom/apple/android/music/model/notifications/NotificationsDB;->getNotificationSingle(Ljava/lang/String;)Lzh/m;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    new-instance v0, LR7/b;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    new-instance v1, LMh/n;

    .line 81
    .line 82
    invoke-direct {v1, p0, v0}, LMh/n;-><init>(Lzh/m;LDh/g;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Lzh/m;->d()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    check-cast p0, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 90
    .line 91
    if-eqz p0, :cond_1

    .line 92
    .line 93
    sget-object v0, LR7/e;->a:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 94
    .line 95
    if-eq p0, v0, :cond_1

    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerTarget()Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getTitle()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    new-instance v0, LR7/g;

    .line 108
    .line 109
    invoke-direct {v0, p0}, LR7/g;-><init>(Lcom/apple/android/music/model/notifications/InappPayload;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v0}, LR7/a;->r(LR7/f;)V

    .line 113
    .line 114
    .line 115
    :cond_1
    return-object p1

    .line 116
    :cond_2
    :goto_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    new-instance p0, Ljava/util/concurrent/Semaphore;

    .line 120
    .line 121
    const/4 v1, 0x0

    .line 122
    invoke-direct {p0, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 123
    .line 124
    .line 125
    sget-object v2, LQb/a;->a:LQb/a;

    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    const-string v2, "FUSE.UpsellBanner.Subscribe.Long"

    .line 131
    .line 132
    invoke-static {v2}, LQb/a;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 137
    .line 138
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    const v4, 0x7f14040d

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    sget-object v0, Lja/a1;->H:LQj/y0;

    .line 152
    .line 153
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    check-cast v0, LO2/e;

    .line 158
    .line 159
    if-eqz v0, :cond_3

    .line 160
    .line 161
    sget-object v3, Lja/a1;->r:LO2/e$a;

    .line 162
    .line 163
    invoke-virtual {v0, v3}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, Ljava/lang/String;

    .line 168
    .line 169
    if-nez v0, :cond_4

    .line 170
    .line 171
    :cond_3
    const-string v0, ""

    .line 172
    .line 173
    :cond_4
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    if-eqz v3, :cond_5

    .line 178
    .line 179
    const/4 v0, 0x0

    .line 180
    :cond_5
    if-nez v0, :cond_6

    .line 181
    .line 182
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const v3, 0x7f14040e

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    :cond_6
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    if-eqz v3, :cond_7

    .line 198
    .line 199
    move-object v2, v0

    .line 200
    :cond_7
    filled-new-array {v2}, [Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {p0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 205
    .line 206
    .line 207
    aget-object p0, v0, v1

    .line 208
    .line 209
    sget-object v0, LR7/e;->a:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 210
    .line 211
    new-instance v0, LR7/h;

    .line 212
    .line 213
    invoke-direct {v0, p0}, LR7/h;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, v0}, LR7/a;->r(LR7/f;)V

    .line 217
    .line 218
    .line 219
    return-object p1

    .line 220
    :cond_8
    new-instance p0, Ljava/lang/RuntimeException;

    .line 221
    .line 222
    const-string p1, "Do not run this operation on a main thread!"

    .line 223
    .line 224
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw p0
.end method
