.class public final Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->updateUserProfile(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)V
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
    c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel$updateUserProfile$1"
    f = "ProfileEditViewModel.kt"
    l = {
        0x11c,
        0x11e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

.field public final synthetic d:Lcom/apple/android/music/storeapi/model/UserProfile;

.field public final synthetic e:Z

.field public final synthetic f:Lcom/google/android/material/textfield/TextInputEditText;

.field public final synthetic g:Lcom/google/android/material/textfield/TextInputEditText;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            "Z",
            "Lcom/google/android/material/textfield/TextInputEditText;",
            "Lcom/google/android/material/textfield/TextInputEditText;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->c:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->d:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->e:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->f:Lcom/google/android/material/textfield/TextInputEditText;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->g:Lcom/google/android/material/textfield/TextInputEditText;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->f:Lcom/google/android/material/textfield/TextInputEditText;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->g:Lcom/google/android/material/textfield/TextInputEditText;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->c:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->d:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 10
    .line 11
    iget-boolean v3, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->e:Z

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->b:Ljava/lang/Object;

    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->c:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 6
    .line 7
    const-string v3, "<this>"

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v5, :cond_1

    .line 14
    .line 15
    if-ne v1, v4, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LNj/G;

    .line 20
    .line 21
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, LNj/G;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, LNj/G;

    .line 49
    .line 50
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postLoadingState()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->validateAndGetDsid()Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_b

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide v6

    .line 66
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getHasProfileChanged()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    iget-boolean v8, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->e:Z

    .line 71
    .line 72
    iget-object v9, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->d:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 73
    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->f:Lcom/google/android/material/textfield/TextInputEditText;

    .line 77
    .line 78
    iget-object v10, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->g:Lcom/google/android/material/textfield/TextInputEditText;

    .line 79
    .line 80
    invoke-virtual {v2, v9, v8, v1, v10}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->buildProfileUpdateObject(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-nez v1, :cond_5

    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_3
    new-instance v1, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 90
    .line 91
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/model/UserProfile;-><init>()V

    .line 92
    .line 93
    .line 94
    if-eqz v8, :cond_5

    .line 95
    .line 96
    const/4 v8, 0x0

    .line 97
    if-eqz v9, :cond_4

    .line 98
    .line 99
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/UserProfile;->isPrivate()Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-ne v9, v5, :cond_4

    .line 104
    .line 105
    move v8, v5

    .line 106
    :cond_4
    invoke-virtual {v1, v8}, Lcom/apple/android/music/storeapi/model/UserProfile;->setPrivate(Z)V

    .line 107
    .line 108
    .line 109
    :cond_5
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getHasProfileImageChanged()Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_6

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->shouldUploadProfileImage()Z

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    if-nez v8, :cond_6

    .line 120
    .line 121
    sget-object v8, Lcom/apple/android/music/storeapi/model/UserProfileImage;->Companion:Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;

    .line 122
    .line 123
    sget-object v9, Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;->ProfileImage:Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;

    .line 124
    .line 125
    const-string v10, " "

    .line 126
    .line 127
    invoke-virtual {v8, v9, v10, v10}, Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;->fromUpdateUser(Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-virtual {v1, v8}, Lcom/apple/android/music/storeapi/model/UserProfile;->setProfileImage(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V

    .line 132
    .line 133
    .line 134
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->shouldUploadProfileImage()Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_8

    .line 139
    .line 140
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->b:Ljava/lang/Object;

    .line 141
    .line 142
    iput v5, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->a:I

    .line 143
    .line 144
    invoke-virtual {v2, v6, v7, v1, p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->updateProfileWithImage(JLcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    if-ne p0, v0, :cond_7

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_7
    move-object v11, p1

    .line 152
    move-object p1, p0

    .line 153
    move-object p0, v11

    .line 154
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_8
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->b:Ljava/lang/Object;

    .line 158
    .line 159
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;->a:I

    .line 160
    .line 161
    invoke-virtual {v2, v6, v7, v1, p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->updateProfileWithoutImage(JLcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    if-ne p0, v0, :cond_9

    .line 166
    .line 167
    :goto_1
    return-object v0

    .line 168
    :cond_9
    move-object v11, p1

    .line 169
    move-object p1, p0

    .line 170
    move-object p0, v11

    .line 171
    :goto_2
    check-cast p1, Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;

    .line 172
    .line 173
    :goto_3
    if-eqz p1, :cond_a

    .line 174
    .line 175
    invoke-virtual {v2, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postSuccessResult(Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;)V

    .line 176
    .line 177
    .line 178
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    :cond_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    return-object p0
.end method
