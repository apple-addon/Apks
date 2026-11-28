.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;-><init>(Landroid/app/Application;)V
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
        "Ljava/lang/Boolean;",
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$isRestrictedAccountFlow$1"
    f = "FamilyViewModel.kt"
    l = {
        0x143,
        0x147,
        0x14c,
        0x150
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:I

.field public synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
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
    new-instance p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {p0, v0, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->b:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x1

    .line 10
    if-eqz v1, :cond_4

    .line 11
    .line 12
    if-eq v1, v6, :cond_3

    .line 13
    .line 14
    if-eq v1, v5, :cond_2

    .line 15
    .line 16
    if-eq v1, v4, :cond_1

    .line 17
    .line 18
    if-ne v1, v3, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto/16 :goto_9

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
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Ljava/lang/Boolean;

    .line 36
    .line 37
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v4, LQj/h;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Ljava/lang/String;

    .line 49
    .line 50
    iget-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v5, LQj/h;

    .line 53
    .line 54
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_2

    .line 58
    .line 59
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v1, LQj/h;

    .line 62
    .line 63
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 71
    .line 72
    move-object v1, p1

    .line 73
    check-cast v1, LQj/h;

    .line 74
    .line 75
    sget-object p1, Lja/L0;->a:Lja/L0;

    .line 76
    .line 77
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 78
    .line 79
    iput v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->b:I

    .line 80
    .line 81
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    sget-object v6, Lja/L0;->j:LO2/e$a;

    .line 86
    .line 87
    invoke-virtual {p1, v6, p0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-ne p1, v0, :cond_5

    .line 92
    .line 93
    goto/16 :goto_8

    .line 94
    .line 95
    :cond_5
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 96
    .line 97
    if-nez p1, :cond_c

    .line 98
    .line 99
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    sget-object v6, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 103
    .line 104
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    invoke-static {v7}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    sput-boolean v7, LJ7/b;->c:Z

    .line 117
    .line 118
    const-class v7, LJ7/b;

    .line 119
    .line 120
    sget-object v8, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 121
    .line 122
    invoke-virtual {v8, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    monitor-enter v7

    .line 127
    :try_start_0
    sget-object v8, LJ7/b;->d:LJ7/b;

    .line 128
    .line 129
    if-nez v8, :cond_6

    .line 130
    .line 131
    new-instance v8, LJ7/b;

    .line 132
    .line 133
    invoke-direct {v8, v6}, LJ7/b;-><init>(Landroid/content/Context;)V

    .line 134
    .line 135
    .line 136
    sput-object v8, LJ7/b;->d:LJ7/b;

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :catchall_0
    move-exception p0

    .line 140
    goto/16 :goto_5

    .line 141
    .line 142
    :cond_6
    :goto_1
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    .line 144
    monitor-exit v7

    .line 145
    sget-object v6, LJ7/b;->d:LJ7/b;

    .line 146
    .line 147
    if-eqz v6, :cond_b

    .line 148
    .line 149
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 150
    .line 151
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->a:Ljava/lang/Object;

    .line 152
    .line 153
    iput v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->b:I

    .line 154
    .line 155
    invoke-virtual {v6, p0}, LJ7/b;->isUserRestrictedAccount(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    if-ne v5, v0, :cond_7

    .line 160
    .line 161
    goto/16 :goto_8

    .line 162
    .line 163
    :cond_7
    move-object v9, v1

    .line 164
    move-object v1, p1

    .line 165
    move-object p1, v5

    .line 166
    move-object v5, v9

    .line 167
    :goto_2
    check-cast p1, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;

    .line 168
    .line 169
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    const-string v6, "null cannot be cast to non-null type com.apple.android.music.commerce.model.SecurityTypeResponse"

    .line 176
    .line 177
    invoke-static {p1, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    check-cast p1, Lcom/apple/android/music/commerce/model/SecurityTypeResponse;

    .line 181
    .line 182
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/SecurityTypeResponse;->isRestrictedAccount()Ljava/lang/Boolean;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    if-eqz p1, :cond_a

    .line 190
    .line 191
    sget-object v1, Lja/L0;->a:Lja/L0;

    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->a:Ljava/lang/Object;

    .line 200
    .line 201
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->b:I

    .line 202
    .line 203
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    sget-object v6, Lja/L0;->j:LO2/e$a;

    .line 208
    .line 209
    invoke-virtual {v4, v6, v1, p0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    if-ne v1, v0, :cond_8

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_8
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    :goto_3
    if-ne v1, v0, :cond_9

    .line 219
    .line 220
    goto :goto_8

    .line 221
    :cond_9
    move-object v1, p1

    .line 222
    move-object v4, v5

    .line 223
    :goto_4
    invoke-virtual {v1}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    move-object v1, v4

    .line 228
    goto :goto_6

    .line 229
    :cond_a
    move-object p1, v1

    .line 230
    move-object v1, v5

    .line 231
    goto :goto_6

    .line 232
    :cond_b
    const-string p0, "INSTANCE"

    .line 233
    .line 234
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw v2

    .line 238
    :goto_5
    monitor-exit v7

    .line 239
    throw p0

    .line 240
    :cond_c
    :goto_6
    if-eqz p1, :cond_d

    .line 241
    .line 242
    invoke-static {p1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    goto :goto_7

    .line 251
    :cond_d
    move-object p1, v2

    .line 252
    :goto_7
    iput-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->c:Ljava/lang/Object;

    .line 253
    .line 254
    iput-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->a:Ljava/lang/Object;

    .line 255
    .line 256
    iput v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;->b:I

    .line 257
    .line 258
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    if-ne p0, v0, :cond_e

    .line 263
    .line 264
    :goto_8
    return-object v0

    .line 265
    :cond_e
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 266
    .line 267
    return-object p0
.end method
