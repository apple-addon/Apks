.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->toggleFollow()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k$a;
    }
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$toggleFollow$1"
    f = "SocialProfileViewModel.kt"
    l = {
        0x16d,
        0x16e,
        0x171
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/model/SocialProfileStatus;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/SocialProfileStatus;Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/SocialProfileStatus;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->c:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->d:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->e:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->e:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->c:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;-><init>(Lcom/apple/android/music/model/SocialProfileStatus;Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->a:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    if-eq v1, v4, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, LNj/G;

    .line 19
    .line 20
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, LNj/G;

    .line 35
    .line 36
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, LNj/G;

    .line 43
    .line 44
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, LNj/G;

    .line 55
    .line 56
    :try_start_3
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iget-object v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->c:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 63
    .line 64
    sget-object v6, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k$a;->a:[I

    .line 65
    .line 66
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    aget v5, v6, v5

    .line 71
    .line 72
    if-eq v5, v4, :cond_8

    .line 73
    .line 74
    if-eq v5, v3, :cond_8

    .line 75
    .line 76
    if-eq v5, v2, :cond_6

    .line 77
    .line 78
    const/4 v3, 0x4

    .line 79
    if-eq v5, v3, :cond_4

    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0

    .line 84
    :catch_0
    move-object v0, p1

    .line 85
    goto :goto_5

    .line 86
    :cond_4
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->d:Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->b:Ljava/lang/Object;

    .line 93
    .line 94
    iput v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->a:I

    .line 95
    .line 96
    invoke-interface {v1, v3, p0}, Lw9/a;->a0(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 100
    if-ne v1, v0, :cond_5

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    move-object v0, p1

    .line 104
    move-object p1, v1

    .line 105
    :goto_0
    :try_start_4
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_6
    :try_start_5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->d:Ljava/lang/String;

    .line 109
    .line 110
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->b:Ljava/lang/Object;

    .line 111
    .line 112
    iput v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->a:I

    .line 113
    .line 114
    invoke-interface {v1, v2, p0}, Lw9/a;->p0(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 118
    if-ne v1, v0, :cond_7

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_7
    move-object v0, p1

    .line 122
    move-object p1, v1

    .line 123
    :goto_1
    :try_start_6
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_8
    :try_start_7
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->d:Ljava/lang/String;

    .line 127
    .line 128
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->b:Ljava/lang/Object;

    .line 133
    .line 134
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->a:I

    .line 135
    .line 136
    invoke-interface {v1, v2, p0}, Lw9/a;->c0(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 140
    if-ne v1, v0, :cond_9

    .line 141
    .line 142
    :goto_2
    return-object v0

    .line 143
    :cond_9
    move-object v0, p1

    .line 144
    move-object p1, v1

    .line 145
    :goto_3
    :try_start_8
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 146
    .line 147
    :goto_4
    invoke-static {p1}, LO2/j;->i(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-nez v1, :cond_a

    .line 152
    .line 153
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->d:Ljava/lang/String;

    .line 154
    .line 155
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->c:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 156
    .line 157
    new-instance v3, Ldb/i;

    .line 158
    .line 159
    invoke-direct {v3, v1, v2, p1}, Ldb/i;-><init>(Ljava/lang/String;Lcom/apple/android/music/model/SocialProfileStatus;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v0, v3}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 163
    .line 164
    .line 165
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0

    .line 168
    :cond_a
    sget-object p1, LXa/q;->a:LXa/q;

    .line 169
    .line 170
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    sput-boolean v4, LXa/q;->g:Z

    .line 174
    .line 175
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->e:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 176
    .line 177
    invoke-virtual {p1, v4}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->reload(Z)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1

    .line 178
    .line 179
    .line 180
    goto :goto_6

    .line 181
    :catch_1
    :goto_5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$k;->d:Ljava/lang/String;

    .line 182
    .line 183
    new-instance p1, LAa/f;

    .line 184
    .line 185
    const/16 v1, 0xb

    .line 186
    .line 187
    invoke-direct {p1, p0, v1}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 188
    .line 189
    .line 190
    invoke-static {v0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 191
    .line 192
    .line 193
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0
.end method
