.class public final Lcom/apple/android/music/sdk/SdkLandingViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/sdk/SdkLandingViewModel;->execute(Lcom/apple/android/music/sdk/SdkLandingViewModel$d;)V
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
    c = "com.apple.android.music.sdk.SdkLandingViewModel$execute$1"
    f = "SdkLandingViewModel.kt"
    l = {
        0x7e,
        0x7f,
        0x84
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

.field public final synthetic c:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

.field public final synthetic d:Lcom/apple/android/music/sdk/SdkLandingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;Lcom/apple/android/music/sdk/SdkLandingViewModel$d;Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/sdk/SdkLandingViewModel$e;",
            "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;",
            "Lcom/apple/android/music/sdk/SdkLandingViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/sdk/SdkLandingViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->b:Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->c:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->d:Lcom/apple/android/music/sdk/SdkLandingViewModel;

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
    new-instance p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->c:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->d:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->b:Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;-><init>(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;Lcom/apple/android/music/sdk/SdkLandingViewModel$d;Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->c:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->d:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x3

    .line 12
    const/4 v7, 0x2

    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    if-eq v1, v4, :cond_2

    .line 16
    .line 17
    if-eq v1, v7, :cond_1

    .line 18
    .line 19
    if-ne v1, v6, :cond_0

    .line 20
    .line 21
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto/16 :goto_3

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
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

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
    invoke-static {}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->b:Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 49
    .line 50
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    :try_start_2
    invoke-static {v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$get_state$p(Lcom/apple/android/music/sdk/SdkLandingViewModel;)LQj/j0;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 62
    .line 63
    iget-boolean p1, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a:Z

    .line 64
    .line 65
    if-nez p1, :cond_5

    .line 66
    .line 67
    iput v4, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->a:I

    .line 68
    .line 69
    invoke-static {v3, p0}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$signIn(Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, v0, :cond_4

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_5

    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_5
    invoke-static {v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$get_state$p(Lcom/apple/android/music/sdk/SdkLandingViewModel;)LQj/j0;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 96
    .line 97
    iget-boolean p1, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->b:Z

    .line 98
    .line 99
    if-nez p1, :cond_7

    .line 100
    .line 101
    iget-object p1, v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$d;->b:Ljava/lang/String;

    .line 102
    .line 103
    iput v7, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->a:I

    .line 104
    .line 105
    invoke-static {v3, p1, p0}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$subscribe(Lcom/apple/android/music/sdk/SdkLandingViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-ne p1, v0, :cond_6

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_6
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_7

    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :cond_7
    iget-boolean p1, v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$d;->c:Z

    .line 124
    .line 125
    if-nez p1, :cond_9

    .line 126
    .line 127
    invoke-static {v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$get_state$p(Lcom/apple/android/music/sdk/SdkLandingViewModel;)LQj/j0;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    check-cast p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 136
    .line 137
    iget-boolean p1, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->d:Z

    .line 138
    .line 139
    if-nez p1, :cond_9

    .line 140
    .line 141
    invoke-static {v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$get_state$p(Lcom/apple/android/music/sdk/SdkLandingViewModel;)LQj/j0;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    :cond_8
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    move-object v0, p1

    .line 150
    check-cast v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 151
    .line 152
    const/16 v1, 0x3b

    .line 153
    .line 154
    invoke-static {v0, v4, v5, v5, v1}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-interface {p0, p1, v0}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    if-eqz p1, :cond_8

    .line 163
    .line 164
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0

    .line 167
    :cond_9
    iget-object p1, v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$d;->a:Ljava/lang/String;

    .line 168
    .line 169
    iput v6, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;->a:I

    .line 170
    .line 171
    invoke-static {v3, p1, p0}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$fetchMusicUserToken(Lcom/apple/android/music/sdk/SdkLandingViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 175
    if-ne p0, v0, :cond_b

    .line 176
    .line 177
    :goto_2
    return-object v0

    .line 178
    :catch_0
    invoke-static {}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    invoke-static {v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$get_state$p(Lcom/apple/android/music/sdk/SdkLandingViewModel;)LQj/j0;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    :cond_a
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    move-object v0, p1

    .line 190
    check-cast v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 191
    .line 192
    sget-object v1, Lcom/apple/android/music/sdk/SdkLandingViewModel$b;->TOKEN_FETCH_FAILED:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 193
    .line 194
    const/16 v2, 0x1f

    .line 195
    .line 196
    const/4 v3, 0x0

    .line 197
    invoke-static {v0, v3, v5, v1, v2}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-interface {p0, p1, v0}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    if-eqz p1, :cond_a

    .line 206
    .line 207
    :cond_b
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    return-object p0

    .line 210
    :catch_1
    move-exception p0

    .line 211
    invoke-static {}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    throw p0
.end method
