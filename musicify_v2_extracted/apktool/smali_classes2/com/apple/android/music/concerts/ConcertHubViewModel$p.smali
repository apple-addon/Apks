.class public final Lcom/apple/android/music/concerts/ConcertHubViewModel$p;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubViewModel;->updateShowTooltip(Landroid/location/Location;)V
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
    c = "com.apple.android.music.concerts.ConcertHubViewModel$updateShowTooltip$1"
    f = "ConcertHubViewModel.kt"
    l = {
        0xf1,
        0xf1,
        0xf3,
        0xf4,
        0xfd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Z

.field public c:I

.field public final synthetic d:Landroid/location/Location;

.field public final synthetic e:Lcom/apple/android/music/concerts/ConcertHubViewModel;


# direct methods
.method public constructor <init>(Landroid/location/Location;Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/location/Location;",
            "Lcom/apple/android/music/concerts/ConcertHubViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertHubViewModel$p;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->d:Landroid/location/Location;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->e:Lcom/apple/android/music/concerts/ConcertHubViewModel;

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
    new-instance p1, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->d:Landroid/location/Location;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->e:Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;-><init>(Landroid/location/Location;Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->c:I

    .line 6
    .line 7
    const/4 v3, 0x5

    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x2

    .line 11
    const/4 v7, 0x1

    .line 12
    const/4 v8, 0x0

    .line 13
    if-eqz v2, :cond_5

    .line 14
    .line 15
    if-eq v2, v7, :cond_4

    .line 16
    .line 17
    if-eq v2, v6, :cond_3

    .line 18
    .line 19
    if-eq v2, v5, :cond_2

    .line 20
    .line 21
    if-eq v2, v4, :cond_1

    .line 22
    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lj8/C;

    .line 28
    .line 29
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_5

    .line 33
    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_1
    iget-boolean v2, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->b:Z

    .line 43
    .line 44
    iget-object v4, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v4, Lj8/C;

    .line 47
    .line 48
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move v5, v2

    .line 52
    move-object v2, v4

    .line 53
    move-object/from16 v4, p1

    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_2
    iget-object v2, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v2, Lj8/C;

    .line 60
    .line 61
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    move-object/from16 v5, p1

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object/from16 v2, p1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    iget-object v2, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v2, Lj8/B;

    .line 76
    .line 77
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    move-object v9, v2

    .line 81
    move-object/from16 v2, p1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    new-instance v9, Lj8/B;

    .line 88
    .line 89
    iget-object v2, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->d:Landroid/location/Location;

    .line 90
    .line 91
    invoke-virtual {v2}, Landroid/location/Location;->getLatitude()D

    .line 92
    .line 93
    .line 94
    move-result-wide v10

    .line 95
    invoke-virtual {v2}, Landroid/location/Location;->getLongitude()D

    .line 96
    .line 97
    .line 98
    move-result-wide v12

    .line 99
    const/16 v15, 0x8

    .line 100
    .line 101
    const/4 v14, 0x0

    .line 102
    invoke-direct/range {v9 .. v15}, Lj8/B;-><init>(DDLj8/K;I)V

    .line 103
    .line 104
    .line 105
    sget-object v2, Lj8/J;->a:Lj8/J;

    .line 106
    .line 107
    iput-object v9, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 108
    .line 109
    iput v7, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->c:I

    .line 110
    .line 111
    invoke-virtual {v2, v9, v0}, Lj8/J;->c(Lj8/B;Lgi/c;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    if-ne v2, v1, :cond_6

    .line 116
    .line 117
    goto/16 :goto_4

    .line 118
    .line 119
    :cond_6
    :goto_0
    check-cast v2, Lj8/C;

    .line 120
    .line 121
    if-nez v2, :cond_8

    .line 122
    .line 123
    sget-object v2, Lj8/J;->a:Lj8/J;

    .line 124
    .line 125
    iput-object v8, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 126
    .line 127
    iput v6, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->c:I

    .line 128
    .line 129
    invoke-virtual {v2, v9, v0}, Lj8/J;->d(Lj8/B;Lgi/c;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    if-ne v2, v1, :cond_7

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_7
    :goto_1
    check-cast v2, Lj8/C;

    .line 137
    .line 138
    :cond_8
    invoke-static {}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    sget-object v6, Lja/r;->a:Lja/r;

    .line 145
    .line 146
    iput-object v2, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 147
    .line 148
    iput v5, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->c:I

    .line 149
    .line 150
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 158
    .line 159
    sget-object v9, Lja/r;->b:LO2/e$a;

    .line 160
    .line 161
    invoke-virtual {v5, v9, v6, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    if-ne v5, v1, :cond_9

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_9
    :goto_2
    check-cast v5, Ljava/lang/Boolean;

    .line 169
    .line 170
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    sget-object v6, Lja/r;->a:Lja/r;

    .line 175
    .line 176
    iput-object v2, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 177
    .line 178
    iput-boolean v5, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->b:Z

    .line 179
    .line 180
    iput v4, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->c:I

    .line 181
    .line 182
    invoke-virtual {v6, v0}, Lja/r;->d(Lgi/c;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    if-ne v4, v1, :cond_a

    .line 187
    .line 188
    goto :goto_4

    .line 189
    :cond_a
    :goto_3
    check-cast v4, Lj8/B;

    .line 190
    .line 191
    iget-object v6, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->e:Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 192
    .line 193
    if-ne v5, v7, :cond_c

    .line 194
    .line 195
    if-eqz v2, :cond_c

    .line 196
    .line 197
    if-eqz v4, :cond_c

    .line 198
    .line 199
    invoke-static {v6, v2, v4}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$determineShowTooltip(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lj8/C;Lj8/B;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v6}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getShowTooltipStateFlow()LQj/x0;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-eqz v0, :cond_b

    .line 211
    .line 212
    goto :goto_7

    .line 213
    :cond_b
    iget-object v0, v2, Lj8/C;->a:Lj8/B;

    .line 214
    .line 215
    iget-object v1, v2, Lj8/C;->c:Ljava/lang/String;

    .line 216
    .line 217
    invoke-static {v0, v1}, Lja/r;->h(Lj8/B;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_c
    invoke-static {v6}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$get_showToolTipStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LQj/j0;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    iput-object v2, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->a:Ljava/lang/Object;

    .line 226
    .line 227
    iput v3, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;->c:I

    .line 228
    .line 229
    invoke-interface {v4, v8, v0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    if-ne v0, v1, :cond_d

    .line 234
    .line 235
    :goto_4
    return-object v1

    .line 236
    :cond_d
    move-object v0, v2

    .line 237
    :goto_5
    if-eqz v0, :cond_e

    .line 238
    .line 239
    iget-object v1, v0, Lj8/C;->a:Lj8/B;

    .line 240
    .line 241
    goto :goto_6

    .line 242
    :cond_e
    move-object v1, v8

    .line 243
    :goto_6
    if-eqz v0, :cond_f

    .line 244
    .line 245
    iget-object v8, v0, Lj8/C;->c:Ljava/lang/String;

    .line 246
    .line 247
    :cond_f
    invoke-static {v1, v8}, Lja/r;->h(Lj8/B;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 251
    .line 252
    return-object v0
.end method
