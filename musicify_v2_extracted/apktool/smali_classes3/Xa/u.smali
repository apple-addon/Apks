.class public final LXa/u;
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
        "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.social.SocialProfileCache$load$2$1"
    f = "SocialProfileCache.kt"
    l = {
        0x9e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

.field public b:I

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LXa/u;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LXa/u;->c:Z

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, LXa/u;

    .line 2
    .line 3
    iget-boolean p0, p0, LXa/u;->c:Z

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LXa/u;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, LXa/u;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LXa/u;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LXa/u;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, LXa/u;->b:I

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LXa/u;->a:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, LXa/q;->c:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 29
    .line 30
    iget-boolean v2, p0, LXa/u;->c:Z

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    sget-boolean v2, LXa/q;->g:Z

    .line 37
    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    sget-object v2, LXa/q;->a:LXa/q;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 50
    .line 51
    sget-object v5, Lja/T0;->n:LO2/e$a;

    .line 52
    .line 53
    invoke-virtual {v2, v5, v4}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_2

    .line 64
    .line 65
    return-object p1

    .line 66
    :cond_2
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    iput-object p1, p0, LXa/u;->a:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 73
    .line 74
    iput v3, p0, LXa/u;->b:I

    .line 75
    .line 76
    invoke-interface {v2, p0}, Lw9/a;->v(Lgi/c;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-ne p0, v1, :cond_3

    .line 81
    .line 82
    return-object v1

    .line 83
    :cond_3
    move-object v6, p1

    .line 84
    move-object p1, p0

    .line 85
    move-object p0, v6

    .line 86
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_4

    .line 96
    .line 97
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_4
    move-object p1, v1

    .line 105
    :goto_1
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 106
    .line 107
    if-eqz v2, :cond_5

    .line 108
    .line 109
    check-cast p1, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_5
    move-object p1, v1

    .line 113
    :goto_2
    if-nez p1, :cond_6

    .line 114
    .line 115
    sget-object p1, LXa/q;->a:LXa/q;

    .line 116
    .line 117
    new-instance v1, LXa/t;

    .line 118
    .line 119
    invoke-direct {v1, v0}, LXa/t;-><init>(I)V

    .line 120
    .line 121
    .line 122
    invoke-static {p1, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 123
    .line 124
    .line 125
    return-object p0

    .line 126
    :cond_6
    sget-object p0, LXa/q;->a:LXa/q;

    .line 127
    .line 128
    sput-object p1, LXa/q;->c:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 129
    .line 130
    sget-object p0, LXa/q;->b:LQj/y0;

    .line 131
    .line 132
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v1, p1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    sput-boolean v0, LXa/q;->g:Z

    .line 139
    .line 140
    invoke-static {v0}, Lja/T0;->n(Z)V

    .line 141
    .line 142
    .line 143
    sget-object p0, LXa/q;->a:LXa/q;

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->isOnboarded()Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    invoke-static {}, Lja/T0;->i()Z

    .line 153
    .line 154
    .line 155
    move-result p0

    .line 156
    if-eq v2, p0, :cond_7

    .line 157
    .line 158
    move v0, v3

    .line 159
    :cond_7
    invoke-static {v2}, Lja/T0;->m(Z)V

    .line 160
    .line 161
    .line 162
    if-eqz v0, :cond_8

    .line 163
    .line 164
    new-instance p0, LP9/a;

    .line 165
    .line 166
    sget-object v0, Lcom/apple/android/music/viewmodel/e;->SOCIAL_ONBOARDED_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 167
    .line 168
    invoke-direct {p0, v0, v1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 172
    .line 173
    .line 174
    :cond_8
    return-object p1
.end method
