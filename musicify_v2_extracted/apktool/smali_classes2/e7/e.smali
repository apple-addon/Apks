.class public final Le7/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Le7/e;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Le7/e;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public static a(Lgk/l;)Ljava/lang/String;
    .locals 2

    .line 1
    instance-of v0, p0, Lgk/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p0, Lgk/B;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p0, v1

    .line 10
    :goto_0
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    return-object v1
.end method


# virtual methods
.method public final addCookieForAccount-v3sQxsQ(JLjava/lang/String;Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/16 p0, 0xa

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getExpirationTimePoint()Ljava/lang/Long;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getDomain()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string p3, "."

    .line 17
    .line 18
    const/4 p5, 0x0

    .line 19
    invoke-static {p0, p3, p5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    const/4 p3, 0x1

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getDomain()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p3, p0}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getDomain()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    :goto_0
    new-instance v0, Ljk/l$a;

    .line 40
    .line 41
    invoke-direct {v0}, Ljk/l$a;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "name"

    .line 49
    .line 50
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_8

    .line 66
    .line 67
    iput-object v1, v0, Ljk/l$a;->a:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getValue()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    const-string v2, "value"

    .line 74
    .line 75
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_7

    .line 91
    .line 92
    iput-object v1, v0, Ljk/l$a;->b:Ljava/lang/String;

    .line 93
    .line 94
    const-string v1, "domain"

    .line 95
    .line 96
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {p0}, LBh/b;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_6

    .line 104
    .line 105
    iput-object v1, v0, Ljk/l$a;->d:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getPath()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    const-string v1, "path"

    .line 112
    .line 113
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const-string v1, "/"

    .line 117
    .line 118
    invoke-static {p0, v1, p5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 119
    .line 120
    .line 121
    move-result p5

    .line 122
    if-eqz p5, :cond_5

    .line 123
    .line 124
    iput-object p0, v0, Ljk/l$a;->e:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getExpirationTimePoint()Ljava/lang/Long;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-eqz p0, :cond_3

    .line 131
    .line 132
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 133
    .line 134
    .line 135
    move-result-wide v1

    .line 136
    const-wide/16 v3, 0x0

    .line 137
    .line 138
    cmp-long p0, v1, v3

    .line 139
    .line 140
    if-gtz p0, :cond_1

    .line 141
    .line 142
    const-wide/high16 v1, -0x8000000000000000L

    .line 143
    .line 144
    :cond_1
    const-wide v3, 0xe677d21fdbffL

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    cmp-long p0, v1, v3

    .line 150
    .line 151
    if-lez p0, :cond_2

    .line 152
    .line 153
    move-wide v1, v3

    .line 154
    :cond_2
    iput-wide v1, v0, Ljk/l$a;->c:J

    .line 155
    .line 156
    iput-boolean p3, v0, Ljk/l$a;->g:Z

    .line 157
    .line 158
    :cond_3
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->isSecureOnly()Z

    .line 159
    .line 160
    .line 161
    move-result p0

    .line 162
    if-eqz p0, :cond_4

    .line 163
    .line 164
    iput-boolean p3, v0, Ljk/l$a;->f:Z

    .line 165
    .line 166
    :cond_4
    invoke-virtual {v0}, Ljk/l$a;->a()Ljk/l;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-virtual {p0}, Ljk/l;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 174
    .line 175
    .line 176
    move-result-object p3

    .line 177
    invoke-virtual {p3}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 178
    .line 179
    .line 180
    move-result-object p3

    .line 181
    invoke-virtual {p0}, Ljk/l;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-interface {p3, p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->setCookieFromHeaderValue(Ljava/lang/String;J)V

    .line 186
    .line 187
    .line 188
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    return-object p0

    .line 191
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 192
    .line 193
    const-string p1, "path must start with \'/\'"

    .line 194
    .line 195
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p0

    .line 199
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 200
    .line 201
    const-string p2, "unexpected domain: "

    .line 202
    .line 203
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    throw p1

    .line 211
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 212
    .line 213
    const-string p1, "value is not trimmed"

    .line 214
    .line 215
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw p0

    .line 219
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 220
    .line 221
    const-string p1, "name is not trimmed"

    .line 222
    .line 223
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw p0
.end method

.method public final getAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "StoreFrontIdentifier"

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;->valueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->accounts()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/Iterable;

    .line 28
    .line 29
    new-instance v2, Ljava/util/ArrayList;

    .line 30
    .line 31
    const/16 v3, 0xa

    .line 32
    .line 33
    invoke-static {v1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_f

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Lcom/apple/android/music/storeapi/model/Account;

    .line 55
    .line 56
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 57
    .line 58
    .line 59
    move-result-wide v5

    .line 60
    const-wide/16 v7, 0x0

    .line 61
    .line 62
    cmp-long v5, v5, v7

    .line 63
    .line 64
    if-eqz v5, :cond_0

    .line 65
    .line 66
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getStoreFront()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-nez v5, :cond_2

    .line 75
    .line 76
    :cond_0
    if-nez v0, :cond_1

    .line 77
    .line 78
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getStoreFront()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    goto :goto_1

    .line 83
    :cond_1
    move-object v5, v0

    .line 84
    :goto_1
    invoke-virtual {v4, v5}, Lcom/apple/android/music/storeapi/model/Account;->setStoreFront(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    sget-object v5, Le7/a;->b:Le7/a$a;

    .line 88
    .line 89
    invoke-interface {v5}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getAccountClientIdentifier()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    const-string v6, "getAccountClientIdentifier(...)"

    .line 94
    .line 95
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 99
    .line 100
    .line 101
    move-result-wide v9

    .line 102
    cmp-long v6, v9, v7

    .line 103
    .line 104
    const/4 v9, 0x0

    .line 105
    if-nez v6, :cond_3

    .line 106
    .line 107
    const/4 v6, 0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_3
    move v6, v9

    .line 110
    :goto_2
    if-eqz v6, :cond_4

    .line 111
    .line 112
    sget-object v10, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->Companion:Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;

    .line 113
    .line 114
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;->local()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    goto :goto_3

    .line 119
    :cond_4
    new-instance v11, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 120
    .line 121
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getAltDsid()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 126
    .line 127
    .line 128
    move-result-wide v13

    .line 129
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getId()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v15

    .line 133
    const/16 v16, 0x0

    .line 134
    .line 135
    invoke-direct/range {v11 .. v16}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 136
    .line 137
    .line 138
    move-object v10, v11

    .line 139
    :goto_3
    new-instance v11, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 140
    .line 141
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getGuid()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    sget-object v13, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap$Companion;

    .line 146
    .line 147
    const-string v14, "{}"

    .line 148
    .line 149
    invoke-virtual {v13, v14}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    invoke-interface {v13}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v13

    .line 157
    check-cast v13, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 158
    .line 159
    invoke-direct {v11, v10, v12, v13}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 160
    .line 161
    .line 162
    if-eqz v6, :cond_5

    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_5
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getActive()Z

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    :goto_4
    invoke-virtual {v11, v9, v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setIsActive(ZLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v11, v6, v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setIsLocal(ZLjava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getStoreFront()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    const-string v10, ""

    .line 180
    .line 181
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v9

    .line 185
    if-eqz v9, :cond_6

    .line 186
    .line 187
    const/4 v9, 0x0

    .line 188
    goto :goto_5

    .line 189
    :cond_6
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getStoreFront()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    :goto_5
    invoke-virtual {v11, v9, v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setStorefront(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    sget-object v9, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;

    .line 197
    .line 198
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getCreditString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v10

    .line 202
    invoke-static {v10}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 203
    .line 204
    .line 205
    move-result-object v10

    .line 206
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v10

    .line 210
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 211
    .line 212
    .line 213
    move-result-object v10

    .line 214
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v10

    .line 218
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 219
    .line 220
    const-string v12, "accountCredits"

    .line 221
    .line 222
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getLastName()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v10

    .line 229
    invoke-static {v10}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 230
    .line 231
    .line 232
    move-result-object v10

    .line 233
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v10

    .line 237
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 246
    .line 247
    const-string v12, "lastName"

    .line 248
    .line 249
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getFirstName()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    invoke-static {v10}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 257
    .line 258
    .line 259
    move-result-object v10

    .line 260
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v10

    .line 264
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v10

    .line 272
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 273
    .line 274
    const-string v12, "firstName"

    .line 275
    .line 276
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getAccountFlagsJson()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v10

    .line 283
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 284
    .line 285
    .line 286
    move-result-object v10

    .line 287
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v10

    .line 291
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 292
    .line 293
    const-string v12, "accountFlags"

    .line 294
    .line 295
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getPrivacyAcknowledgement()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v10

    .line 302
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 303
    .line 304
    .line 305
    move-result v10

    .line 306
    if-nez v10, :cond_7

    .line 307
    .line 308
    new-instance v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 309
    .line 310
    invoke-direct {v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>()V

    .line 311
    .line 312
    .line 313
    goto :goto_6

    .line 314
    :cond_7
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getPrivacyAcknowledgement()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v10

    .line 318
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 319
    .line 320
    .line 321
    move-result-object v10

    .line 322
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 327
    .line 328
    :goto_6
    const-string v12, "privacyAcknowledgement"

    .line 329
    .line 330
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 331
    .line 332
    .line 333
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 334
    .line 335
    .line 336
    move-result-object v10

    .line 337
    invoke-virtual {v10}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 338
    .line 339
    .line 340
    move-result-object v10

    .line 341
    invoke-virtual {v4, v10}, Lcom/apple/android/music/storeapi/model/Account;->getxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v10

    .line 345
    invoke-static {v10}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 346
    .line 347
    .line 348
    move-result-object v10

    .line 349
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v10

    .line 353
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 354
    .line 355
    .line 356
    move-result-object v10

    .line 357
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v10

    .line 361
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 362
    .line 363
    const-string v12, "passwordtoken"

    .line 364
    .line 365
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getMergedPrivacyAcknowledgement()Z

    .line 369
    .line 370
    .line 371
    move-result v10

    .line 372
    if-eqz v10, :cond_8

    .line 373
    .line 374
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getMergedPrivacyAcknowledgement()Z

    .line 375
    .line 376
    .line 377
    move-result v10

    .line 378
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 379
    .line 380
    .line 381
    move-result-object v10

    .line 382
    invoke-static {v10}, Lgk/m;->a(Ljava/lang/Boolean;)Lgk/B;

    .line 383
    .line 384
    .line 385
    move-result-object v10

    .line 386
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v10

    .line 390
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 391
    .line 392
    .line 393
    move-result-object v10

    .line 394
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v10

    .line 398
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 399
    .line 400
    const-string v12, "mergedPrivacyAcknowledgements"

    .line 401
    .line 402
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 403
    .line 404
    .line 405
    :cond_8
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getContinuationKeyToken()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v10

    .line 409
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 410
    .line 411
    .line 412
    move-result v10

    .line 413
    if-lez v10, :cond_9

    .line 414
    .line 415
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getContinuationKeyToken()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v10

    .line 419
    invoke-static {v10}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 420
    .line 421
    .line 422
    move-result-object v10

    .line 423
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v10

    .line 427
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 428
    .line 429
    .line 430
    move-result-object v10

    .line 431
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v10

    .line 435
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 436
    .line 437
    const-string v12, "com.apple.gs.ck"

    .line 438
    .line 439
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 440
    .line 441
    .line 442
    :cond_9
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsAuthToken()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v10

    .line 446
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 447
    .line 448
    .line 449
    move-result v10

    .line 450
    if-lez v10, :cond_a

    .line 451
    .line 452
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsAuthToken()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v10

    .line 456
    invoke-static {v10}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 457
    .line 458
    .line 459
    move-result-object v10

    .line 460
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v10

    .line 464
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 465
    .line 466
    .line 467
    move-result-object v10

    .line 468
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v10

    .line 472
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 473
    .line 474
    const-string v12, "com.apple.gs.idms.auth"

    .line 475
    .line 476
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 477
    .line 478
    .line 479
    :cond_a
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsHeartbeatToken()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v10

    .line 483
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 484
    .line 485
    .line 486
    move-result v10

    .line 487
    if-lez v10, :cond_b

    .line 488
    .line 489
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsHeartbeatToken()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v10

    .line 493
    invoke-static {v10}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 494
    .line 495
    .line 496
    move-result-object v10

    .line 497
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v10

    .line 501
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 502
    .line 503
    .line 504
    move-result-object v10

    .line 505
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v10

    .line 509
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 510
    .line 511
    const-string v12, "com.apple.gs.idms.hb"

    .line 512
    .line 513
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 514
    .line 515
    .line 516
    :cond_b
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsPersonalEmailToken()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v10

    .line 520
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 521
    .line 522
    .line 523
    move-result v10

    .line 524
    if-lez v10, :cond_c

    .line 525
    .line 526
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsPersonalEmailToken()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v10

    .line 530
    invoke-static {v10}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 531
    .line 532
    .line 533
    move-result-object v10

    .line 534
    invoke-virtual {v10}, Lgk/B;->toString()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v10

    .line 538
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 539
    .line 540
    .line 541
    move-result-object v10

    .line 542
    invoke-interface {v10}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    move-result-object v10

    .line 546
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 547
    .line 548
    const-string v12, "com.apple.gs.idms.pet"

    .line 549
    .line 550
    invoke-virtual {v11, v12, v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 551
    .line 552
    .line 553
    :cond_c
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getLastLivenessTimestamp-s-VKNKU()J

    .line 554
    .line 555
    .line 556
    move-result-wide v12

    .line 557
    cmp-long v7, v12, v7

    .line 558
    .line 559
    if-eqz v7, :cond_d

    .line 560
    .line 561
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/Account;->getLastLivenessTimestamp-s-VKNKU()J

    .line 562
    .line 563
    .line 564
    move-result-wide v7

    .line 565
    invoke-static {v7, v8}, Ljava/lang/Long;->toUnsignedString(J)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v4

    .line 569
    invoke-virtual {v9, v4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 570
    .line 571
    .line 572
    move-result-object v4

    .line 573
    invoke-interface {v4}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object v4

    .line 577
    check-cast v4, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 578
    .line 579
    const-string v7, "lastLivenessTimestamp"

    .line 580
    .line 581
    invoke-virtual {v11, v7, v4}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 582
    .line 583
    .line 584
    :cond_d
    if-nez v6, :cond_e

    .line 585
    .line 586
    new-instance v4, Lgk/e;

    .line 587
    .line 588
    invoke-direct {v4}, Lgk/e;-><init>()V

    .line 589
    .line 590
    .line 591
    invoke-static {v5}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 592
    .line 593
    .line 594
    move-result-object v5

    .line 595
    invoke-virtual {v4, v5}, Lgk/e;->a(Lgk/l;)V

    .line 596
    .line 597
    .line 598
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 599
    .line 600
    invoke-virtual {v4}, Lgk/e;->b()Lgk/d;

    .line 601
    .line 602
    .line 603
    move-result-object v4

    .line 604
    invoke-virtual {v4}, Lgk/d;->toString()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v4

    .line 608
    invoke-virtual {v9, v4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 609
    .line 610
    .line 611
    move-result-object v4

    .line 612
    invoke-interface {v4}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v4

    .line 616
    check-cast v4, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 617
    .line 618
    const-string v5, "activeIdentifiers"

    .line 619
    .line 620
    invoke-virtual {v11, v5, v4}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setProperty(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 621
    .line 622
    .line 623
    :cond_e
    invoke-virtual {v11}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->takeModifiedProperties()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 627
    .line 628
    .line 629
    goto/16 :goto_0

    .line 630
    .line 631
    :cond_f
    new-instance v0, Ljava/util/ArrayList;

    .line 632
    .line 633
    invoke-static {v2, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 634
    .line 635
    .line 636
    move-result v1

    .line 637
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 641
    .line 642
    .line 643
    move-result-object v1

    .line 644
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 645
    .line 646
    .line 647
    move-result v4

    .line 648
    if-eqz v4, :cond_10

    .line 649
    .line 650
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v4

    .line 654
    check-cast v4, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 655
    .line 656
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 657
    .line 658
    .line 659
    move-result-object v4

    .line 660
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 661
    .line 662
    .line 663
    move-result-wide v4

    .line 664
    invoke-static {v3, v4, v5}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v4

    .line 668
    new-instance v5, Ljava/lang/StringBuilder;

    .line 669
    .line 670
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 671
    .line 672
    .line 673
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 674
    .line 675
    .line 676
    const-string v4, ", "

    .line 677
    .line 678
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 679
    .line 680
    .line 681
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v4

    .line 685
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 686
    .line 687
    .line 688
    goto :goto_7

    .line 689
    :cond_10
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 690
    .line 691
    .line 692
    return-object v2
.end method

.method public final getCookieForAccount-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->allCookiesForUser(J)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/16 p3, 0xa

    .line 14
    .line 15
    invoke-static {p3, p1, p2}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    check-cast p0, Ljava/lang/Iterable;

    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-static {p0, p3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    new-instance v4, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v3, "="

    .line 62
    .line 63
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v2, ", "

    .line 70
    .line 71
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    new-instance v0, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-static {p0, p3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->expired()Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_1

    .line 115
    .line 116
    invoke-static {p3, p1, p2}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    :cond_1
    new-instance v3, Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getExpiration()J

    .line 141
    .line 142
    .line 143
    move-result-wide v8

    .line 144
    const-wide v10, 0x7fffffffffffffffL

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    cmp-long v2, v8, v10

    .line 150
    .line 151
    if-nez v2, :cond_2

    .line 152
    .line 153
    const/4 v2, 0x0

    .line 154
    :goto_2
    move-object v8, v2

    .line 155
    goto :goto_3

    .line 156
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getExpiration()J

    .line 157
    .line 158
    .line 159
    move-result-wide v8

    .line 160
    new-instance v2, Ljava/lang/Long;

    .line 161
    .line 162
    invoke-direct {v2, v8, v9}, Ljava/lang/Long;-><init>(J)V

    .line 163
    .line 164
    .line 165
    goto :goto_2

    .line 166
    :goto_3
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getSecure()Z

    .line 167
    .line 168
    .line 169
    move-result v9

    .line 170
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getDiscard()Z

    .line 171
    .line 172
    .line 173
    move-result v10

    .line 174
    invoke-direct/range {v3 .. v10}, Lcom/apple/mediaservices/amskit/accounts/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZZ)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_3
    return-object v0
.end method

.method public final removeAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->account(J)Lcom/apple/android/music/storeapi/model/Account;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Account;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1, p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->removeAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method

.method public final removeAllCookieForAccount-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/16 p0, 0xa

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->clear(J)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method public final removeCookieForAccount-E0BElUM(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/16 p0, 0xa

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, p3, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->removeCookieByName(Ljava/lang/String;J)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method public final saveNewAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Le7/e$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Le7/e$a;

    .line 7
    .line 8
    iget v1, v0, Le7/e$a;->e:I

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
    iput v1, v0, Le7/e$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Le7/e$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Le7/e$a;-><init>(Le7/e;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Le7/e$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Le7/e$a;->e:I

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
    iget-object p0, v0, Le7/e$a;->b:Lcom/apple/android/music/storeapi/model/Account;

    .line 37
    .line 38
    iget-object p1, v0, Le7/e$a;->a:Le7/e;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object v6, p0

    .line 44
    move-object p0, p1

    .line 45
    goto/16 :goto_8

    .line 46
    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    sget-object p2, Le7/a;->b:Le7/a$a;

    .line 62
    .line 63
    invoke-interface {p2}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getAccountClientIdentifier()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    const-string v4, "getAccountClientIdentifier(...)"

    .line 68
    .line 69
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v5, "<this>"

    .line 73
    .line 74
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v6, Lcom/apple/android/music/storeapi/model/Account;

    .line 78
    .line 79
    invoke-direct {v6}, Lcom/apple/android/music/storeapi/model/Account;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/model/Account;->setGuid(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getAltDSID()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/model/Account;->setAltDsid(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 105
    .line 106
    .line 107
    move-result-wide v7

    .line 108
    invoke-virtual {v6, v7, v8}, Lcom/apple/android/music/storeapi/model/Account;->setDsid(J)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getUsername()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/model/Account;->setId(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsActive(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/model/Account;->setActive(Z)V

    .line 127
    .line 128
    .line 129
    const-string v7, "accountCredits"

    .line 130
    .line 131
    invoke-virtual {p1, v7}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/model/Account;->setCreditString(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string v7, "firstName"

    .line 143
    .line 144
    invoke-virtual {p1, v7}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/model/Account;->setFirstName(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    const-string v7, "lastName"

    .line 156
    .line 157
    invoke-virtual {p1, v7}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/model/Account;->setLastName(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getStorefront(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    if-nez v2, :cond_3

    .line 173
    .line 174
    const-string v2, ""

    .line 175
    .line 176
    :cond_3
    invoke-virtual {v6, v2}, Lcom/apple/android/music/storeapi/model/Account;->setStoreFront(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    const-string v2, "accountFlags"

    .line 180
    .line 181
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    const/4 v7, 0x0

    .line 186
    invoke-static {v2, v7, v3, v7}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v6, v2}, Lcom/apple/android/music/storeapi/model/Account;->setAccountFlagsJson(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    const-string v2, "privacyAcknowledgement"

    .line 194
    .line 195
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-static {v2, v7, v3, v7}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v6, v2}, Lcom/apple/android/music/storeapi/model/Account;->setPrivacyAcknowledgement(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    const-string v2, "mergedPrivacyAcknowledgements"

    .line 207
    .line 208
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    :try_start_0
    sget-object v8, Lgk/c;->d:Lgk/c$a;

    .line 216
    .line 217
    invoke-static {v2, v7, v3, v7}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v8, v2}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 222
    .line 223
    .line 224
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 225
    goto :goto_1

    .line 226
    :catchall_0
    move-exception v2

    .line 227
    invoke-static {v2}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    :goto_1
    instance-of v8, v2, Lai/q$a;

    .line 232
    .line 233
    if-eqz v8, :cond_4

    .line 234
    .line 235
    move-object v2, v7

    .line 236
    :cond_4
    check-cast v2, Lgk/l;

    .line 237
    .line 238
    if-eqz v2, :cond_8

    .line 239
    .line 240
    instance-of v8, v2, Lgk/B;

    .line 241
    .line 242
    if-eqz v8, :cond_5

    .line 243
    .line 244
    check-cast v2, Lgk/B;

    .line 245
    .line 246
    goto :goto_2

    .line 247
    :cond_5
    move-object v2, v7

    .line 248
    :goto_2
    if-eqz v2, :cond_8

    .line 249
    .line 250
    sget-object v8, Lgk/m;->a:Lfk/F;

    .line 251
    .line 252
    instance-of v8, v2, Lgk/w;

    .line 253
    .line 254
    if-eqz v8, :cond_6

    .line 255
    .line 256
    move-object v2, v7

    .line 257
    goto :goto_3

    .line 258
    :cond_6
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    :goto_3
    if-eqz v2, :cond_8

    .line 263
    .line 264
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 265
    .line 266
    invoke-virtual {v2, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    const-string v8, "toLowerCase(...)"

    .line 271
    .line 272
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    const-string v8, "true"

    .line 276
    .line 277
    invoke-virtual {v2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v8

    .line 281
    if-eqz v8, :cond_7

    .line 282
    .line 283
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 284
    .line 285
    goto :goto_4

    .line 286
    :cond_7
    const-string v8, "false"

    .line 287
    .line 288
    invoke-virtual {v2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_8

    .line 293
    .line 294
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 295
    .line 296
    goto :goto_4

    .line 297
    :cond_8
    move-object v2, v7

    .line 298
    :goto_4
    if-eqz v2, :cond_9

    .line 299
    .line 300
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    goto :goto_5

    .line 305
    :cond_9
    const/4 v2, 0x0

    .line 306
    :goto_5
    invoke-virtual {v6, v2}, Lcom/apple/android/music/storeapi/model/Account;->setMergedPrivacyAcknowledgement(Z)V

    .line 307
    .line 308
    .line 309
    const-string v2, "lastLivenessTimestamp"

    .line 310
    .line 311
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    :try_start_1
    sget-object v5, Lgk/c;->d:Lgk/c$a;

    .line 319
    .line 320
    invoke-static {v2, v7, v3, v7}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    invoke-virtual {v5, v2}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 325
    .line 326
    .line 327
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 328
    goto :goto_6

    .line 329
    :catchall_1
    move-exception v2

    .line 330
    invoke-static {v2}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    :goto_6
    instance-of v5, v2, Lai/q$a;

    .line 335
    .line 336
    if-eqz v5, :cond_a

    .line 337
    .line 338
    move-object v2, v7

    .line 339
    :cond_a
    check-cast v2, Lgk/l;

    .line 340
    .line 341
    if-eqz v2, :cond_b

    .line 342
    .line 343
    invoke-static {v2}, Lf7/a;->a(Lgk/l;)Lai/z;

    .line 344
    .line 345
    .line 346
    move-result-object v7

    .line 347
    :cond_b
    if-eqz v7, :cond_c

    .line 348
    .line 349
    iget-wide v7, v7, Lai/z;->a:J

    .line 350
    .line 351
    goto :goto_7

    .line 352
    :cond_c
    const-wide/16 v7, 0x0

    .line 353
    .line 354
    :goto_7
    invoke-virtual {v6, v7, v8}, Lcom/apple/android/music/storeapi/model/Account;->setLastLivenessTimestamp-VKZWuLQ(J)V

    .line 355
    .line 356
    .line 357
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    invoke-virtual {v2}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    const-string v5, "passwordtoken"

    .line 366
    .line 367
    invoke-virtual {p1, v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 368
    .line 369
    .line 370
    move-result-object v5

    .line 371
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->toString()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v5

    .line 375
    invoke-virtual {v6, v2, v5}, Lcom/apple/android/music/storeapi/model/Account;->setxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    invoke-virtual {v2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-interface {v2, v6}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->addAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 387
    .line 388
    .line 389
    invoke-interface {p2}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getAccountClientIdentifier()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object p2

    .line 393
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getStorefront(Ljava/lang/String;)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object p1

    .line 400
    if-eqz p1, :cond_e

    .line 401
    .line 402
    new-instance p2, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 403
    .line 404
    invoke-direct {p2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 405
    .line 406
    .line 407
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 408
    .line 409
    .line 410
    move-result-object p2

    .line 411
    new-instance v2, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 412
    .line 413
    invoke-direct {v2}, Lcom/apple/android/music/storeapi/modelprivate/Response;-><init>()V

    .line 414
    .line 415
    .line 416
    const-string v2, "request"

    .line 417
    .line 418
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    iput-object p0, v0, Le7/e$a;->a:Le7/e;

    .line 422
    .line 423
    iput-object v6, v0, Le7/e$a;->b:Lcom/apple/android/music/storeapi/model/Account;

    .line 424
    .line 425
    iput v3, v0, Le7/e$a;->e:I

    .line 426
    .line 427
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 428
    .line 429
    .line 430
    move-result-object p2

    .line 431
    invoke-virtual {p2}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 432
    .line 433
    .line 434
    move-result-object p2

    .line 435
    const-string v0, "StoreFrontIdentifier"

    .line 436
    .line 437
    invoke-interface {p2, v0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;->setValueForKey(Ljava/lang/String;Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 441
    .line 442
    .line 443
    move-result-object p2

    .line 444
    invoke-virtual {p2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 445
    .line 446
    .line 447
    move-result-object p2

    .line 448
    invoke-interface {p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 449
    .line 450
    .line 451
    move-result-object p2

    .line 452
    if-eqz p2, :cond_d

    .line 453
    .line 454
    invoke-virtual {p2, p1}, Lcom/apple/android/music/storeapi/model/Account;->setStoreFront(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 458
    .line 459
    .line 460
    move-result-object p1

    .line 461
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 462
    .line 463
    .line 464
    move-result-object p1

    .line 465
    invoke-interface {p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->addAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 466
    .line 467
    .line 468
    :cond_d
    sget-object p1, Ljb/i;->a:Ljb/i;

    .line 469
    .line 470
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 471
    .line 472
    .line 473
    invoke-static {}, Ljb/i;->a()V

    .line 474
    .line 475
    .line 476
    sget-object p1, Lxb/d$a;->Success:Lxb/d$a;

    .line 477
    .line 478
    if-ne p1, v1, :cond_e

    .line 479
    .line 480
    return-object v1

    .line 481
    :cond_e
    :goto_8
    iget-object p0, p0, Le7/e;->a:Ljava/lang/String;

    .line 482
    .line 483
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 487
    .line 488
    return-object p0
.end method

.method public final updateAccount(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    const/16 p4, 0xa

    .line 7
    .line 8
    invoke-static {p4, v0, v1}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    invoke-static {p3, p4, p1, p4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->account(J)Lcom/apple/android/music/storeapi/model/Account;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_29

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    sget-object v1, Lgk/c;->d:Lgk/c$a;

    .line 37
    .line 38
    invoke-static {p3, p4, p1, p4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    :try_start_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    new-instance v2, Lfk/L;

    .line 46
    .line 47
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 48
    .line 49
    sget-object v4, Lgk/l;->Companion:Lgk/l$a;

    .line 50
    .line 51
    invoke-virtual {v4}, Lgk/l$a;->serializer()Lbk/c;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-direct {v2, v3, v4}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2, p3}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    goto :goto_0

    .line 63
    :catch_0
    move-exception p3

    .line 64
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 65
    .line 66
    const-class v2, Ljava/util/Map;

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v1}, Lvi/d;->i()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-object p3, p4

    .line 79
    :goto_0
    check-cast p3, Ljava/util/Map;

    .line 80
    .line 81
    if-nez p3, :cond_0

    .line 82
    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_0
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    const/4 v2, 0x0

    .line 95
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_28

    .line 100
    .line 101
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    check-cast v3, Ljava/util/Map$Entry;

    .line 106
    .line 107
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    const-string v6, "it"

    .line 118
    .line 119
    sparse-switch v5, :sswitch_data_0

    .line 120
    .line 121
    .line 122
    goto/16 :goto_9

    .line 123
    .line 124
    :sswitch_0
    const-string v5, "accountCredits"

    .line 125
    .line 126
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-nez v4, :cond_2

    .line 131
    .line 132
    goto/16 :goto_9

    .line 133
    .line 134
    :cond_2
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getCreditString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    check-cast v4, Lgk/l;

    .line 142
    .line 143
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    check-cast v4, Lgk/l;

    .line 151
    .line 152
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    if-eqz v4, :cond_3

    .line 157
    .line 158
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setCreditString(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_3
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    goto :goto_1

    .line 179
    :sswitch_1
    const-string v5, "accountFlags"

    .line 180
    .line 181
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    if-nez v4, :cond_4

    .line 186
    .line 187
    goto/16 :goto_9

    .line 188
    .line 189
    :cond_4
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getAccountFlagsJson()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    check-cast v4, Lgk/l;

    .line 197
    .line 198
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    check-cast v4, Lgk/l;

    .line 206
    .line 207
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    if-eqz v4, :cond_5

    .line 212
    .line 213
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setAccountFlagsJson(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 224
    .line 225
    goto/16 :goto_1

    .line 226
    .line 227
    :cond_5
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    goto/16 :goto_1

    .line 235
    .line 236
    :sswitch_2
    const-string v5, "lastLivenessTimestamp"

    .line 237
    .line 238
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    if-nez v4, :cond_6

    .line 243
    .line 244
    goto/16 :goto_9

    .line 245
    .line 246
    :cond_6
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getLastLivenessTimestamp-s-VKNKU()J

    .line 247
    .line 248
    .line 249
    move-result-wide v4

    .line 250
    new-instance v7, Lai/z;

    .line 251
    .line 252
    invoke-direct {v7, v4, v5}, Lai/z;-><init>(J)V

    .line 253
    .line 254
    .line 255
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    check-cast v4, Lgk/l;

    .line 260
    .line 261
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    check-cast v4, Lgk/l;

    .line 269
    .line 270
    invoke-static {v4}, Lf7/a;->a(Lgk/l;)Lai/z;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    if-eqz v4, :cond_7

    .line 275
    .line 276
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v4}, Lai/z;->toString()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    iget-wide v3, v4, Lai/z;->a:J

    .line 290
    .line 291
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/storeapi/model/Account;->setLastLivenessTimestamp-VKZWuLQ(J)V

    .line 292
    .line 293
    .line 294
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 295
    .line 296
    goto/16 :goto_1

    .line 297
    .line 298
    :cond_7
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    goto/16 :goto_1

    .line 306
    .line 307
    :sswitch_3
    const-string v5, "mergedPrivacyAcknowledgements"

    .line 308
    .line 309
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v4

    .line 313
    if-nez v4, :cond_8

    .line 314
    .line 315
    goto/16 :goto_9

    .line 316
    .line 317
    :cond_8
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getMergedPrivacyAcknowledgement()Z

    .line 318
    .line 319
    .line 320
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    check-cast v4, Lgk/l;

    .line 325
    .line 326
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    instance-of v5, v4, Lgk/B;

    .line 334
    .line 335
    if-eqz v5, :cond_9

    .line 336
    .line 337
    check-cast v4, Lgk/B;

    .line 338
    .line 339
    goto :goto_2

    .line 340
    :cond_9
    move-object v4, p4

    .line 341
    :goto_2
    if-eqz v4, :cond_a

    .line 342
    .line 343
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v4

    .line 347
    if-eqz v4, :cond_a

    .line 348
    .line 349
    invoke-static {v4}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 350
    .line 351
    .line 352
    move-result v4

    .line 353
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 354
    .line 355
    .line 356
    move-result-object v4

    .line 357
    goto :goto_3

    .line 358
    :cond_a
    move-object v4, p4

    .line 359
    :goto_3
    if-eqz v4, :cond_b

    .line 360
    .line 361
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 369
    .line 370
    .line 371
    move-result v3

    .line 372
    invoke-virtual {v0, v3}, Lcom/apple/android/music/storeapi/model/Account;->setMergedPrivacyAcknowledgement(Z)V

    .line 373
    .line 374
    .line 375
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 376
    .line 377
    goto/16 :goto_1

    .line 378
    .line 379
    :cond_b
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    goto/16 :goto_1

    .line 387
    .line 388
    :sswitch_4
    const-string v5, "passwordtoken"

    .line 389
    .line 390
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    if-nez v4, :cond_c

    .line 395
    .line 396
    goto/16 :goto_9

    .line 397
    .line 398
    :cond_c
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    invoke-virtual {v4}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 403
    .line 404
    .line 405
    move-result-object v4

    .line 406
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->getxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v4

    .line 413
    check-cast v4, Lgk/l;

    .line 414
    .line 415
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v4

    .line 422
    check-cast v4, Lgk/l;

    .line 423
    .line 424
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v4

    .line 428
    if-eqz v4, :cond_d

    .line 429
    .line 430
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v3

    .line 434
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 438
    .line 439
    .line 440
    move-result-object v3

    .line 441
    invoke-virtual {v3}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/storeapi/model/Account;->setxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 449
    .line 450
    goto/16 :goto_1

    .line 451
    .line 452
    :cond_d
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    goto/16 :goto_1

    .line 460
    .line 461
    :sswitch_5
    const-string v5, "firstName"

    .line 462
    .line 463
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    move-result v4

    .line 467
    if-nez v4, :cond_e

    .line 468
    .line 469
    goto/16 :goto_9

    .line 470
    .line 471
    :cond_e
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getFirstName()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v4

    .line 478
    check-cast v4, Lgk/l;

    .line 479
    .line 480
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v4

    .line 487
    check-cast v4, Lgk/l;

    .line 488
    .line 489
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v4

    .line 493
    if-eqz v4, :cond_f

    .line 494
    .line 495
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v3

    .line 499
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setFirstName(Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 506
    .line 507
    goto/16 :goto_1

    .line 508
    .line 509
    :cond_f
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    goto/16 :goto_1

    .line 517
    .line 518
    :sswitch_6
    const-string v5, "dsid"

    .line 519
    .line 520
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    move-result v4

    .line 524
    if-nez v4, :cond_10

    .line 525
    .line 526
    goto/16 :goto_9

    .line 527
    .line 528
    :cond_10
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 529
    .line 530
    .line 531
    move-result-wide v4

    .line 532
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v4

    .line 539
    check-cast v4, Lgk/l;

    .line 540
    .line 541
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v4

    .line 548
    check-cast v4, Lgk/l;

    .line 549
    .line 550
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    if-eqz v4, :cond_11

    .line 555
    .line 556
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 564
    .line 565
    .line 566
    move-result-wide v3

    .line 567
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/storeapi/model/Account;->setDsid(J)V

    .line 568
    .line 569
    .line 570
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 571
    .line 572
    goto/16 :goto_1

    .line 573
    .line 574
    :cond_11
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v3

    .line 578
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    goto/16 :goto_1

    .line 582
    .line 583
    :sswitch_7
    const-string v5, "com.apple.gs.idms.auth"

    .line 584
    .line 585
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 586
    .line 587
    .line 588
    move-result v4

    .line 589
    if-nez v4, :cond_12

    .line 590
    .line 591
    goto/16 :goto_9

    .line 592
    .line 593
    :cond_12
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsAuthToken()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v4

    .line 600
    check-cast v4, Lgk/l;

    .line 601
    .line 602
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 603
    .line 604
    .line 605
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v4

    .line 609
    check-cast v4, Lgk/l;

    .line 610
    .line 611
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v4

    .line 615
    if-eqz v4, :cond_13

    .line 616
    .line 617
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v3

    .line 621
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setIdmsAuthToken(Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 628
    .line 629
    goto/16 :goto_1

    .line 630
    .line 631
    :cond_13
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v3

    .line 635
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    goto/16 :goto_1

    .line 639
    .line 640
    :sswitch_8
    const-string v5, "com.apple.gs.idms.hb"

    .line 641
    .line 642
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 643
    .line 644
    .line 645
    move-result v4

    .line 646
    if-nez v4, :cond_14

    .line 647
    .line 648
    goto/16 :goto_9

    .line 649
    .line 650
    :cond_14
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsHeartbeatToken()Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 654
    .line 655
    .line 656
    move-result-object v4

    .line 657
    check-cast v4, Lgk/l;

    .line 658
    .line 659
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 663
    .line 664
    .line 665
    move-result-object v4

    .line 666
    check-cast v4, Lgk/l;

    .line 667
    .line 668
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    move-result-object v4

    .line 672
    if-eqz v4, :cond_15

    .line 673
    .line 674
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v3

    .line 678
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setIdmsHeartbeatToken(Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 685
    .line 686
    goto/16 :goto_1

    .line 687
    .line 688
    :cond_15
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 689
    .line 690
    .line 691
    move-result-object v3

    .line 692
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    goto/16 :goto_1

    .line 696
    .line 697
    :sswitch_9
    const-string v5, "com.apple.gs.idms.pet"

    .line 698
    .line 699
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 700
    .line 701
    .line 702
    move-result v4

    .line 703
    if-nez v4, :cond_16

    .line 704
    .line 705
    goto/16 :goto_9

    .line 706
    .line 707
    :cond_16
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getIdmsPersonalEmailToken()Ljava/lang/String;

    .line 708
    .line 709
    .line 710
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v4

    .line 714
    check-cast v4, Lgk/l;

    .line 715
    .line 716
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 720
    .line 721
    .line 722
    move-result-object v4

    .line 723
    check-cast v4, Lgk/l;

    .line 724
    .line 725
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v4

    .line 729
    if-eqz v4, :cond_17

    .line 730
    .line 731
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object v3

    .line 735
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setIdmsPersonalEmailToken(Ljava/lang/String;)V

    .line 739
    .line 740
    .line 741
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 742
    .line 743
    goto/16 :goto_1

    .line 744
    .line 745
    :cond_17
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v3

    .line 749
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    goto/16 :goto_1

    .line 753
    .line 754
    :sswitch_a
    const-string v5, "activeIdentifiers"

    .line 755
    .line 756
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 757
    .line 758
    .line 759
    move-result v4

    .line 760
    if-nez v4, :cond_18

    .line 761
    .line 762
    goto/16 :goto_9

    .line 763
    .line 764
    :cond_18
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getActive()Z

    .line 765
    .line 766
    .line 767
    new-instance v4, LBa/W;

    .line 768
    .line 769
    const/16 v5, 0x9

    .line 770
    .line 771
    invoke-direct {v4, p0, v5, v3}, LBa/W;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 772
    .line 773
    .line 774
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 775
    .line 776
    .line 777
    move-result-object v5

    .line 778
    invoke-virtual {v4, v5}, LBa/W;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 779
    .line 780
    .line 781
    move-result-object v4

    .line 782
    if-eqz v4, :cond_19

    .line 783
    .line 784
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v3

    .line 788
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    check-cast v4, Ljava/lang/Boolean;

    .line 792
    .line 793
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 794
    .line 795
    .line 796
    move-result v3

    .line 797
    invoke-virtual {v0, v3}, Lcom/apple/android/music/storeapi/model/Account;->setActive(Z)V

    .line 798
    .line 799
    .line 800
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 801
    .line 802
    goto/16 :goto_1

    .line 803
    .line 804
    :cond_19
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object v3

    .line 808
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    goto/16 :goto_1

    .line 812
    .line 813
    :sswitch_b
    const-string v5, "com.apple.gs.ck"

    .line 814
    .line 815
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 816
    .line 817
    .line 818
    move-result v4

    .line 819
    if-nez v4, :cond_1a

    .line 820
    .line 821
    goto/16 :goto_9

    .line 822
    .line 823
    :cond_1a
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getContinuationKeyToken()Ljava/lang/String;

    .line 824
    .line 825
    .line 826
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 827
    .line 828
    .line 829
    move-result-object v4

    .line 830
    check-cast v4, Lgk/l;

    .line 831
    .line 832
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 833
    .line 834
    .line 835
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 836
    .line 837
    .line 838
    move-result-object v4

    .line 839
    check-cast v4, Lgk/l;

    .line 840
    .line 841
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 842
    .line 843
    .line 844
    move-result-object v4

    .line 845
    if-eqz v4, :cond_1b

    .line 846
    .line 847
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v3

    .line 851
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setContinuationKeyToken(Ljava/lang/String;)V

    .line 855
    .line 856
    .line 857
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 858
    .line 859
    goto/16 :goto_1

    .line 860
    .line 861
    :cond_1b
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 862
    .line 863
    .line 864
    move-result-object v3

    .line 865
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 866
    .line 867
    .line 868
    goto/16 :goto_1

    .line 869
    .line 870
    :sswitch_c
    const-string v5, "altDSID"

    .line 871
    .line 872
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 873
    .line 874
    .line 875
    move-result v4

    .line 876
    if-nez v4, :cond_1c

    .line 877
    .line 878
    goto/16 :goto_9

    .line 879
    .line 880
    :cond_1c
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getAltDsid()Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 884
    .line 885
    .line 886
    move-result-object v4

    .line 887
    check-cast v4, Lgk/l;

    .line 888
    .line 889
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 893
    .line 894
    .line 895
    move-result-object v4

    .line 896
    check-cast v4, Lgk/l;

    .line 897
    .line 898
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 899
    .line 900
    .line 901
    move-result-object v4

    .line 902
    if-eqz v4, :cond_1d

    .line 903
    .line 904
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    move-result-object v3

    .line 908
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setAltDsid(Ljava/lang/String;)V

    .line 912
    .line 913
    .line 914
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 915
    .line 916
    goto/16 :goto_1

    .line 917
    .line 918
    :cond_1d
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 919
    .line 920
    .line 921
    move-result-object v3

    .line 922
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 923
    .line 924
    .line 925
    goto/16 :goto_1

    .line 926
    .line 927
    :sswitch_d
    const-string v5, "privacyAcknowledgement"

    .line 928
    .line 929
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 930
    .line 931
    .line 932
    move-result v4

    .line 933
    if-nez v4, :cond_1e

    .line 934
    .line 935
    goto/16 :goto_9

    .line 936
    .line 937
    :cond_1e
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getPrivacyAcknowledgement()Ljava/lang/String;

    .line 938
    .line 939
    .line 940
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v4

    .line 944
    check-cast v4, Lgk/l;

    .line 945
    .line 946
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 947
    .line 948
    .line 949
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v4

    .line 953
    check-cast v4, Lgk/l;

    .line 954
    .line 955
    instance-of v5, v4, Lgk/y;

    .line 956
    .line 957
    if-eqz v5, :cond_1f

    .line 958
    .line 959
    check-cast v4, Lgk/y;

    .line 960
    .line 961
    goto :goto_4

    .line 962
    :cond_1f
    move-object v4, p4

    .line 963
    :goto_4
    if-eqz v4, :cond_20

    .line 964
    .line 965
    invoke-virtual {v4}, Lgk/y;->toString()Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    move-result-object v4

    .line 969
    goto :goto_5

    .line 970
    :cond_20
    move-object v4, p4

    .line 971
    :goto_5
    if-eqz v4, :cond_21

    .line 972
    .line 973
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v3

    .line 977
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setPrivacyAcknowledgement(Ljava/lang/String;)V

    .line 981
    .line 982
    .line 983
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 984
    .line 985
    goto/16 :goto_1

    .line 986
    .line 987
    :cond_21
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 988
    .line 989
    .line 990
    move-result-object v3

    .line 991
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 992
    .line 993
    .line 994
    goto/16 :goto_1

    .line 995
    .line 996
    :sswitch_e
    const-string v5, "storefronts"

    .line 997
    .line 998
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 999
    .line 1000
    .line 1001
    move-result v4

    .line 1002
    if-nez v4, :cond_22

    .line 1003
    .line 1004
    goto/16 :goto_9

    .line 1005
    .line 1006
    :cond_22
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v4

    .line 1010
    check-cast v4, Lgk/l;

    .line 1011
    .line 1012
    instance-of v5, v4, Lgk/y;

    .line 1013
    .line 1014
    if-eqz v5, :cond_23

    .line 1015
    .line 1016
    check-cast v4, Lgk/y;

    .line 1017
    .line 1018
    goto :goto_6

    .line 1019
    :cond_23
    move-object v4, p4

    .line 1020
    :goto_6
    if-eqz v4, :cond_24

    .line 1021
    .line 1022
    sget-object v5, Le7/a;->b:Le7/a$a;

    .line 1023
    .line 1024
    invoke-interface {v5}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getAccountClientIdentifier()Ljava/lang/String;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v5

    .line 1028
    invoke-virtual {v4, v5}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v4

    .line 1032
    check-cast v4, Lgk/l;

    .line 1033
    .line 1034
    if-eqz v4, :cond_24

    .line 1035
    .line 1036
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v4

    .line 1040
    goto :goto_7

    .line 1041
    :cond_24
    move-object v4, p4

    .line 1042
    :goto_7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getStoreFront()Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v5

    .line 1049
    check-cast v5, Lgk/l;

    .line 1050
    .line 1051
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1052
    .line 1053
    .line 1054
    if-eqz v4, :cond_25

    .line 1055
    .line 1056
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v3

    .line 1060
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setStoreFront(Ljava/lang/String;)V

    .line 1064
    .line 1065
    .line 1066
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1067
    .line 1068
    goto :goto_8

    .line 1069
    :cond_25
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v3

    .line 1073
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1074
    .line 1075
    .line 1076
    :goto_8
    if-eqz v4, :cond_1

    .line 1077
    .line 1078
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 1079
    .line 1080
    .line 1081
    move-result-wide v5

    .line 1082
    const-wide/16 v7, 0x0

    .line 1083
    .line 1084
    cmp-long v3, v5, v7

    .line 1085
    .line 1086
    if-nez v3, :cond_1

    .line 1087
    .line 1088
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v3

    .line 1092
    invoke-virtual {v3}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v3

    .line 1096
    const-string v5, "StoreFrontIdentifier"

    .line 1097
    .line 1098
    invoke-interface {v3, v5, v4}, Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;->setValueForKey(Ljava/lang/String;Ljava/lang/String;)V

    .line 1099
    .line 1100
    .line 1101
    sget-object v3, Ljb/i;->a:Ljb/i;

    .line 1102
    .line 1103
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1104
    .line 1105
    .line 1106
    invoke-static {}, Ljb/i;->a()V

    .line 1107
    .line 1108
    .line 1109
    goto/16 :goto_1

    .line 1110
    .line 1111
    :sswitch_f
    const-string v5, "lastName"

    .line 1112
    .line 1113
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1114
    .line 1115
    .line 1116
    move-result v4

    .line 1117
    if-nez v4, :cond_26

    .line 1118
    .line 1119
    :goto_9
    add-int/2addr v2, p1

    .line 1120
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v3

    .line 1124
    const-string v4, "updateAccount() Skip "

    .line 1125
    .line 1126
    invoke-static {v3, v4}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v3

    .line 1130
    iget-object v4, p0, Le7/e;->a:Ljava/lang/String;

    .line 1131
    .line 1132
    invoke-static {v4, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 1133
    .line 1134
    .line 1135
    move-result v3

    .line 1136
    invoke-static {v3}, LNj/K;->c(I)V

    .line 1137
    .line 1138
    .line 1139
    goto/16 :goto_1

    .line 1140
    .line 1141
    :cond_26
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getLastName()Ljava/lang/String;

    .line 1142
    .line 1143
    .line 1144
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v4

    .line 1148
    check-cast v4, Lgk/l;

    .line 1149
    .line 1150
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1151
    .line 1152
    .line 1153
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v4

    .line 1157
    check-cast v4, Lgk/l;

    .line 1158
    .line 1159
    invoke-static {v4}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v4

    .line 1163
    if-eqz v4, :cond_27

    .line 1164
    .line 1165
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v3

    .line 1169
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1170
    .line 1171
    .line 1172
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/Account;->setLastName(Ljava/lang/String;)V

    .line 1173
    .line 1174
    .line 1175
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1176
    .line 1177
    goto/16 :goto_1

    .line 1178
    .line 1179
    :cond_27
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v3

    .line 1183
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1184
    .line 1185
    .line 1186
    goto/16 :goto_1

    .line 1187
    .line 1188
    :cond_28
    invoke-interface {p3}, Ljava/util/Map;->size()I

    .line 1189
    .line 1190
    .line 1191
    invoke-interface {p3}, Ljava/util/Map;->size()I

    .line 1192
    .line 1193
    .line 1194
    move-result p0

    .line 1195
    if-ge v2, p0, :cond_29

    .line 1196
    .line 1197
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->toString()Ljava/lang/String;

    .line 1198
    .line 1199
    .line 1200
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 1201
    .line 1202
    .line 1203
    move-result-object p0

    .line 1204
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 1205
    .line 1206
    .line 1207
    move-result-object p0

    .line 1208
    invoke-interface {p0, v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->addAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 1209
    .line 1210
    .line 1211
    :cond_29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1212
    .line 1213
    return-object p0

    .line 1214
    nop

    .line 1215
    :sswitch_data_0
    .sparse-switch
        -0x56ffb9bf -> :sswitch_f
        -0x4cac0c75 -> :sswitch_e
        -0x4282a2ae -> :sswitch_d
        -0x35f558ed -> :sswitch_c
        -0x325887d7 -> :sswitch_b
        -0x2a646dfc -> :sswitch_a
        -0x298c374d -> :sswitch_9
        -0x1a1d4d1a -> :sswitch_8
        -0x801476c -> :sswitch_7
        0x2f31ea -> :sswitch_6
        0x7eae95b -> :sswitch_5
        0x1990683e -> :sswitch_4
        0x21ab7095 -> :sswitch_3
        0x293c0b1d -> :sswitch_2
        0x3fa9c85a -> :sswitch_1
        0x681a65ad -> :sswitch_0
    .end sparse-switch
.end method
