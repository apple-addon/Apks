.class public final Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->commitPrivacyAndOnboard(ZZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel$commitPrivacyAndOnboard$1"
    f = "SocialProfilePrivacySetupViewModel.kt"
    l = {
        0x45,
        0x57,
        0x69,
        0x6b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;ZZZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;",
            "ZZZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->c:Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->d:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->e:Z

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->f:Z

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;

    .line 2
    .line 3
    iget-boolean v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->e:Z

    .line 4
    .line 5
    iget-boolean v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->f:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->c:Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;

    .line 8
    .line 9
    iget-boolean v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->d:Z

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;ZZZLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->b:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->c:Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;

    .line 6
    .line 7
    const/4 v3, 0x4

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    const/4 v7, 0x0

    .line 12
    if-eqz v1, :cond_4

    .line 13
    .line 14
    if-eq v1, v6, :cond_3

    .line 15
    .line 16
    if-eq v1, v5, :cond_2

    .line 17
    .line 18
    if-eq v1, v4, :cond_1

    .line 19
    .line 20
    if-ne v1, v3, :cond_0

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, LNj/G;

    .line 55
    .line 56
    const-string v1, "<this>"

    .line 57
    .line 58
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->access$get_updateResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 66
    .line 67
    sget-object v8, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 68
    .line 69
    invoke-direct {v1, v8, v7, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object p1, LXa/q;->a:LXa/q;

    .line 76
    .line 77
    iget-boolean v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->d:Z

    .line 78
    .line 79
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v8, Lkotlin/Pair;

    .line 84
    .line 85
    const-string v9, "isPrivate"

    .line 86
    .line 87
    invoke-direct {v8, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-boolean v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->e:Z

    .line 91
    .line 92
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    new-instance v9, Lkotlin/Pair;

    .line 97
    .line 98
    const-string v10, "isDiscoverableByContact"

    .line 99
    .line 100
    invoke-direct {v9, v10, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-boolean v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->f:Z

    .line 104
    .line 105
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    new-instance v10, Lkotlin/Pair;

    .line 110
    .line 111
    const-string v11, "isContactCheckAllowed"

    .line 112
    .line 113
    invoke-direct {v10, v11, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    filled-new-array {v8, v9, v10}, [Lkotlin/Pair;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {v1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iput v6, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->a:I

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    invoke-static {v1, p0}, LXa/q;->d(Ljava/util/Map;Lgi/i;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    if-ne p1, v0, :cond_5

    .line 134
    .line 135
    goto/16 :goto_3

    .line 136
    .line 137
    :cond_5
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-nez p1, :cond_6

    .line 144
    .line 145
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->access$get_updateResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 150
    .line 151
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 152
    .line 153
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    const-string v2, "updateSocialProfile was rejected"

    .line 156
    .line 157
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-direct {p1, v0, v7, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0

    .line 169
    :cond_6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 170
    .line 171
    .line 172
    iput v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->a:I

    .line 173
    .line 174
    invoke-static {p0}, LMb/p;->j(Lgi/c;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    if-ne p1, v0, :cond_7

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_7
    :goto_1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;

    .line 182
    .line 183
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;->getStatus()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    const-string v5, "success"

    .line 188
    .line 189
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_8

    .line 194
    .line 195
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->access$get_updateResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 200
    .line 201
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 202
    .line 203
    new-instance v2, Ljava/lang/Exception;

    .line 204
    .line 205
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;->getStatus()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    const-string v3, "Social onboard failed with status: "

    .line 210
    .line 211
    invoke-static {p1, v3}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-direct {v2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-direct {v0, v1, v7, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 225
    .line 226
    return-object p0

    .line 227
    :cond_8
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 228
    .line 229
    .line 230
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 239
    .line 240
    .line 241
    move-result-wide v8

    .line 242
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->a:I

    .line 243
    .line 244
    invoke-static {v8, v9, p0}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    if-ne p1, v0, :cond_9

    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_9
    :goto_2
    check-cast p1, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 252
    .line 253
    invoke-static {p1}, LXa/q;->a(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 254
    .line 255
    .line 256
    sget-object p1, LXa/q;->a:LXa/q;

    .line 257
    .line 258
    iput v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;->a:I

    .line 259
    .line 260
    invoke-virtual {p1, v6, p0}, LXa/q;->b(ZLkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    if-ne p0, v0, :cond_a

    .line 265
    .line 266
    :goto_3
    return-object v0

    .line 267
    :cond_a
    :goto_4
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->access$get_updateResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 272
    .line 273
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 274
    .line 275
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    invoke-direct {p1, v0, v1, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    return-object v1
.end method
