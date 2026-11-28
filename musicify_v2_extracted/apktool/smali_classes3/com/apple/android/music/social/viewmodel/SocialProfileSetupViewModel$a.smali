.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;->createProfile(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel$createProfile$1"
    f = "SocialProfileSetupViewModel.kt"
    l = {
        0x22,
        0x26
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/LinkedHashMap;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->e:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->f:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->e:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->c:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x2

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->b:I

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x1

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    if-eq v2, v6, :cond_1

    .line 14
    .line 15
    if-ne v2, v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LNj/G;

    .line 20
    .line 21
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 22
    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->a:Ljava/util/LinkedHashMap;

    .line 35
    .line 36
    iget-object v6, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v6, LNj/G;

    .line 39
    .line 40
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 41
    .line 42
    .line 43
    move-object v9, v6

    .line 44
    move-object v6, p1

    .line 45
    move-object p1, v9

    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-object p0, v6

    .line 48
    goto/16 :goto_5

    .line 49
    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, LNj/G;

    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postLoadingState()V

    .line 58
    .line 59
    .line 60
    :try_start_2
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 61
    .line 62
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v7, "name"

    .line 66
    .line 67
    iget-object v8, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->e:Ljava/lang/String;

    .line 68
    .line 69
    invoke-interface {v2, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    const-string v7, "handle"

    .line 73
    .line 74
    iget-object v8, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->f:Ljava/lang/String;

    .line 75
    .line 76
    invoke-interface {v2, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->shouldUploadProfileImage()Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-eqz v7, :cond_6

    .line 84
    .line 85
    invoke-virtual {v3}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->readImageData()[B

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    if-nez v7, :cond_3

    .line 90
    .line 91
    invoke-virtual {v3, v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 92
    .line 93
    .line 94
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    return-object p0

    .line 97
    :catch_1
    move-object p0, p1

    .line 98
    goto/16 :goto_5

    .line 99
    .line 100
    :cond_3
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->c:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->a:Ljava/util/LinkedHashMap;

    .line 103
    .line 104
    iput v6, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->b:I

    .line 105
    .line 106
    invoke-virtual {v3, v7, p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->uploadImageToServer([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    if-ne v6, v1, :cond_4

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    :goto_0
    check-cast v6, Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 114
    .line 115
    if-nez v6, :cond_5

    .line 116
    .line 117
    invoke-virtual {v3, v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 118
    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :cond_5
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getToken()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    if-eqz v6, :cond_6

    .line 128
    .line 129
    const-string v7, "artworkToken"

    .line 130
    .line 131
    invoke-interface {v2, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    :cond_6
    sget-object v6, LXa/q;->a:LXa/q;

    .line 135
    .line 136
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->c:Ljava/lang/Object;

    .line 137
    .line 138
    iput-object v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->a:Ljava/util/LinkedHashMap;

    .line 139
    .line 140
    iput v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel$a;->b:I

    .line 141
    .line 142
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 146
    .line 147
    sget-object v6, LXj/b;->b:LXj/b;

    .line 148
    .line 149
    new-instance v7, LXa/x;

    .line 150
    .line 151
    invoke-direct {v7, v2, v4}, LXa/x;-><init>(Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 152
    .line 153
    .line 154
    invoke-static {v6, v7, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 158
    if-ne p0, v1, :cond_7

    .line 159
    .line 160
    :goto_1
    return-object v1

    .line 161
    :cond_7
    move-object v9, p1

    .line 162
    move-object p1, p0

    .line 163
    move-object p0, v9

    .line 164
    :goto_2
    :try_start_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 165
    .line 166
    if-eqz p1, :cond_8

    .line 167
    .line 168
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-eqz v1, :cond_8

    .line 173
    .line 174
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Error;

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_8
    move-object v1, v4

    .line 182
    :goto_3
    if-eqz p1, :cond_a

    .line 183
    .line 184
    if-eqz v1, :cond_9

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_9
    invoke-virtual {v3, v4}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postSuccessResult(Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;)V

    .line 188
    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_a
    :goto_4
    new-instance p1, LO4/z;

    .line 192
    .line 193
    const/4 v2, 0x6

    .line 194
    invoke-direct {p1, v1, v2}, LO4/z;-><init>(Ljava/lang/Object;I)V

    .line 195
    .line 196
    .line 197
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v3, v1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->profileWriteFailureFor(Lcom/apple/android/music/mediaapi/models/Error;)Ldb/f;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {v3, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postUpdateFailure(Ldb/f;)V

    .line 205
    .line 206
    .line 207
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 208
    .line 209
    return-object p0

    .line 210
    :catch_2
    :goto_5
    new-instance p1, LSa/K;

    .line 211
    .line 212
    invoke-direct {p1, v0}, LSa/K;-><init>(I)V

    .line 213
    .line 214
    .line 215
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3, v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 219
    .line 220
    .line 221
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 222
    .line 223
    return-object p0
.end method
