.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getUserProfileRequest(Ldb/k;)V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$getUserProfileRequest$1"
    f = "SocialProfileViewModel.kt"
    l = {
        0x1da,
        0x1dd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ldb/k;

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;


# direct methods
.method public constructor <init>(Ldb/k;Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/k;",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->b:Ldb/k;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->b:Ldb/k;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;-><init>(Ldb/k;Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->b:Ldb/k;

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    const/4 v6, 0x0

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-eq v1, v5, :cond_1

    .line 15
    .line 16
    if-ne v1, v4, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_7

    .line 50
    .line 51
    invoke-static {}, LJ3/F;->b()J

    .line 52
    .line 53
    .line 54
    move-result-wide v7

    .line 55
    sget-object p1, Ldb/k;->USER_PROFILE_MATCH_CHECK:Ldb/k;

    .line 56
    .line 57
    if-ne v3, p1, :cond_4

    .line 58
    .line 59
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p1, v7, v8}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-nez p1, :cond_6

    .line 72
    .line 73
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 74
    .line 75
    .line 76
    iput v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->a:I

    .line 77
    .line 78
    invoke-static {v7, v8, p0}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v0, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_4
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 89
    .line 90
    .line 91
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$e;->a:I

    .line 92
    .line 93
    invoke-static {v7, v8, p0}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v0, :cond_5

    .line 98
    .line 99
    :goto_1
    return-object v0

    .line 100
    :cond_5
    :goto_2
    check-cast p1, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 101
    .line 102
    :cond_6
    :goto_3
    invoke-static {p1}, LXa/q;->a(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$get_userProfile$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 110
    .line 111
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 112
    .line 113
    new-instance v2, Ldb/j;

    .line 114
    .line 115
    invoke-direct {v2, p1, v3}, Ldb/j;-><init>(Lcom/apple/android/music/storeapi/model/UserProfile;Ldb/k;)V

    .line 116
    .line 117
    .line 118
    invoke-direct {v0, v1, v2, v6}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_7
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$get_userProfile$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 130
    .line 131
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 132
    .line 133
    new-instance v1, Ldb/j;

    .line 134
    .line 135
    invoke-direct {v1, v6, v3}, Ldb/j;-><init>(Lcom/apple/android/music/storeapi/model/UserProfile;Ldb/k;)V

    .line 136
    .line 137
    .line 138
    invoke-direct {p1, v0, v1, v6}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    return-object p0
.end method
