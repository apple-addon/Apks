.class public final Lcom/apple/android/music/AppleMusicApplication;
.super Landroid/app/Application;
.source "MusicApp"

# interfaces
.implements LX5/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/AppleMusicApplication$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0015\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/android/music/AppleMusicApplication;",
        "Landroid/app/Application;",
        "LX5/h;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;",
        "event",
        "",
        "onEventMainThread",
        "(Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;)V",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static Q:Lcom/apple/android/music/AppleMusicApplication;

.field public static final T:Ljava/lang/UnsatisfiedLinkError;

.field public static final U:Lai/t;


# instance fields
.field public H:LJ9/a;

.field public final L:Lcom/apple/android/music/AppleMusicApplication$d;

.field public M:Z

.field public a:Z

.field public volatile b:Z

.field public c:Ljava/lang/String;

.field public d:Z

.field public final e:Ljava/lang/String;

.field public f:LKh/o;

.field public final g:Ld7/a;

.field public h:Z

.field public j:Lcom/apple/android/music/AMApplicationObserver;

.field public final k:Lai/t;

.field public final l:Lai/t;

.field public final x:LAh/a;

.field public y:LHh/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "0"

    .line 2
    .line 3
    :try_start_0
    const-string v1, "org.bytedeco.javacpp.maxphysicalbytes"

    .line 4
    .line 5
    invoke-static {v1, v0}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    const-string v1, "org.bytedeco.javacpp.maxbytes"

    .line 9
    .line 10
    invoke-static {v1, v0}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    const-string v0, "c++_shared"

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "xml2"

    .line 19
    .line 20
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "icudata_sv_apple"

    .line 24
    .line 25
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "icuuc_sv_apple"

    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v0, "icui18n_sv_apple"

    .line 34
    .line 35
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "BlocksRuntime"

    .line 39
    .line 40
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v0, "dispatch"

    .line 44
    .line 45
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v0, "CoreFoundation"

    .line 49
    .line 50
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v0, "mediaplatform"

    .line 54
    .line 55
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v0, "CoreADI"

    .line 59
    .line 60
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v0, "CoreFP"

    .line 64
    .line 65
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v0, "CoreLSKD"

    .line 69
    .line 70
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v0, "daapkit"

    .line 74
    .line 75
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v0, "medialibrarycore"

    .line 79
    .line 80
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v0, "androidappmusic"

    .line 84
    .line 85
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catch_0
    move-exception v0

    .line 90
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    throw v0

    .line 94
    :catch_1
    move-exception v0

    .line 95
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    sput-object v0, Lcom/apple/android/music/AppleMusicApplication;->T:Ljava/lang/UnsatisfiedLinkError;

    .line 99
    .line 100
    :goto_0
    new-instance v0, LRb/h;

    .line 101
    .line 102
    const/4 v1, 0x1

    .line 103
    invoke-direct {v0, v1}, LRb/h;-><init>(I)V

    .line 104
    .line 105
    .line 106
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    sput-object v0, Lcom/apple/android/music/AppleMusicApplication;->U:Lai/t;

    .line 111
    .line 112
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/AppleMusicApplication;->a:Z

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->e:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v0, Ld7/a;

    .line 12
    .line 13
    invoke-direct {v0}, Ld7/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->g:Ld7/a;

    .line 17
    .line 18
    new-instance v0, LI/s0;

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    invoke-direct {v0, p0, v1}, LI/s0;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->k:Lai/t;

    .line 29
    .line 30
    new-instance v0, LF7/g;

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    invoke-direct {v0, p0, v1}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->l:Lai/t;

    .line 41
    .line 42
    new-instance v0, LAh/a;

    .line 43
    .line 44
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/AppleMusicApplication$d;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lcom/apple/android/music/AppleMusicApplication$d;-><init>(Lcom/apple/android/music/AppleMusicApplication;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->L:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 55
    .line 56
    sput-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 57
    .line 58
    return-void
.end method

.method public static final b(Lcom/apple/android/music/AppleMusicApplication;LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    instance-of v1, p2, Lcom/apple/android/music/D;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    move-object v1, p2

    .line 7
    check-cast v1, Lcom/apple/android/music/D;

    .line 8
    .line 9
    iget v2, v1, Lcom/apple/android/music/D;->j:I

    .line 10
    .line 11
    const/high16 v3, -0x80000000

    .line 12
    .line 13
    and-int v4, v2, v3

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    sub-int/2addr v2, v3

    .line 18
    iput v2, v1, Lcom/apple/android/music/D;->j:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v1, Lcom/apple/android/music/D;

    .line 22
    .line 23
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/D;-><init>(Lcom/apple/android/music/AppleMusicApplication;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p2, v1, Lcom/apple/android/music/D;->g:Ljava/lang/Object;

    .line 27
    .line 28
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 29
    .line 30
    iget v3, v1, Lcom/apple/android/music/D;->j:I

    .line 31
    .line 32
    const/4 v4, 0x4

    .line 33
    const/4 v5, 0x3

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x1

    .line 36
    if-eqz v3, :cond_5

    .line 37
    .line 38
    if-eq v3, v7, :cond_4

    .line 39
    .line 40
    if-eq v3, v0, :cond_3

    .line 41
    .line 42
    if-eq v3, v5, :cond_2

    .line 43
    .line 44
    if-ne v3, v4, :cond_1

    .line 45
    .line 46
    iget-boolean p0, v1, Lcom/apple/android/music/D;->f:Z

    .line 47
    .line 48
    iget-boolean p1, v1, Lcom/apple/android/music/D;->e:Z

    .line 49
    .line 50
    iget-boolean v0, v1, Lcom/apple/android/music/D;->d:Z

    .line 51
    .line 52
    iget-boolean v2, v1, Lcom/apple/android/music/D;->c:Z

    .line 53
    .line 54
    iget v1, v1, Lcom/apple/android/music/D;->b:I

    .line 55
    .line 56
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_8

    .line 60
    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    iget-boolean p0, v1, Lcom/apple/android/music/D;->e:Z

    .line 70
    .line 71
    iget-boolean p1, v1, Lcom/apple/android/music/D;->d:Z

    .line 72
    .line 73
    iget-boolean v0, v1, Lcom/apple/android/music/D;->c:Z

    .line 74
    .line 75
    iget v3, v1, Lcom/apple/android/music/D;->b:I

    .line 76
    .line 77
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    move v10, p1

    .line 81
    move p1, p0

    .line 82
    move p0, v0

    .line 83
    move v0, v10

    .line 84
    goto/16 :goto_6

    .line 85
    .line 86
    :cond_3
    iget-boolean p0, v1, Lcom/apple/android/music/D;->d:Z

    .line 87
    .line 88
    iget-boolean p1, v1, Lcom/apple/android/music/D;->c:Z

    .line 89
    .line 90
    iget v0, v1, Lcom/apple/android/music/D;->b:I

    .line 91
    .line 92
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_5

    .line 96
    .line 97
    :cond_4
    iget-boolean p0, v1, Lcom/apple/android/music/D;->d:Z

    .line 98
    .line 99
    iget-boolean p1, v1, Lcom/apple/android/music/D;->c:Z

    .line 100
    .line 101
    iget v3, v1, Lcom/apple/android/music/D;->b:I

    .line 102
    .line 103
    iget-object v8, v1, Lcom/apple/android/music/D;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 104
    .line 105
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_5
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {p2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-interface {p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    iget-object p1, p1, LP9/a;->b:Ljava/lang/Object;

    .line 125
    .line 126
    instance-of p1, p1, LP9/i;

    .line 127
    .line 128
    sget-object p1, LQb/a;->a:LQb/a;

    .line 129
    .line 130
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    invoke-static {}, LQb/a;->h()Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    sget-object v3, Lja/Y;->a:Lja/Y;

    .line 138
    .line 139
    iput-object p0, v1, Lcom/apple/android/music/D;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 140
    .line 141
    iput v6, v1, Lcom/apple/android/music/D;->b:I

    .line 142
    .line 143
    iput-boolean p2, v1, Lcom/apple/android/music/D;->c:Z

    .line 144
    .line 145
    iput-boolean p1, v1, Lcom/apple/android/music/D;->d:Z

    .line 146
    .line 147
    iput v7, v1, Lcom/apple/android/music/D;->j:I

    .line 148
    .line 149
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 157
    .line 158
    sget-object v9, Lja/Y;->h:LO2/e$a;

    .line 159
    .line 160
    invoke-virtual {v3, v9, v8, v1}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    if-ne v3, v2, :cond_6

    .line 165
    .line 166
    goto/16 :goto_7

    .line 167
    .line 168
    :cond_6
    move-object v8, p0

    .line 169
    move p0, p1

    .line 170
    move p1, p2

    .line 171
    move-object p2, v3

    .line 172
    move v3, v6

    .line 173
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 174
    .line 175
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    if-eqz p2, :cond_8

    .line 180
    .line 181
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    if-nez p2, :cond_7

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_7
    move p2, v6

    .line 189
    goto :goto_3

    .line 190
    :cond_8
    :goto_2
    move p2, v7

    .line 191
    :goto_3
    if-eqz p0, :cond_a

    .line 192
    .line 193
    if-eqz p2, :cond_a

    .line 194
    .line 195
    if-eqz p1, :cond_a

    .line 196
    .line 197
    invoke-virtual {v8}, Lcom/apple/android/music/AppleMusicApplication;->g()V

    .line 198
    .line 199
    .line 200
    invoke-static {}, Lja/T0;->i()Z

    .line 201
    .line 202
    .line 203
    move-result p2

    .line 204
    if-eqz p2, :cond_9

    .line 205
    .line 206
    sget-object p2, Lja/t0;->a:Lja/t0;

    .line 207
    .line 208
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 213
    .line 214
    sget-object v9, Lja/t0;->c:LO2/e$a;

    .line 215
    .line 216
    invoke-virtual {p2, v9, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p2

    .line 220
    check-cast p2, Ljava/lang/Boolean;

    .line 221
    .line 222
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 223
    .line 224
    .line 225
    move-result p2

    .line 226
    if-nez p2, :cond_9

    .line 227
    .line 228
    const-string p2, "SOCIAL"

    .line 229
    .line 230
    invoke-static {p2}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->deleteNotificationChannelById(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getNotificationSettingsFromServer()Lzh/m;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    new-instance v3, LJ3/v;

    .line 238
    .line 239
    invoke-direct {v3, v0}, LJ3/v;-><init>(I)V

    .line 240
    .line 241
    .line 242
    new-instance v9, Lcom/apple/android/music/common/D0;

    .line 243
    .line 244
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v9}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 248
    .line 249
    .line 250
    move-result-object v9

    .line 251
    invoke-virtual {p2, v3, v9}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    iget-object v3, v8, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 256
    .line 257
    invoke-virtual {v3, p2}, LAh/a;->c(LAh/b;)Z

    .line 258
    .line 259
    .line 260
    :cond_9
    sget-object p2, LXa/h;->a:LXa/h$a;

    .line 261
    .line 262
    invoke-static {}, LXa/h$a;->c()V

    .line 263
    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_a
    if-nez p0, :cond_b

    .line 267
    .line 268
    invoke-static {v6}, Lja/Y;->x(Z)V

    .line 269
    .line 270
    .line 271
    :cond_b
    move v7, v3

    .line 272
    :goto_4
    sget-object p2, LQb/a;->a:LQb/a;

    .line 273
    .line 274
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    invoke-static {}, LQb/a;->j()Z

    .line 278
    .line 279
    .line 280
    move-result p2

    .line 281
    const/4 v3, 0x0

    .line 282
    if-eqz p2, :cond_c

    .line 283
    .line 284
    invoke-static {v3}, Lja/a1;->l(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    :cond_c
    iget-boolean p2, v8, Lcom/apple/android/music/AppleMusicApplication;->d:Z

    .line 288
    .line 289
    if-eq p2, p0, :cond_e

    .line 290
    .line 291
    if-eqz p1, :cond_d

    .line 292
    .line 293
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->forceInappNotificationsSyncJob()V

    .line 294
    .line 295
    .line 296
    :cond_d
    iput-boolean p0, v8, Lcom/apple/android/music/AppleMusicApplication;->d:Z

    .line 297
    .line 298
    :cond_e
    sget-object p2, Lja/T0;->a:Lja/T0;

    .line 299
    .line 300
    iput-object v3, v1, Lcom/apple/android/music/D;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 301
    .line 302
    iput v7, v1, Lcom/apple/android/music/D;->b:I

    .line 303
    .line 304
    iput-boolean p1, v1, Lcom/apple/android/music/D;->c:Z

    .line 305
    .line 306
    iput-boolean p0, v1, Lcom/apple/android/music/D;->d:Z

    .line 307
    .line 308
    iput v0, v1, Lcom/apple/android/music/D;->j:I

    .line 309
    .line 310
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 311
    .line 312
    .line 313
    move-result-object p2

    .line 314
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 315
    .line 316
    sget-object v3, Lja/T0;->g:LO2/e$a;

    .line 317
    .line 318
    invoke-virtual {p2, v3, v0, v1}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object p2

    .line 322
    if-ne p2, v2, :cond_f

    .line 323
    .line 324
    goto :goto_7

    .line 325
    :cond_f
    move v0, v7

    .line 326
    :goto_5
    check-cast p2, Ljava/lang/Boolean;

    .line 327
    .line 328
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 329
    .line 330
    .line 331
    move-result p2

    .line 332
    sget-object v3, Lja/T0;->a:Lja/T0;

    .line 333
    .line 334
    iput v0, v1, Lcom/apple/android/music/D;->b:I

    .line 335
    .line 336
    iput-boolean p1, v1, Lcom/apple/android/music/D;->c:Z

    .line 337
    .line 338
    iput-boolean p0, v1, Lcom/apple/android/music/D;->d:Z

    .line 339
    .line 340
    iput-boolean p2, v1, Lcom/apple/android/music/D;->e:Z

    .line 341
    .line 342
    iput v5, v1, Lcom/apple/android/music/D;->j:I

    .line 343
    .line 344
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 349
    .line 350
    sget-object v8, Lja/T0;->l:LO2/e$a;

    .line 351
    .line 352
    invoke-virtual {v3, v8, v7, v1}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v3

    .line 356
    if-ne v3, v2, :cond_10

    .line 357
    .line 358
    goto :goto_7

    .line 359
    :cond_10
    move v10, v0

    .line 360
    move v0, p0

    .line 361
    move p0, p1

    .line 362
    move p1, p2

    .line 363
    move-object p2, v3

    .line 364
    move v3, v10

    .line 365
    :goto_6
    check-cast p2, Ljava/lang/Boolean;

    .line 366
    .line 367
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 368
    .line 369
    .line 370
    move-result p2

    .line 371
    sget-object v7, Lja/c;->a:Lja/c;

    .line 372
    .line 373
    iput v3, v1, Lcom/apple/android/music/D;->b:I

    .line 374
    .line 375
    iput-boolean p0, v1, Lcom/apple/android/music/D;->c:Z

    .line 376
    .line 377
    iput-boolean v0, v1, Lcom/apple/android/music/D;->d:Z

    .line 378
    .line 379
    iput-boolean p1, v1, Lcom/apple/android/music/D;->e:Z

    .line 380
    .line 381
    iput-boolean p2, v1, Lcom/apple/android/music/D;->f:Z

    .line 382
    .line 383
    iput v4, v1, Lcom/apple/android/music/D;->j:I

    .line 384
    .line 385
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 386
    .line 387
    .line 388
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    new-instance v7, Ljava/lang/Integer;

    .line 393
    .line 394
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 395
    .line 396
    .line 397
    sget-object v6, Lja/c;->f:LO2/e$a;

    .line 398
    .line 399
    invoke-virtual {v4, v6, v7, v1}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    if-ne v1, v2, :cond_11

    .line 404
    .line 405
    :goto_7
    return-object v2

    .line 406
    :cond_11
    move v2, p0

    .line 407
    move p0, p2

    .line 408
    move-object p2, v1

    .line 409
    move v1, v3

    .line 410
    :goto_8
    check-cast p2, Ljava/lang/Number;

    .line 411
    .line 412
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 413
    .line 414
    .line 415
    move-result p2

    .line 416
    if-nez v1, :cond_12

    .line 417
    .line 418
    if-eqz v0, :cond_12

    .line 419
    .line 420
    if-eqz v2, :cond_12

    .line 421
    .line 422
    if-nez p1, :cond_12

    .line 423
    .line 424
    if-nez p0, :cond_12

    .line 425
    .line 426
    if-ne p2, v5, :cond_12

    .line 427
    .line 428
    sget-object p0, LXa/h;->a:LXa/h$a;

    .line 429
    .line 430
    invoke-static {}, LXa/h$a;->c()V

    .line 431
    .line 432
    .line 433
    :cond_12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 434
    .line 435
    return-object p0
.end method

.method public static f()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->T:Ljava/lang/UnsatisfiedLinkError;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication;->h()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public static h()Z
    .locals 2

    .line 1
    invoke-static {}, Lvg/h;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 9
    .line 10
    const-string v1, "/system/bin/su"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :goto_0
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method


# virtual methods
.method public final a()LX5/n;
    .locals 3

    .line 1
    new-instance p0, LX5/g$a;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, LX5/g$a;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, LN5/U;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-direct {v0, v1}, LN5/U;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, LX5/g$a;->c:Lai/t;

    .line 21
    .line 22
    new-instance v0, LX5/b$a;

    .line 23
    .line 24
    invoke-direct {v0}, LX5/b$a;-><init>()V

    .line 25
    .line 26
    .line 27
    sget-object v1, Lcom/apple/android/music/common/coil/e;->a:Lcom/apple/android/music/common/coil/e;

    .line 28
    .line 29
    iget-object v2, v0, LX5/b$a;->a:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, LX5/b$a;->c()LX5/b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, LX5/g$a;->d:LX5/b;

    .line 39
    .line 40
    invoke-virtual {p0}, LX5/g$a;->a()LX5/n;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public final c(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "Certificates.pem"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v1, "open(...)"

    .line 12
    .line 13
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {p1, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v0, Ljava/io/FileOutputStream;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/16 p1, 0x400

    .line 28
    .line 29
    new-array p1, p1, [B

    .line 30
    .line 31
    :goto_0
    invoke-virtual {p0, p1}, Ljava/io/InputStream;->read([B)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-lez v1, :cond_0

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-virtual {v0, p1, v2, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->y:LHh/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->y:LHh/i;

    .line 12
    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->y:LHh/i;

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final e()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication;->k:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lja/E0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final g()V
    .locals 15

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 2
    .line 3
    const-string v3, "AppleMusicApplication"

    .line 4
    .line 5
    :try_start_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_5

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/AppleMusicApplication;->i()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput-boolean v1, p0, Lcom/apple/android/music/AppleMusicApplication;->h:Z

    .line 16
    .line 17
    invoke-static {}, Lja/Y;->o()Z

    .line 18
    .line 19
    .line 20
    move-result v8

    .line 21
    invoke-static {}, Lja/c;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    new-instance v5, Lcom/apple/android/music/download/b;

    .line 32
    .line 33
    invoke-direct {v5}, Lcom/apple/android/music/download/b;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-boolean v6, p0, Lcom/apple/android/music/AppleMusicApplication;->h:Z

    .line 37
    .line 38
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->b()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object v9, v1, Lcom/apple/android/music/AppleMusicApplication;->L:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 47
    .line 48
    new-instance v10, Lcom/apple/android/music/X0;

    .line 49
    .line 50
    invoke-direct {v10}, Lcom/apple/android/music/X0;-><init>()V

    .line 51
    .line 52
    .line 53
    new-instance v11, Lcom/apple/android/music/V0;

    .line 54
    .line 55
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    new-instance v12, Lcom/apple/android/music/U0;

    .line 59
    .line 60
    invoke-direct {v12}, Lcom/apple/android/music/U0;-><init>()V

    .line 61
    .line 62
    .line 63
    new-instance v13, Lcom/apple/android/music/W0;

    .line 64
    .line 65
    invoke-direct {v13}, Lcom/apple/android/music/W0;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->d()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 69
    .line 70
    .line 71
    move-result-object v14

    .line 72
    invoke-static/range {v4 .. v14}, Lcom/apple/android/medialibrary/library/a;->Z(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :goto_0
    move-object v5, p0

    .line 77
    goto/16 :goto_3

    .line 78
    .line 79
    :catch_0
    move-exception v0

    .line 80
    move-object p0, v0

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    new-instance v5, Lcom/apple/android/music/download/b;

    .line 87
    .line 88
    invoke-direct {v5}, Lcom/apple/android/music/download/b;-><init>()V

    .line 89
    .line 90
    .line 91
    iget-boolean v6, p0, Lcom/apple/android/music/AppleMusicApplication;->h:Z

    .line 92
    .line 93
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iget-object v9, v1, Lcom/apple/android/music/AppleMusicApplication;->L:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 98
    .line 99
    new-instance v10, Lcom/apple/android/music/X0;

    .line 100
    .line 101
    invoke-direct {v10}, Lcom/apple/android/music/X0;-><init>()V

    .line 102
    .line 103
    .line 104
    new-instance v11, Lcom/apple/android/music/V0;

    .line 105
    .line 106
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 107
    .line 108
    .line 109
    new-instance v12, Lcom/apple/android/music/U0;

    .line 110
    .line 111
    invoke-direct {v12}, Lcom/apple/android/music/U0;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v13, Lcom/apple/android/music/W0;

    .line 115
    .line 116
    invoke-direct {v13}, Lcom/apple/android/music/W0;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->d()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    const-class v1, Lcom/apple/android/medialibrary/library/a;

    .line 124
    .line 125
    monitor-enter v1
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    const/4 v7, 0x0

    .line 127
    :try_start_1
    invoke-static/range {v4 .. v14}, Lcom/apple/android/medialibrary/library/a;->Z(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)Lcom/apple/android/medialibrary/library/MediaLibrary;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    .line 129
    .line 130
    :try_start_2
    monitor-exit v1

    .line 131
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/AppleMusicApplication;->f:LKh/o;

    .line 132
    .line 133
    const/4 v2, 0x0

    .line 134
    if-nez v1, :cond_1

    .line 135
    .line 136
    new-instance v1, Lcom/apple/android/music/H;

    .line 137
    .line 138
    invoke-direct {v1, p0}, Lcom/apple/android/music/H;-><init>(Lcom/apple/android/music/AppleMusicApplication;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v1, v2}, LF9/o;->l(Lzh/k;Lzh/k;)LKh/o;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    iput-object v1, p0, Lcom/apple/android/music/AppleMusicApplication;->f:LKh/o;

    .line 146
    .line 147
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication;->f:LKh/o;

    .line 148
    .line 149
    if-eqz p0, :cond_3

    .line 150
    .line 151
    new-instance v1, LHd/w;

    .line 152
    .line 153
    const/4 v2, 0x5

    .line 154
    invoke-direct {v1, v2}, LHd/w;-><init>(I)V

    .line 155
    .line 156
    .line 157
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 158
    .line 159
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {p0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 171
    .line 172
    .line 173
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    if-nez p0, :cond_2

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_2
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 185
    .line 186
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/library/a;->c0(Landroid/content/Context;)Lzh/m;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    new-instance v1, LH4/b;

    .line 191
    .line 192
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 193
    .line 194
    .line 195
    new-instance v2, LC3/c0;

    .line 196
    .line 197
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_3
    const-string p0, "libraryLoadObservable"

    .line 209
    .line 210
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw v2
    :try_end_2
    .catch LA6/b; {:try_start_2 .. :try_end_2} :catch_0

    .line 214
    :goto_2
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 215
    :try_start_4
    throw p0
    :try_end_4
    .catch LA6/b; {:try_start_4 .. :try_end_4} :catch_0

    .line 216
    :catchall_0
    move-exception v0

    .line 217
    move-object p0, v0

    .line 218
    goto :goto_2

    .line 219
    :goto_3
    const-string v4, "Error instantiating media library"

    .line 220
    .line 221
    sget-object v1, LR6/b;->b:LW6/a;

    .line 222
    .line 223
    if-nez v1, :cond_4

    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_4
    const/4 v6, 0x0

    .line 227
    const/4 v2, 0x6

    .line 228
    invoke-virtual/range {v1 .. v6}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I

    .line 229
    .line 230
    .line 231
    :cond_5
    :goto_4
    return-void
.end method

.method public final i()Z
    .locals 10

    .line 1
    const-string v0, "AppleMusicApplication"

    .line 2
    .line 3
    sget-object v1, Lja/c;->a:Lja/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    sget-object v5, Lja/c;->i:LO2/e$a;

    .line 19
    .line 20
    invoke-virtual {v1, v5, v4}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Number;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 27
    .line 28
    .line 29
    move-result-wide v4

    .line 30
    const/4 v1, 0x0

    .line 31
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v6, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 44
    .line 45
    .line 46
    move-result-wide v6
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception p0

    .line 49
    new-instance v6, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v7, " needsDownloadMigration getPackageInfo error: "

    .line 52
    .line 53
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-static {v0, v6, v1}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-wide v6, v2

    .line 70
    :goto_0
    invoke-static {}, Lja/J;->h()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    new-instance v8, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v9, "needsDownloadsMigration(): "

    .line 77
    .line 78
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v8, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v9, ", versions:"

    .line 85
    .line 86
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v8, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v9, " -> "

    .line 93
    .line 94
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v8, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    invoke-static {v0, v8, v1}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 105
    .line 106
    .line 107
    if-nez p0, :cond_0

    .line 108
    .line 109
    cmp-long p0, v4, v2

    .line 110
    .line 111
    if-lez p0, :cond_1

    .line 112
    .line 113
    cmp-long p0, v6, v4

    .line 114
    .line 115
    if-lez p0, :cond_1

    .line 116
    .line 117
    :cond_0
    const/4 v1, 0x1

    .line 118
    :cond_1
    return v1
.end method

.method public final j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/AppleMusicApplication$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/AppleMusicApplication$c;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/AppleMusicApplication$c;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/AppleMusicApplication$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/AppleMusicApplication$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/AppleMusicApplication$c;-><init>(Lcom/apple/android/music/AppleMusicApplication;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/AppleMusicApplication$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/AppleMusicApplication$c;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/AppleMusicApplication$c;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_3

    .line 42
    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 55
    .line 56
    sput-object p1, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 57
    .line 58
    sget-object p1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 59
    .line 60
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    sget-boolean v2, LN8/m;->h:Z

    .line 68
    .line 69
    if-nez v2, :cond_4

    .line 70
    .line 71
    sget-boolean v2, LN8/m;->g:Z

    .line 72
    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    sput-boolean v3, LN8/j;->n:Z

    .line 77
    .line 78
    iget-object v2, p1, LN8/j;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 79
    .line 80
    iget-object p1, p1, LN8/j;->f:LN8/j$a;

    .line 81
    .line 82
    invoke-interface {v2, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 83
    .line 84
    .line 85
    :cond_4
    :goto_1
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 93
    .line 94
    iget-object v4, p1, LN8/j;->g:LN8/j$b;

    .line 95
    .line 96
    const-wide/16 v5, 0x3e8

    .line 97
    .line 98
    iget-object p1, p1, LN8/j;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 99
    .line 100
    invoke-interface {p1, v4, v5, v6, v2}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 101
    .line 102
    .line 103
    new-instance p1, LU9/d;

    .line 104
    .line 105
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-direct {p1, v2}, LU9/d;-><init>(Landroid/content/Context;)V

    .line 110
    .line 111
    .line 112
    iget-object v2, p1, LU9/d;->c:LU9/a;

    .line 113
    .line 114
    const/4 v4, 0x0

    .line 115
    if-eqz v2, :cond_5

    .line 116
    .line 117
    const-string v2, "bookkeeper.db"

    .line 118
    .line 119
    iget-object v5, p1, LU9/d;->a:Landroid/content/Context;

    .line 120
    .line 121
    invoke-virtual {v5, v2}, Landroid/content/Context;->deleteDatabase(Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    iput-object v4, p1, LU9/d;->c:LU9/a;

    .line 125
    .line 126
    :cond_5
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->clear()V

    .line 131
    .line 132
    .line 133
    sget-object p1, Lja/c;->a:Lja/c;

    .line 134
    .line 135
    iput-object p0, v0, Lcom/apple/android/music/AppleMusicApplication$c;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 136
    .line 137
    iput v3, v0, Lcom/apple/android/music/AppleMusicApplication$c;->d:I

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 143
    .line 144
    sget-object p1, LXj/b;->b:LXj/b;

    .line 145
    .line 146
    new-instance v2, Lja/g;

    .line 147
    .line 148
    const/4 v3, 0x2

    .line 149
    invoke-direct {v2, v3, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p1, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    if-ne p1, v1, :cond_6

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    .line 161
    :goto_2
    if-ne p1, v1, :cond_7

    .line 162
    .line 163
    return-object v1

    .line 164
    :cond_7
    :goto_3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-static {p1}, LO8/a$a;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_8

    .line 181
    .line 182
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 183
    .line 184
    .line 185
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    invoke-static {}, LN5/Z;->e()LN5/Z;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    if-eqz p1, :cond_a

    .line 193
    .line 194
    const-string v0, "inapp_notification_periodic_sync"

    .line 195
    .line 196
    invoke-virtual {p1, v0}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 197
    .line 198
    .line 199
    const-string v0, "single_restore_work"

    .line 200
    .line 201
    invoke-virtual {p1, v0}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 202
    .line 203
    .line 204
    const-string v0, "single_sync_work"

    .line 205
    .line 206
    invoke-virtual {p1, v0}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 207
    .line 208
    .line 209
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-static {p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-interface {p1}, Lcom/apple/android/music/model/notifications/NotificationsDB;->deleteAllNotifications()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 218
    .line 219
    .line 220
    goto :goto_4

    .line 221
    :catch_0
    move-exception p1

    .line 222
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 223
    .line 224
    .line 225
    :goto_4
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-static {p1}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    const-string v0, "getInstance(...)"

    .line 234
    .line 235
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    const-string v0, "ArtworkRepairWorker"

    .line 239
    .line 240
    invoke-virtual {p1, v0}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 241
    .line 242
    .line 243
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {p1}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    const-string v0, "itfe"

    .line 252
    .line 253
    invoke-static {p1, v0}, Lcom/apple/android/music/storeapi/stores/StoreExtensionsKt;->removeCookieByName(Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    new-instance p1, Landroid/content/Intent;

    .line 257
    .line 258
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    const-class v1, Lcom/apple/android/music/player/MediaPlaybackService;

    .line 263
    .line 264
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 265
    .line 266
    .line 267
    const-string v0, "com.apple.android.music.playback.service.ACTION_LOGOUT"

    .line 268
    .line 269
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0, p1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 273
    .line 274
    .line 275
    sget-object p1, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 276
    .line 277
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->cleanup()V

    .line 282
    .line 283
    .line 284
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    if-eqz p0, :cond_9

    .line 296
    .line 297
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 298
    .line 299
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 300
    .line 301
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 302
    .line 303
    if-eq p0, p1, :cond_9

    .line 304
    .line 305
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    invoke-static {p0}, Lcom/apple/android/medialibrary/library/a;->Y(Landroid/content/Context;)Lzh/m;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    new-instance p1, LI6/P;

    .line 314
    .line 315
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 316
    .line 317
    .line 318
    sget-object v0, LFh/a;->e:LFh/a$j;

    .line 319
    .line 320
    invoke-virtual {p0, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 321
    .line 322
    .line 323
    goto :goto_5

    .line 324
    :cond_9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 325
    .line 326
    .line 327
    move-result-object p0

    .line 328
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    iget-object p1, p0, Llh/b;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 336
    .line 337
    monitor-enter p1

    .line 338
    :try_start_1
    iget-object p0, p0, Llh/b;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 339
    .line 340
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 341
    .line 342
    .line 343
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 344
    new-instance p0, Ljava/lang/Thread;

    .line 345
    .line 346
    new-instance p1, Lcom/apple/android/music/t;

    .line 347
    .line 348
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 349
    .line 350
    .line 351
    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 355
    .line 356
    .line 357
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 358
    .line 359
    return-object p0

    .line 360
    :catchall_0
    move-exception p0

    .line 361
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 362
    throw p0

    .line 363
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 364
    .line 365
    const-string p1, "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."

    .line 366
    .line 367
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    throw p0
.end method

.method public final k()V
    .locals 6

    .line 1
    invoke-static {}, Lj9/a$a;->a()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lja/c;->g()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-virtual {v0, v2}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCrashlyticsCollectionEnabled(Z)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/AndroidMediaServices$SVMediaServices;->init()V

    .line 20
    .line 21
    .line 22
    const-string v0, " - Apple Music Version "

    .line 23
    .line 24
    sget-object v2, LR6/b;->b:LW6/a;

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3}, Llb/a;->d()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v3, " Android "

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    sget-object v3, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v3, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    iget-object v3, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 70
    .line 71
    .line 72
    move-result-wide v4

    .line 73
    new-instance p0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v0, " / "

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catch_0
    move-exception p0

    .line 98
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 99
    .line 100
    .line 101
    :goto_0
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    sget-object v0, LR6/b;->b:LW6/a;

    .line 106
    .line 107
    if-nez v0, :cond_1

    .line 108
    .line 109
    new-instance v0, LW6/a;

    .line 110
    .line 111
    invoke-direct {v0}, LW6/a;-><init>()V

    .line 112
    .line 113
    .line 114
    sput-object v0, LR6/b;->b:LW6/a;

    .line 115
    .line 116
    :cond_1
    sput-object p0, LR6/b;->c:Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {}, Lja/c;->h()Z

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    sput-boolean p0, LR6/b;->d:Z

    .line 123
    .line 124
    new-instance p0, LS6/a;

    .line 125
    .line 126
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-direct {p0, v0}, LS6/a;-><init>(Landroid/content/Context;)V

    .line 131
    .line 132
    .line 133
    sget-object v0, LR6/b;->b:LW6/a;

    .line 134
    .line 135
    if-eqz v0, :cond_2

    .line 136
    .line 137
    sget-object v2, LWh/a;->c:LOh/f;

    .line 138
    .line 139
    iget-object v0, v0, LW6/a;->a:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v0, LXh/a;

    .line 142
    .line 143
    invoke-virtual {v0, v2}, Lzh/i;->l(LOh/f;)LKh/u;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0, v2}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v0, p0}, Lzh/i;->d(Lzh/k;)V

    .line 152
    .line 153
    .line 154
    :cond_2
    invoke-static {}, LR6/b;->g()V

    .line 155
    .line 156
    .line 157
    const-string p0, "AppleMusicApplication"

    .line 158
    .line 159
    const-string v0, "onCreate: AMLog initialization"

    .line 160
    .line 161
    invoke-static {p0, v0, v1}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :cond_3
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {p0, v1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCrashlyticsCollectionEnabled(Z)V

    .line 170
    .line 171
    .line 172
    return-void
.end method

.method public final l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$g;",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;",
            "LDh/e<",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "updateLibraryReason"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Llb/a;->f()Lmb/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v0, Lmb/b;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto/16 :goto_5

    .line 30
    .line 31
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/AppleMusicApplication;->g()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 44
    .line 45
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 49
    .line 50
    if-ne v0, v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/AppleMusicApplication;->g()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const/4 v1, 0x0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 64
    .line 65
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    move-object v0, v1

    .line 69
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    iget-boolean v0, p0, Lcom/apple/android/music/AppleMusicApplication;->b:Z

    .line 73
    .line 74
    if-nez v0, :cond_a

    .line 75
    .line 76
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 83
    .line 84
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    move-object v0, v1

    .line 88
    :goto_1
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIAL_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 89
    .line 90
    if-eq v0, v2, :cond_a

    .line 91
    .line 92
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-eqz v0, :cond_5

    .line 97
    .line 98
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 99
    .line 100
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    move-object v0, v1

    .line 104
    :goto_2
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 105
    .line 106
    if-ne v0, v2, :cond_6

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_6
    if-nez p2, :cond_7

    .line 110
    .line 111
    new-instance p2, LI3/F;

    .line 112
    .line 113
    const/4 v0, 0x4

    .line 114
    invoke-direct {p2, p0, v0}, LI3/F;-><init>(Ljava/lang/Object;I)V

    .line 115
    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_7
    new-instance v0, La7/a;

    .line 119
    .line 120
    const/4 v2, 0x1

    .line 121
    invoke-direct {v0, p0, v2, p2}, La7/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    move-object p2, v0

    .line 125
    :goto_3
    if-nez p3, :cond_8

    .line 126
    .line 127
    new-instance p3, LJ4/N0;

    .line 128
    .line 129
    const/4 v0, 0x5

    .line 130
    invoke-direct {p3, p0, v0}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 131
    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_8
    new-instance v0, Lcom/apple/android/music/r;

    .line 135
    .line 136
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/r;-><init>(Lcom/apple/android/music/AppleMusicApplication;LDh/e;)V

    .line 137
    .line 138
    .line 139
    move-object p3, v0

    .line 140
    :goto_4
    const/4 v0, 0x1

    .line 141
    iput-boolean v0, p0, Lcom/apple/android/music/AppleMusicApplication;->b:Z

    .line 142
    .line 143
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    iget-object v0, p0, Lcom/apple/android/music/AppleMusicApplication;->f:LKh/o;

    .line 147
    .line 148
    if-eqz v0, :cond_9

    .line 149
    .line 150
    new-instance v1, LJ4/Z;

    .line 151
    .line 152
    const/4 v2, 0x3

    .line 153
    invoke-direct {v1, p1, v2}, LJ4/Z;-><init>(Ljava/lang/Object;I)V

    .line 154
    .line 155
    .line 156
    const p1, 0x7fffffff

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v1, p1}, Lzh/i;->g(LDh/g;I)Lzh/i;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p1, v0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1, p2, p3}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    iput-object p1, p0, Lcom/apple/android/music/AppleMusicApplication;->y:LHh/i;

    .line 176
    .line 177
    return-void

    .line 178
    :cond_9
    const-string p0, "libraryLoadObservable"

    .line 179
    .line 180
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw v1

    .line 184
    :cond_a
    :goto_5
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    const-string v0, "newConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-super {p0, p1}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onCreate()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-super {v0}, Landroid/app/Application;->onCreate()V

    .line 5
    .line 6
    .line 7
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->T:Ljava/lang/UnsatisfiedLinkError;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    new-instance v3, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v4, "unsatisfiedLinkError: "

    .line 18
    .line 19
    invoke-static {v4, v2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v2, v2, Landroid/content/pm/ApplicationInfo;->nativeLibraryDir:Ljava/lang/String;

    .line 31
    .line 32
    const-string v4, "\n"

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    new-instance v5, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v6, "nativeLibraryDir: "

    .line 40
    .line 41
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    new-instance v5, Ljava/io/File;

    .line 55
    .line 56
    invoke-direct {v5, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-eqz v2, :cond_0

    .line 64
    .line 65
    invoke-static {v2}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    :goto_0
    invoke-virtual {v2}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_0

    .line 74
    .line 75
    invoke-virtual {v2}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2, v1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCrashlyticsCollectionEnabled(Z)V

    .line 93
    .line 94
    .line 95
    new-instance v2, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    const-string v4, "AppleMusicApplication - Could not load library "

    .line 98
    .line 99
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-static {v2}, Ldc/c;->b(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :cond_1
    invoke-static {}, Lja/U;->a()Z

    .line 113
    .line 114
    .line 115
    sget-object v2, Lja/L0;->r:Lai/t;

    .line 116
    .line 117
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    check-cast v2, LQj/x0;

    .line 122
    .line 123
    sget-object v2, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 124
    .line 125
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 130
    .line 131
    sget-object v3, LXj/b;->b:LXj/b;

    .line 132
    .line 133
    new-instance v4, Lcom/apple/android/music/AppleMusicApplication$b;

    .line 134
    .line 135
    const/4 v5, 0x2

    .line 136
    const/4 v6, 0x0

    .line 137
    invoke-direct {v4, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v2, v3, v6, v4, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 141
    .line 142
    .line 143
    iget-object v2, v0, Lcom/apple/android/music/AppleMusicApplication;->g:Ld7/a;

    .line 144
    .line 145
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    iget-object v4, v2, Ld7/a;->a:Ld7/a$a;

    .line 153
    .line 154
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    const-class v4, Ld7/a;

    .line 158
    .line 159
    sget-object v7, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 160
    .line 161
    invoke-virtual {v7, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    monitor-enter v4

    .line 166
    :try_start_0
    iget-object v7, v2, Ld7/a;->a:Ld7/a$a;

    .line 167
    .line 168
    sget-object v8, Ld7/a$b;->a:[I

    .line 169
    .line 170
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    aget v7, v8, v7

    .line 175
    .line 176
    if-eq v7, v1, :cond_12

    .line 177
    .line 178
    if-eq v7, v5, :cond_11

    .line 179
    .line 180
    const/4 v8, 0x3

    .line 181
    if-eq v7, v8, :cond_3

    .line 182
    .line 183
    const/4 v0, 0x4

    .line 184
    if-eq v7, v0, :cond_2

    .line 185
    .line 186
    new-instance v0, Lai/n;

    .line 187
    .line 188
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 189
    .line 190
    .line 191
    throw v0

    .line 192
    :catchall_0
    move-exception v0

    .line 193
    goto/16 :goto_9

    .line 194
    .line 195
    :cond_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 196
    .line 197
    const-string v1, "Can not start Init because Shutdown is still in progress."

    .line 198
    .line 199
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v0

    .line 203
    :cond_3
    sget-object v7, Ld7/a$a;->Initializing:Ld7/a$a;

    .line 204
    .line 205
    iput-object v7, v2, Ld7/a;->a:Ld7/a$a;

    .line 206
    .line 207
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 208
    .line 209
    monitor-exit v4

    .line 210
    :try_start_1
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 211
    .line 212
    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    .line 213
    .line 214
    .line 215
    iget-object v7, v2, Ld7/a;->b:Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 222
    .line 223
    .line 224
    move-result v9

    .line 225
    if-eqz v9, :cond_5

    .line 226
    .line 227
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    check-cast v9, Ld7/b;

    .line 232
    .line 233
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    invoke-interface {v9, v3, v4}, Ld7/b;->a(Landroid/content/Context;Ljava/util/LinkedHashMap;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    if-eqz v9, :cond_4

    .line 241
    .line 242
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    move-result-object v10

    .line 246
    invoke-virtual {v10}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v10

    .line 250
    invoke-interface {v4, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    goto :goto_2

    .line 254
    :catch_0
    move-exception v0

    .line 255
    goto/16 :goto_8

    .line 256
    .line 257
    :cond_4
    :goto_2
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_5
    const-class v3, Ld7/a;

    .line 264
    .line 265
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 266
    .line 267
    invoke-virtual {v4, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    monitor-enter v3

    .line 272
    :try_start_2
    sget-object v4, Ld7/a$a;->Initialized:Ld7/a$a;

    .line 273
    .line 274
    iput-object v4, v2, Ld7/a;->a:Ld7/a$a;

    .line 275
    .line 276
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 277
    .line 278
    monitor-exit v3

    .line 279
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    new-instance v2, LHd/b;

    .line 283
    .line 284
    const/4 v3, 0x5

    .line 285
    invoke-direct {v2, v3}, LHd/b;-><init>(I)V

    .line 286
    .line 287
    .line 288
    sput-object v2, LN8/j;->h:LHd/b;

    .line 289
    .line 290
    sget-object v2, LQb/a;->a:LQb/a;

    .line 291
    .line 292
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    sget-object v2, Lja/a1;->a:Lja/a1;

    .line 296
    .line 297
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    sget-object v2, Lja/a1;->I:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 301
    .line 302
    const/4 v3, 0x0

    .line 303
    invoke-virtual {v2, v3, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    if-nez v2, :cond_6

    .line 308
    .line 309
    goto :goto_3

    .line 310
    :cond_6
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 311
    .line 312
    sget-object v2, LXj/b;->b:LXj/b;

    .line 313
    .line 314
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    invoke-virtual {v2, v4}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    invoke-static {v2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    new-instance v4, Lja/d1;

    .line 327
    .line 328
    invoke-direct {v4, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 329
    .line 330
    .line 331
    invoke-static {v2, v6, v6, v4, v8}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 332
    .line 333
    .line 334
    sget-object v2, Lja/a1;->a:Lja/a1;

    .line 335
    .line 336
    :goto_3
    new-instance v2, Lcom/apple/android/music/AMApplicationObserver;

    .line 337
    .line 338
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    sget-object v7, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 343
    .line 344
    invoke-direct {v2, v4, v7}, Lcom/apple/android/music/AMApplicationObserver;-><init>(Landroid/content/Context;Landroidx/lifecycle/N;)V

    .line 345
    .line 346
    .line 347
    iput-object v2, v0, Lcom/apple/android/music/AppleMusicApplication;->j:Lcom/apple/android/music/AMApplicationObserver;

    .line 348
    .line 349
    iget-object v4, v7, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 350
    .line 351
    invoke-virtual {v4, v2}, Landroidx/lifecycle/D;->a(Landroidx/lifecycle/B;)V

    .line 352
    .line 353
    .line 354
    iget-object v2, v0, Lcom/apple/android/music/AppleMusicApplication;->j:Lcom/apple/android/music/AMApplicationObserver;

    .line 355
    .line 356
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0, v2}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 360
    .line 361
    .line 362
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    iget-object v4, v0, Lcom/apple/android/music/AppleMusicApplication;->j:Lcom/apple/android/music/AMApplicationObserver;

    .line 367
    .line 368
    new-instance v7, Landroid/content/IntentFilter;

    .line 369
    .line 370
    const-string v9, "android.intent.action.LOCALE_CHANGED"

    .line 371
    .line 372
    invoke-direct {v7, v9}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2, v4, v7}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 376
    .line 377
    .line 378
    new-instance v2, Lq8/W2;

    .line 379
    .line 380
    invoke-direct {v2}, Lq8/W2;-><init>()V

    .line 381
    .line 382
    .line 383
    sput-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 384
    .line 385
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    invoke-virtual {v2, v1, v0, v3}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 390
    .line 391
    .line 392
    sget-object v2, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 393
    .line 394
    sput-object v2, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 395
    .line 396
    sget-boolean v2, Lbd/k;->g:Z

    .line 397
    .line 398
    if-nez v2, :cond_10

    .line 399
    .line 400
    const v2, 0x7f0a060a

    .line 401
    .line 402
    .line 403
    sput v2, Lbd/k;->h:I

    .line 404
    .line 405
    sget-object v2, Li7/e;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 406
    .line 407
    new-instance v2, Lad/h;

    .line 408
    .line 409
    invoke-direct {v2}, Lad/h;-><init>()V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v2}, Lad/a;->c()Lad/a;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    check-cast v2, Lad/h;

    .line 417
    .line 418
    sput-object v2, Li7/e;->e:Lad/h;

    .line 419
    .line 420
    sget-object v2, Lja/c;->a:Lja/c;

    .line 421
    .line 422
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 423
    .line 424
    .line 425
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    sget-object v7, Lja/c;->T:LO2/e$a;

    .line 434
    .line 435
    invoke-virtual {v2, v7, v4}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v2

    .line 439
    check-cast v2, Ljava/lang/Number;

    .line 440
    .line 441
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 442
    .line 443
    .line 444
    move-result v2

    .line 445
    sget-object v4, Li7/e;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 446
    .line 447
    new-instance v7, Ldd/d;

    .line 448
    .line 449
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    invoke-direct {v7, v2}, Ldd/d;-><init>(Ljava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v4, v7}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    const/16 v2, 0xf

    .line 460
    .line 461
    new-array v4, v2, [I

    .line 462
    .line 463
    sput-object v4, Li7/e;->g:[I

    .line 464
    .line 465
    :goto_4
    if-ge v3, v2, :cond_7

    .line 466
    .line 467
    sget-object v4, Li7/e;->g:[I

    .line 468
    .line 469
    mul-int/lit8 v7, v3, 0x32

    .line 470
    .line 471
    add-int/lit8 v7, v7, 0x64

    .line 472
    .line 473
    aput v7, v4, v3

    .line 474
    .line 475
    add-int/2addr v3, v1

    .line 476
    goto :goto_4

    .line 477
    :cond_7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 478
    .line 479
    .line 480
    move-result-object v3

    .line 481
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 482
    .line 483
    .line 484
    move-result-object v3

    .line 485
    const v4, 0x7f0705a1

    .line 486
    .line 487
    .line 488
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 489
    .line 490
    .line 491
    sget-object v3, Li7/f;->INSTANCE:Li7/f;

    .line 492
    .line 493
    invoke-virtual {v3}, Li7/f;->n()V

    .line 494
    .line 495
    .line 496
    sget-object v3, Li7/j;->INSTANCE:Li7/j;

    .line 497
    .line 498
    invoke-virtual {v3}, Li7/j;->t()V

    .line 499
    .line 500
    .line 501
    new-instance v3, Lcom/apple/android/music/y;

    .line 502
    .line 503
    invoke-direct {v3}, Lcom/airbnb/epoxy/Carousel$c;-><init>()V

    .line 504
    .line 505
    .line 506
    invoke-static {v3}, Lcom/airbnb/epoxy/Carousel;->setDefaultGlobalSnapHelperFactory(Lcom/airbnb/epoxy/Carousel$c;)V

    .line 507
    .line 508
    .line 509
    new-instance v3, Lm9/b;

    .line 510
    .line 511
    invoke-direct {v3}, Lm9/b;-><init>()V

    .line 512
    .line 513
    .line 514
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 515
    .line 516
    new-instance v7, Ldc/c;

    .line 517
    .line 518
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 519
    .line 520
    .line 521
    new-instance v9, Lm9/a;

    .line 522
    .line 523
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 524
    .line 525
    .line 526
    new-instance v10, LB9/h;

    .line 527
    .line 528
    invoke-direct {v10, v3}, LB9/h;-><init>(Ls9/c;)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {v4, v3, v7, v9, v10}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->init(Ls9/c;Ls9/a;Ls9/b;LB9/a;)V

    .line 532
    .line 533
    .line 534
    sget-object v4, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 535
    .line 536
    invoke-static {v4}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 537
    .line 538
    .line 539
    move-result-object v7

    .line 540
    sget-object v9, LNj/Y;->a:LXj/c;

    .line 541
    .line 542
    sget-object v9, LXj/b;->b:LXj/b;

    .line 543
    .line 544
    new-instance v10, Lcom/apple/android/music/v;

    .line 545
    .line 546
    invoke-direct {v10, v3, v6}, Lcom/apple/android/music/v;-><init>(Lm9/b;Lkotlin/coroutines/Continuation;)V

    .line 547
    .line 548
    .line 549
    invoke-static {v7, v9, v6, v10, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 550
    .line 551
    .line 552
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->k()V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->i()Z

    .line 556
    .line 557
    .line 558
    move-result v3

    .line 559
    const-string v7, "networkType"

    .line 560
    .line 561
    const-string v10, "getInstance(...)"

    .line 562
    .line 563
    const-class v11, Lcom/apple/android/music/common/audioanalysis/AudioAnalysisSanitizerWorker;

    .line 564
    .line 565
    const-string v12, "AudioAnalysisSanitizer"

    .line 566
    .line 567
    if-eqz v3, :cond_8

    .line 568
    .line 569
    new-instance v3, LM5/u$a;

    .line 570
    .line 571
    invoke-direct {v3, v11}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 572
    .line 573
    .line 574
    iget-object v11, v3, LM5/E$a;->c:Ljava/util/Set;

    .line 575
    .line 576
    invoke-interface {v11, v12}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    invoke-virtual {v3}, LM5/E$a;->a()LM5/E;

    .line 580
    .line 581
    .line 582
    move-result-object v3

    .line 583
    check-cast v3, LM5/u;

    .line 584
    .line 585
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 586
    .line 587
    .line 588
    move-result-object v11

    .line 589
    invoke-static {v11}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 590
    .line 591
    .line 592
    move-result-object v11

    .line 593
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    sget-object v13, LM5/j;->REPLACE:LM5/j;

    .line 597
    .line 598
    invoke-virtual {v11, v12, v13, v3}, LM5/D;->a(Ljava/lang/String;LM5/j;LM5/u;)LM5/v;

    .line 599
    .line 600
    .line 601
    move-object/from16 v25, v9

    .line 602
    .line 603
    goto :goto_5

    .line 604
    :cond_8
    new-instance v3, Landroidx/work/impl/utils/h;

    .line 605
    .line 606
    sget-object v3, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 607
    .line 608
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 609
    .line 610
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 611
    .line 612
    .line 613
    sget-object v15, LM5/s;->UNMETERED:LM5/s;

    .line 614
    .line 615
    invoke-static {v15, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 616
    .line 617
    .line 618
    new-instance v14, Landroidx/work/impl/utils/h;

    .line 619
    .line 620
    invoke-direct {v14, v6}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 621
    .line 622
    .line 623
    new-instance v13, LM5/B$a;

    .line 624
    .line 625
    move-object/from16 v25, v9

    .line 626
    .line 627
    const-wide/16 v8, 0x3

    .line 628
    .line 629
    sget-object v5, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 630
    .line 631
    invoke-direct {v13, v11, v8, v9, v5}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 632
    .line 633
    .line 634
    invoke-static {v3}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 635
    .line 636
    .line 637
    move-result-object v24

    .line 638
    move-object v3, v13

    .line 639
    new-instance v13, LM5/e;

    .line 640
    .line 641
    const/16 v17, 0x0

    .line 642
    .line 643
    const-wide/16 v20, -0x1

    .line 644
    .line 645
    const/16 v16, 0x0

    .line 646
    .line 647
    const/16 v18, 0x0

    .line 648
    .line 649
    const/16 v19, 0x0

    .line 650
    .line 651
    move-wide/from16 v22, v20

    .line 652
    .line 653
    invoke-direct/range {v13 .. v24}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 654
    .line 655
    .line 656
    iget-object v5, v3, LM5/E$a;->b:LU5/z;

    .line 657
    .line 658
    iput-object v13, v5, LU5/z;->j:LM5/e;

    .line 659
    .line 660
    iget-object v5, v3, LM5/E$a;->c:Ljava/util/Set;

    .line 661
    .line 662
    invoke-interface {v5, v12}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    invoke-virtual {v3}, LM5/E$a;->a()LM5/E;

    .line 666
    .line 667
    .line 668
    move-result-object v3

    .line 669
    check-cast v3, LM5/B;

    .line 670
    .line 671
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 672
    .line 673
    .line 674
    move-result-object v5

    .line 675
    invoke-static {v5}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 676
    .line 677
    .line 678
    move-result-object v5

    .line 679
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 680
    .line 681
    .line 682
    sget-object v8, LM5/i;->KEEP:LM5/i;

    .line 683
    .line 684
    invoke-virtual {v5, v12, v8, v3}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 685
    .line 686
    .line 687
    :goto_5
    new-instance v3, Landroidx/work/impl/utils/h;

    .line 688
    .line 689
    sget-object v3, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 690
    .line 691
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 692
    .line 693
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 694
    .line 695
    .line 696
    sget-object v13, LM5/s;->UNMETERED:LM5/s;

    .line 697
    .line 698
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 699
    .line 700
    .line 701
    new-instance v12, Landroidx/work/impl/utils/h;

    .line 702
    .line 703
    invoke-direct {v12, v6}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 704
    .line 705
    .line 706
    new-instance v5, LM5/B$a;

    .line 707
    .line 708
    int-to-long v7, v2

    .line 709
    sget-object v2, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 710
    .line 711
    const-class v9, Lcom/apple/android/music/common/audioanalysis/AudioAnalysisRefreshWorker;

    .line 712
    .line 713
    invoke-direct {v5, v9, v7, v8, v2}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 714
    .line 715
    .line 716
    invoke-static {v3}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 717
    .line 718
    .line 719
    move-result-object v22

    .line 720
    new-instance v11, LM5/e;

    .line 721
    .line 722
    const/4 v15, 0x0

    .line 723
    const-wide/16 v18, -0x1

    .line 724
    .line 725
    const/4 v14, 0x1

    .line 726
    const/16 v16, 0x0

    .line 727
    .line 728
    const/16 v17, 0x0

    .line 729
    .line 730
    move-wide/from16 v20, v18

    .line 731
    .line 732
    invoke-direct/range {v11 .. v22}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 733
    .line 734
    .line 735
    iget-object v2, v5, LM5/E$a;->b:LU5/z;

    .line 736
    .line 737
    iput-object v11, v2, LU5/z;->j:LM5/e;

    .line 738
    .line 739
    const-string v2, "AudioAnalysisRefresh"

    .line 740
    .line 741
    iget-object v3, v5, LM5/E$a;->c:Ljava/util/Set;

    .line 742
    .line 743
    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 744
    .line 745
    .line 746
    invoke-virtual {v5}, LM5/E$a;->a()LM5/E;

    .line 747
    .line 748
    .line 749
    move-result-object v3

    .line 750
    check-cast v3, LM5/B;

    .line 751
    .line 752
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 753
    .line 754
    .line 755
    move-result-object v5

    .line 756
    invoke-static {v5}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 757
    .line 758
    .line 759
    move-result-object v5

    .line 760
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 761
    .line 762
    .line 763
    sget-object v7, LM5/i;->KEEP:LM5/i;

    .line 764
    .line 765
    invoke-virtual {v5, v2, v7, v3}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 766
    .line 767
    .line 768
    iget-object v2, v0, Lcom/apple/android/music/AppleMusicApplication;->j:Lcom/apple/android/music/AMApplicationObserver;

    .line 769
    .line 770
    if-eqz v2, :cond_9

    .line 771
    .line 772
    iget-object v9, v2, Lcom/apple/android/music/AMApplicationObserver;->b:Landroidx/lifecycle/N;

    .line 773
    .line 774
    if-eqz v9, :cond_9

    .line 775
    .line 776
    sget-object v7, Lcom/apple/android/music/data/emoji/EmojiProvider;->Companion:Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;

    .line 777
    .line 778
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 779
    .line 780
    .line 781
    move-result-object v8

    .line 782
    const/4 v10, 0x0

    .line 783
    const/4 v11, 0x4

    .line 784
    const/4 v12, 0x0

    .line 785
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;->init$default(Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;ILjava/lang/Object;)V

    .line 786
    .line 787
    .line 788
    :cond_9
    sget-object v2, Lja/Y;->a:Lja/Y;

    .line 789
    .line 790
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 791
    .line 792
    .line 793
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 794
    .line 795
    .line 796
    move-result-object v2

    .line 797
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 798
    .line 799
    sget-object v5, Lja/Y;->r:LO2/e$a;

    .line 800
    .line 801
    invoke-virtual {v2, v5, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    check-cast v2, Ljava/lang/Boolean;

    .line 806
    .line 807
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 808
    .line 809
    .line 810
    move-result v2

    .line 811
    if-nez v2, :cond_a

    .line 812
    .line 813
    sget-object v2, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 814
    .line 815
    invoke-virtual {v2}, Lcom/apple/android/music/utils/s$b;->a()Lcom/apple/android/music/utils/s;

    .line 816
    .line 817
    .line 818
    move-result-object v2

    .line 819
    sget-object v3, Lcom/apple/android/music/utils/s$a;->ON_CREATE_APP:Lcom/apple/android/music/utils/s$a;

    .line 820
    .line 821
    const-string v5, "auditSource"

    .line 822
    .line 823
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    const-wide/16 v7, -0x1

    .line 827
    .line 828
    invoke-virtual {v2, v3, v7, v8, v1}, Lcom/apple/android/music/utils/s;->f(Lcom/apple/android/music/utils/s$a;JZ)V

    .line 829
    .line 830
    .line 831
    :cond_a
    invoke-static {v4}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 832
    .line 833
    .line 834
    move-result-object v1

    .line 835
    new-instance v2, Lcom/apple/android/music/z;

    .line 836
    .line 837
    const/4 v3, 0x2

    .line 838
    invoke-direct {v2, v3, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 839
    .line 840
    .line 841
    move-object/from16 v5, v25

    .line 842
    .line 843
    invoke-static {v1, v5, v6, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 844
    .line 845
    .line 846
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 847
    .line 848
    .line 849
    move-result-object v1

    .line 850
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 851
    .line 852
    .line 853
    move-result v1

    .line 854
    if-eqz v1, :cond_c

    .line 855
    .line 856
    iget-boolean v1, v0, Lcom/apple/android/music/AppleMusicApplication;->M:Z

    .line 857
    .line 858
    if-eqz v1, :cond_b

    .line 859
    .line 860
    goto :goto_6

    .line 861
    :cond_b
    new-instance v1, Lcom/apple/android/music/w;

    .line 862
    .line 863
    invoke-direct {v1, v0}, Lcom/apple/android/music/w;-><init>(Lcom/apple/android/music/AppleMusicApplication;)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {v0, v1}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 867
    .line 868
    .line 869
    :cond_c
    :goto_6
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 870
    .line 871
    .line 872
    move-result-object v1

    .line 873
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 874
    .line 875
    .line 876
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 877
    .line 878
    .line 879
    move-result-object v1

    .line 880
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 881
    .line 882
    .line 883
    move-result v1

    .line 884
    if-eqz v1, :cond_d

    .line 885
    .line 886
    new-instance v1, Lcom/apple/android/music/E;

    .line 887
    .line 888
    const/4 v3, 0x2

    .line 889
    invoke-direct {v1, v3, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 890
    .line 891
    .line 892
    const-string v2, "AppleMusicApplication"

    .line 893
    .line 894
    invoke-static {v2, v5, v1}, Lcom/apple/android/music/utils/H;->a(Ljava/lang/String;LNj/C;Loi/p;)V

    .line 895
    .line 896
    .line 897
    :cond_d
    invoke-static {v4}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 898
    .line 899
    .line 900
    move-result-object v1

    .line 901
    new-instance v2, Lcom/apple/android/music/A;

    .line 902
    .line 903
    invoke-direct {v2, v0, v6}, Lcom/apple/android/music/A;-><init>(Lcom/apple/android/music/AppleMusicApplication;Lkotlin/coroutines/Continuation;)V

    .line 904
    .line 905
    .line 906
    const/4 v3, 0x3

    .line 907
    invoke-static {v1, v6, v6, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 908
    .line 909
    .line 910
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 911
    .line 912
    .line 913
    move-result-object v1

    .line 914
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 915
    .line 916
    .line 917
    move-result-object v1

    .line 918
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 919
    .line 920
    .line 921
    move-result v1

    .line 922
    if-eqz v1, :cond_f

    .line 923
    .line 924
    sget-object v1, LQb/a;->a:LQb/a;

    .line 925
    .line 926
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 927
    .line 928
    .line 929
    invoke-static {}, LQb/a;->h()Z

    .line 930
    .line 931
    .line 932
    move-result v1

    .line 933
    if-eqz v1, :cond_e

    .line 934
    .line 935
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->g()V

    .line 936
    .line 937
    .line 938
    :cond_e
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 939
    .line 940
    .line 941
    move-result-object v1

    .line 942
    invoke-static {v1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendRegistrationToServer(Landroid/content/Context;)V

    .line 943
    .line 944
    .line 945
    :cond_f
    invoke-static {}, LNj/H;->b()LUj/d;

    .line 946
    .line 947
    .line 948
    move-result-object v1

    .line 949
    new-instance v2, Lcom/apple/android/music/x;

    .line 950
    .line 951
    invoke-direct {v2, v0, v6}, Lcom/apple/android/music/x;-><init>(Lcom/apple/android/music/AppleMusicApplication;Lkotlin/coroutines/Continuation;)V

    .line 952
    .line 953
    .line 954
    const/4 v3, 0x3

    .line 955
    invoke-static {v1, v6, v6, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 956
    .line 957
    .line 958
    :try_start_3
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 959
    .line 960
    .line 961
    move-result-object v1

    .line 962
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v1

    .line 966
    invoke-virtual {v0, v1}, Lcom/apple/android/music/AppleMusicApplication;->c(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 967
    .line 968
    .line 969
    goto :goto_7

    .line 970
    :catch_1
    move-exception v0

    .line 971
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 972
    .line 973
    .line 974
    :goto_7
    sget-object v0, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 975
    .line 976
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    new-instance v1, Lcom/apple/android/music/C;

    .line 981
    .line 982
    const/4 v3, 0x2

    .line 983
    invoke-direct {v1, v3, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 984
    .line 985
    .line 986
    const/4 v3, 0x3

    .line 987
    invoke-static {v0, v6, v6, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 988
    .line 989
    .line 990
    return-void

    .line 991
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 992
    .line 993
    const-string v1, "You cannot set the tag id more than once or change the tag id after the first request has been made"

    .line 994
    .line 995
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 996
    .line 997
    .line 998
    throw v0

    .line 999
    :catchall_1
    move-exception v0

    .line 1000
    monitor-exit v3

    .line 1001
    throw v0

    .line 1002
    :goto_8
    const-class v1, Ld7/a;

    .line 1003
    .line 1004
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 1005
    .line 1006
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v1

    .line 1010
    monitor-enter v1

    .line 1011
    :try_start_4
    sget-object v3, Ld7/a$a;->Uninitialized:Ld7/a$a;

    .line 1012
    .line 1013
    iput-object v3, v2, Ld7/a;->a:Ld7/a$a;

    .line 1014
    .line 1015
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 1016
    .line 1017
    monitor-exit v1

    .line 1018
    throw v0

    .line 1019
    :catchall_2
    move-exception v0

    .line 1020
    monitor-exit v1

    .line 1021
    throw v0

    .line 1022
    :cond_11
    :try_start_5
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1023
    .line 1024
    const-string v1, "Second call to init! Modules are already initialized."

    .line 1025
    .line 1026
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1027
    .line 1028
    .line 1029
    throw v0

    .line 1030
    :cond_12
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1031
    .line 1032
    const-string v1, "Second call to init! Modules are already initializing."

    .line 1033
    .line 1034
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1035
    .line 1036
    .line 1037
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 1038
    :goto_9
    monitor-exit v4

    .line 1039
    throw v0
.end method

.method public final onEventMainThread(Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p0, p1, Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;->a:Z

    .line 7
    .line 8
    invoke-static {p0}, Lja/L0;->g(Z)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Application;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    const-string p0, "TrimMemory"

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/utils/r0;->a(Ljava/lang/String;)Landroid/util/Pair;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/16 v0, 0x14

    .line 11
    .line 12
    if-eq p1, v0, :cond_0

    .line 13
    .line 14
    const/16 v0, 0x28

    .line 15
    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v1, "LEVEL_"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object p0, p0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    return-void
.end method
