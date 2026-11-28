.class public final Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->updateUserPrivacyPreference(ZZ)V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel$updateUserPrivacyPreference$1"
    f = "SocialProfilePrivacyConfirmationViewModel.kt"
    l = {
        0x8e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

.field public final synthetic d:Z

.field public final synthetic e:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;ZZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;",
            "ZZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->d:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->e:Z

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->d:Z

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->e:Z

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;ZZLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;

    .line 6
    .line 7
    const-string v3, "<this>"

    .line 8
    .line 9
    iget-boolean v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->e:Z

    .line 10
    .line 11
    iget-boolean v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->d:Z

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    const/4 v7, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    if-ne v1, v6, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, LNj/G;

    .line 22
    .line 23
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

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
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LNj/G;

    .line 41
    .line 42
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->access$get_updatePrivacyResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v8, Lcom/apple/android/music/common/T0;

    .line 50
    .line 51
    sget-object v9, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 52
    .line 53
    invoke-direct {v8, v9, v7, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v8}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sget-object v1, LXa/q;->a:LXa/q;

    .line 60
    .line 61
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    new-instance v9, Lkotlin/Pair;

    .line 66
    .line 67
    const-string v10, "isDiscoverableByContact"

    .line 68
    .line 69
    invoke-direct {v9, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    new-instance v10, Lkotlin/Pair;

    .line 77
    .line 78
    const-string v11, "isContactCheckAllowed"

    .line 79
    .line 80
    invoke-direct {v10, v11, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    filled-new-array {v9, v10}, [Lkotlin/Pair;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    invoke-static {v8}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->b:Ljava/lang/Object;

    .line 92
    .line 93
    iput v6, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;->a:I

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {v8, p0}, LXa/q;->d(Ljava/util/Map;Lgi/i;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-ne p0, v0, :cond_2

    .line 103
    .line 104
    return-object v0

    .line 105
    :cond_2
    move-object v12, p1

    .line 106
    move-object p1, p0

    .line 107
    move-object p0, v12

    .line 108
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->access$getCachedUserProfile$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-eqz v0, :cond_3

    .line 119
    .line 120
    invoke-virtual {v0, v5}, Lcom/apple/android/music/storeapi/model/UserProfile;->setDiscoverableByContact(Z)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setContactsCheckAllowed(Z)V

    .line 124
    .line 125
    .line 126
    invoke-static {v0}, LXa/q;->a(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 127
    .line 128
    .line 129
    :cond_3
    if-eqz p1, :cond_4

    .line 130
    .line 131
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->access$get_updatePrivacyResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 136
    .line 137
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 138
    .line 139
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    invoke-direct {v0, v1, v2, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_4
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->access$get_updatePrivacyResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 153
    .line 154
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 155
    .line 156
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 157
    .line 158
    const-string v4, "updateSocialProfile returned null"

    .line 159
    .line 160
    invoke-direct {v2, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-direct {v0, v1, v7, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    :goto_1
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0
.end method
