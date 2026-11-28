.class public final LXa/g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.social.SocialHelperExt$Companion$showActionSheetForSocialProfile$2"
    f = "SocialHelperExt.kt"
    l = {
        0x5d,
        0x66,
        0x6c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/UserProfile;

.field public b:Lcom/apple/android/music/model/CollectionItemView;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic e:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/fragment/app/t;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/common/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/fragment/app/t;",
            ">;",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/common/r;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LXa/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LXa/g;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    iput-object p2, p0, LXa/g;->e:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    iput-object p3, p0, LXa/g;->f:Ljava/lang/ref/WeakReference;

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
    .locals 2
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
    new-instance p1, LXa/g;

    .line 2
    .line 3
    iget-object v0, p0, LXa/g;->e:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    iget-object v1, p0, LXa/g;->f:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    iget-object p0, p0, LXa/g;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LXa/g;-><init>(Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LXa/g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LXa/g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LXa/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LXa/g;->c:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v4, :cond_2

    .line 12
    .line 13
    if-eq v1, v3, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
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
    iget-object v1, p0, LXa/g;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    iget-object v3, p0, LXa/g;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 33
    .line 34
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 54
    .line 55
    .line 56
    move-result-wide v6

    .line 57
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p1, v6, v7}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-nez p1, :cond_5

    .line 70
    .line 71
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 72
    .line 73
    .line 74
    iput v4, p0, LXa/g;->c:I

    .line 75
    .line 76
    invoke-static {v6, v7, p0}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_4

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_4
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 84
    .line 85
    :cond_5
    invoke-static {p1}, LXa/q;->a(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, LXa/g;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 89
    .line 90
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    if-eqz v4, :cond_8

    .line 95
    .line 96
    sget-object v6, LXa/p;->a:LXa/p;

    .line 97
    .line 98
    iput-object p1, p0, LXa/g;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 99
    .line 100
    iput-object v1, p0, LXa/g;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 101
    .line 102
    iput v3, p0, LXa/g;->c:I

    .line 103
    .line 104
    invoke-virtual {v6, v4, p0}, LXa/p;->a(Ljava/lang/String;Lgi/c;)Ljava/lang/Enum;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    if-ne v3, v0, :cond_6

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_6
    move-object v12, v3

    .line 112
    move-object v3, p1

    .line 113
    move-object p1, v12

    .line 114
    :goto_1
    check-cast p1, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 115
    .line 116
    sget-object v4, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 117
    .line 118
    if-eq p1, v4, :cond_7

    .line 119
    .line 120
    invoke-interface {v1, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 121
    .line 122
    .line 123
    :cond_7
    move-object v10, v3

    .line 124
    goto :goto_2

    .line 125
    :cond_8
    move-object v10, p1

    .line 126
    :goto_2
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 127
    .line 128
    sget-object p1, LUj/q;->a:LOj/e;

    .line 129
    .line 130
    new-instance v6, LXa/g$a;

    .line 131
    .line 132
    iget-object v7, p0, LXa/g;->e:Ljava/lang/ref/WeakReference;

    .line 133
    .line 134
    iget-object v8, p0, LXa/g;->f:Ljava/lang/ref/WeakReference;

    .line 135
    .line 136
    iget-object v9, p0, LXa/g;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 137
    .line 138
    const/4 v11, 0x0

    .line 139
    invoke-direct/range {v6 .. v11}, LXa/g$a;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)V

    .line 140
    .line 141
    .line 142
    iput-object v5, p0, LXa/g;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 143
    .line 144
    iput-object v5, p0, LXa/g;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 145
    .line 146
    iput v2, p0, LXa/g;->c:I

    .line 147
    .line 148
    invoke-static {p1, v6, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-ne p0, v0, :cond_9

    .line 153
    .line 154
    :goto_3
    return-object v0

    .line 155
    :cond_9
    :goto_4
    sput-object v5, LXa/h;->d:LNj/J0;

    .line 156
    .line 157
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0
.end method
