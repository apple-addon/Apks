.class public final Ljb/h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/storeapi/model/ErrorCode;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.AuthenticationCoordinator$signOut$2"
    f = "AuthenticationCoordinator.kt"
    l = {
        0x67
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljb/a;


# direct methods
.method public constructor <init>(Ljb/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljb/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljb/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ljb/h;->b:Ljb/a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljb/h;

    .line 2
    .line 3
    iget-object p0, p0, Ljb/h;->b:Ljb/a;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Ljb/h;-><init>(Ljb/a;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljb/h;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljb/h;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljb/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Ljb/h;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Ljb/h;->b:Ljb/a;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, v3, Ljb/a;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {}, LJ3/F;->b()J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi;->Companion:Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi$Companion;

    .line 34
    .line 35
    iput v2, p0, Ljb/h;->a:I

    .line 36
    .line 37
    invoke-static {v4, v5, p0}, LHb/x;->a(JLgi/c;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-ne p1, v0, :cond_2

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;->getStatus()Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-nez p0, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_4

    .line 58
    .line 59
    :goto_1
    new-instance v4, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 60
    .line 61
    sget-object v5, Lcom/apple/android/music/storeapi/model/Error;->HttpRequestFailed:Lcom/apple/android/music/storeapi/model/Error;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;->getStatus()Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    new-instance p1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v0, "Failed to sign out. Protocol status: "

    .line 70
    .line 71
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    const/4 v9, 0x0

    .line 82
    const/4 v7, 0x0

    .line 83
    const/4 v8, 0x4

    .line 84
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 85
    .line 86
    .line 87
    return-object v4

    .line 88
    :cond_4
    iget-object p0, v3, Ljb/a;->a:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz p0, :cond_6

    .line 103
    .line 104
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 113
    .line 114
    .line 115
    move-result-wide v0

    .line 116
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_5

    .line 121
    .line 122
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v0}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-interface {v0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->removeProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 150
    .line 151
    .line 152
    move-result-wide v0

    .line 153
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->setSignedOutDsid(J)V

    .line 154
    .line 155
    .line 156
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p1}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/Account;->clearxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)V

    .line 165
    .line 166
    .line 167
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-interface {p1, p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->removeAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 176
    .line 177
    .line 178
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p1}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 187
    .line 188
    .line 189
    move-result-wide v0

    .line 190
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->clear(J)V

    .line 191
    .line 192
    .line 193
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-virtual {p0}, Llb/b;->g()Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;->clear()V

    .line 202
    .line 203
    .line 204
    :cond_6
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    iget-object p0, p0, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 213
    .line 214
    sget-object p1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 215
    .line 216
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    sget-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 220
    .line 221
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/foothill/impl/a;->c(J)V

    .line 222
    .line 223
    .line 224
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    iget-object p0, p0, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 233
    .line 234
    sget-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->g:J

    .line 235
    .line 236
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/foothill/impl/a;->c(J)V

    .line 237
    .line 238
    .line 239
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 240
    .line 241
    :catch_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->clearActive()V

    .line 250
    .line 251
    .line 252
    new-instance v0, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 253
    .line 254
    sget-object v1, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 255
    .line 256
    const/4 v2, 0x0

    .line 257
    const/4 v3, 0x0

    .line 258
    const/4 v4, 0x6

    .line 259
    const/4 v5, 0x0

    .line 260
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 261
    .line 262
    .line 263
    return-object v0
.end method
