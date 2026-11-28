.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Ljava/lang/String;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getICloudLoginToken$1"
    f = "FamilyViewModel.kt"
    l = {
        0x449,
        0x80,
        0x83,
        0x86
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LZj/a;

.field public b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->c:I

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x3

    .line 9
    const/4 v6, 0x0

    .line 10
    if-eqz v1, :cond_4

    .line 11
    .line 12
    if-eq v1, v4, :cond_3

    .line 13
    .line 14
    if-eq v1, v3, :cond_2

    .line 15
    .line 16
    if-eq v1, v5, :cond_1

    .line 17
    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, LZj/a;

    .line 23
    .line 24
    :goto_0
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    goto/16 :goto_4

    .line 28
    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto/16 :goto_7

    .line 31
    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 46
    .line 47
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->a:LZj/a;

    .line 48
    .line 49
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v4, LQj/h;

    .line 52
    .line 53
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    move-object p0, v3

    .line 59
    goto/16 :goto_7

    .line 60
    .line 61
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 62
    .line 63
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->a:LZj/a;

    .line 64
    .line 65
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v7, LQj/h;

    .line 68
    .line 69
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object p1, v7

    .line 73
    goto :goto_1

    .line 74
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p1, LQj/h;

    .line 80
    .line 81
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 82
    .line 83
    invoke-static {v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getIcloudLoginMutex$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LZj/a;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 88
    .line 89
    iput-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->a:LZj/a;

    .line 90
    .line 91
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 92
    .line 93
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->c:I

    .line 94
    .line 95
    invoke-interface {v7, p0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    if-ne v4, v0, :cond_5

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_5
    move-object v4, v7

    .line 103
    :goto_1
    :try_start_2
    sget-object v7, Lja/c;->a:Lja/c;

    .line 104
    .line 105
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 106
    .line 107
    iput-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->a:LZj/a;

    .line 108
    .line 109
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 110
    .line 111
    iput v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->c:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 112
    .line 113
    :try_start_3
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    sget-object v7, Lja/c;->q:LO2/e$a;

    .line 121
    .line 122
    invoke-virtual {v3, v7, p0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 126
    if-ne v3, v0, :cond_6

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    move-object v8, v4

    .line 130
    move-object v4, p1

    .line 131
    move-object p1, v3

    .line 132
    move-object v3, v8

    .line 133
    :goto_2
    :try_start_4
    check-cast p1, Ljava/lang/String;

    .line 134
    .line 135
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    if-nez p1, :cond_8

    .line 139
    .line 140
    const/4 p1, 0x0

    .line 141
    invoke-static {v1, p1, v6, v5, v6}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->loginToICloud$default(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;ZLjava/lang/String;ILjava/lang/Object;)LQj/g;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V$a;

    .line 146
    .line 147
    invoke-direct {v1, v4}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V$a;-><init>(LQj/h;)V

    .line 148
    .line 149
    .line 150
    iput-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 151
    .line 152
    iput-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->a:LZj/a;

    .line 153
    .line 154
    iput-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 155
    .line 156
    iput v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->c:I

    .line 157
    .line 158
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-ne p0, v0, :cond_7

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_7
    move-object p0, v3

    .line 166
    goto :goto_4

    .line 167
    :cond_8
    iput-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->d:Ljava/lang/Object;

    .line 168
    .line 169
    iput-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->a:LZj/a;

    .line 170
    .line 171
    iput-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 172
    .line 173
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;->c:I

    .line 174
    .line 175
    invoke-interface {v4, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 179
    if-ne p0, v0, :cond_7

    .line 180
    .line 181
    :goto_3
    return-object v0

    .line 182
    :goto_4
    :try_start_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 183
    .line 184
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    .line 189
    return-object p0

    .line 190
    :goto_5
    move-object p1, p0

    .line 191
    goto :goto_6

    .line 192
    :catchall_2
    move-exception p0

    .line 193
    goto :goto_5

    .line 194
    :goto_6
    move-object p0, v4

    .line 195
    goto :goto_7

    .line 196
    :catchall_3
    move-exception p1

    .line 197
    goto :goto_6

    .line 198
    :goto_7
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    throw p1
.end method
