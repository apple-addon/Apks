.class public final Lcom/apple/android/music/A$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/A;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/A$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/AppleMusicApplication;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/AppleMusicApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/A$a;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LP9/a;

    .line 2
    .line 3
    iget-object v0, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/A$a$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/A$a;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq v0, v2, :cond_7

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-eq v0, v2, :cond_5

    .line 21
    .line 22
    const/4 p0, 0x3

    .line 23
    if-eq v0, p0, :cond_1

    .line 24
    .line 25
    const/4 p0, 0x4

    .line 26
    if-eq v0, p0, :cond_0

    .line 27
    .line 28
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 29
    .line 30
    new-instance p0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string p2, "Unhandled filtered appEvent: "

    .line 33
    .line 34
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const-string p1, "AppleMusicApplication"

    .line 47
    .line 48
    invoke-static {p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    invoke-static {p0}, LNj/K;->c(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 57
    .line 58
    invoke-static {}, Lja/U;->c()Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Lja/U;->b(Landroid/content/Context;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eq p0, p1, :cond_4

    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    iget-object p1, p1, LP9/a;->b:Ljava/lang/Object;

    .line 85
    .line 86
    instance-of p2, p1, Ljava/lang/Long;

    .line 87
    .line 88
    if-eqz p2, :cond_2

    .line 89
    .line 90
    move-object v1, p1

    .line 91
    check-cast v1, Ljava/lang/Long;

    .line 92
    .line 93
    :cond_2
    if-eqz v1, :cond_3

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 96
    .line 97
    .line 98
    move-result-wide p1

    .line 99
    goto :goto_0

    .line 100
    :cond_3
    const-wide/16 p1, 0x0

    .line 101
    .line 102
    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setAgeVerificationExpirationDate(J)V

    .line 103
    .line 104
    .line 105
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 106
    .line 107
    invoke-static {}, Lja/U;->c()Z

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {p1}, Lja/U;->b(Landroid/content/Context;)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eq p0, p1, :cond_4

    .line 120
    .line 121
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 126
    .line 127
    .line 128
    :cond_4
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_5
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/AppleMusicApplication;->b(Lcom/apple/android/music/AppleMusicApplication;LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 136
    .line 137
    if-ne p0, p1, :cond_6

    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :cond_7
    invoke-static {}, LA/b;->g()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_a

    .line 148
    .line 149
    iget-object p1, p0, Lcom/apple/android/music/AppleMusicApplication;->j:Lcom/apple/android/music/AMApplicationObserver;

    .line 150
    .line 151
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Lcom/apple/android/music/AMApplicationObserver;->c()V

    .line 155
    .line 156
    .line 157
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->enqueueRestoreInappNotificationsJob()V

    .line 158
    .line 159
    .line 160
    invoke-static {}, LU9/d;->b()V

    .line 161
    .line 162
    .line 163
    invoke-static {}, LU9/d;->b()V

    .line 164
    .line 165
    .line 166
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 167
    .line 168
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-static {p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendRegistrationToServer(Landroid/content/Context;)V

    .line 173
    .line 174
    .line 175
    const-string p1, "cip_code_engagementCheckInProgress"

    .line 176
    .line 177
    invoke-static {p1}, Lja/a1;->l(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    if-eqz p1, :cond_8

    .line 193
    .line 194
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Account;->getStoreFront()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    goto :goto_2

    .line 199
    :cond_8
    move-object p1, v1

    .line 200
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication;->e:Ljava/lang/String;

    .line 201
    .line 202
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    if-nez p0, :cond_9

    .line 207
    .line 208
    new-instance p0, LP9/a;

    .line 209
    .line 210
    sget-object p2, Lcom/apple/android/music/viewmodel/e;->STORE_FRONT_UPDATE:Lcom/apple/android/music/viewmodel/e;

    .line 211
    .line 212
    invoke-direct {p0, p2, v1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 216
    .line 217
    .line 218
    sget-object p0, Lja/c;->a:Lja/c;

    .line 219
    .line 220
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    sget-object p2, Lja/c;->r:LO2/e$a;

    .line 228
    .line 229
    invoke-virtual {p0, p2, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_a
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 236
    .line 237
    invoke-virtual {p0, p2}, Lcom/apple/android/music/AppleMusicApplication;->j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 242
    .line 243
    if-ne p0, p1, :cond_b

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 247
    .line 248
    :goto_3
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 249
    .line 250
    if-ne p0, p1, :cond_c

    .line 251
    .line 252
    return-object p0

    .line 253
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    .line 255
    return-object p0
.end method
