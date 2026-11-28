.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->toggleFollow(Ldb/g;)V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$toggleFollow$1"
    f = "SocialProfileRoomViewModel.kt"
    l = {
        0xbf,
        0xc0,
        0xc1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Z

.field public final synthetic d:Ldb/g;

.field public final synthetic e:Z

.field public final synthetic f:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;


# direct methods
.method public constructor <init>(ZLdb/g;ZLcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ldb/g;",
            "Z",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->c:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->e:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->f:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;

    .line 2
    .line 3
    iget-boolean v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->e:Z

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->f:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->c:Z

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;-><init>(ZLdb/g;ZLcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->a:I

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
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->b:Ljava/lang/Object;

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
    goto/16 :goto_3

    .line 24
    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, LNj/G;

    .line 36
    .line 37
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, LNj/G;

    .line 44
    .line 45
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->b:Ljava/lang/Object;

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
    iget-boolean v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->c:Z

    .line 63
    .line 64
    if-eqz v5, :cond_5

    .line 65
    .line 66
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 67
    .line 68
    iget-object v2, v2, Ldb/g;->a:Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->b:Ljava/lang/Object;

    .line 75
    .line 76
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->a:I

    .line 77
    .line 78
    invoke-interface {v1, v2, p0}, Lw9/a;->a0(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 82
    if-ne v1, v0, :cond_4

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    move-object v0, p1

    .line 86
    move-object p1, v1

    .line 87
    :goto_0
    :try_start_4
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :catch_0
    move-object v0, p1

    .line 91
    goto :goto_5

    .line 92
    :cond_5
    :try_start_5
    iget-boolean v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->e:Z

    .line 93
    .line 94
    if-eqz v5, :cond_7

    .line 95
    .line 96
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 97
    .line 98
    iget-object v2, v2, Ldb/g;->a:Ljava/lang/String;

    .line 99
    .line 100
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->b:Ljava/lang/Object;

    .line 101
    .line 102
    iput v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->a:I

    .line 103
    .line 104
    invoke-interface {v1, v2, p0}, Lw9/a;->p0(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 108
    if-ne v1, v0, :cond_6

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_6
    move-object v0, p1

    .line 112
    move-object p1, v1

    .line 113
    :goto_1
    :try_start_6
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_7
    :try_start_7
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 117
    .line 118
    iget-object v3, v3, Ldb/g;->a:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->b:Ljava/lang/Object;

    .line 125
    .line 126
    iput v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->a:I

    .line 127
    .line 128
    invoke-interface {v1, v3, p0}, Lw9/a;->c0(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 132
    if-ne v1, v0, :cond_8

    .line 133
    .line 134
    :goto_2
    return-object v0

    .line 135
    :cond_8
    move-object v0, p1

    .line 136
    move-object p1, v1

    .line 137
    :goto_3
    :try_start_8
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 138
    .line 139
    :goto_4
    invoke-static {p1}, LO2/j;->i(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-nez v1, :cond_9

    .line 144
    .line 145
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 146
    .line 147
    new-instance v2, LSb/K;

    .line 148
    .line 149
    const/4 v3, 0x4

    .line 150
    invoke-direct {v2, v1, v3, p1}, LSb/K;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v0, v2}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 154
    .line 155
    .line 156
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->f:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 157
    .line 158
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 159
    .line 160
    invoke-static {p1, v1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$revertFollowState(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ldb/g;)V

    .line 161
    .line 162
    .line 163
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0

    .line 166
    :cond_9
    invoke-static {v4}, Lja/T0;->n(Z)V

    .line 167
    .line 168
    .line 169
    sget-object p1, LXa/q;->a:LXa/q;

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    sput-boolean v4, LXa/q;->g:Z
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1

    .line 175
    .line 176
    goto :goto_6

    .line 177
    :catch_1
    :goto_5
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 178
    .line 179
    new-instance v1, LF7/p;

    .line 180
    .line 181
    const/4 v2, 0x4

    .line 182
    invoke-direct {v1, p1, v2}, LF7/p;-><init>(Ljava/lang/Object;I)V

    .line 183
    .line 184
    .line 185
    invoke-static {v0, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 186
    .line 187
    .line 188
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->f:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 189
    .line 190
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;->d:Ldb/g;

    .line 191
    .line 192
    invoke-static {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$revertFollowState(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ldb/g;)V

    .line 193
    .line 194
    .line 195
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0
.end method
