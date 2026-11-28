.class public final Lw9/b0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEntities$2"
    f = "MediaApiImpl.kt"
    l = {
        0x1be,
        0x1bf,
        0x1bb
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ly9/h;

.field public b:Ljava/lang/Long;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public final synthetic f:Lw9/Q;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lw9/Q;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw9/Q;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/b0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/b0;->f:Lw9/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/b0;->g:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/b0;->h:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lw9/b0;->j:Ljava/util/Map;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw9/b0;

    .line 2
    .line 3
    iget-object v3, p0, Lw9/b0;->h:Ljava/util/List;

    .line 4
    .line 5
    iget-object v4, p0, Lw9/b0;->j:Ljava/util/Map;

    .line 6
    .line 7
    iget-object v1, p0, Lw9/b0;->f:Lw9/Q;

    .line 8
    .line 9
    iget-object v2, p0, Lw9/b0;->g:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lw9/b0;-><init>(Lw9/Q;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/b0;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/b0;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/b0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    sget-object v9, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v8, Lw9/b0;->e:I

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    iget-object v5, v8, Lw9/b0;->f:Lw9/Q;

    .line 12
    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    if-eq v0, v3, :cond_2

    .line 16
    .line 17
    if-eq v0, v2, :cond_1

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    move-object/from16 v0, p1

    .line 25
    .line 26
    goto/16 :goto_3

    .line 27
    .line 28
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    :cond_1
    iget-object v0, v8, Lw9/b0;->d:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v2, v8, Lw9/b0;->c:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, v8, Lw9/b0;->b:Ljava/lang/Long;

    .line 41
    .line 42
    iget-object v6, v8, Lw9/b0;->a:Ly9/h;

    .line 43
    .line 44
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object v10, v3

    .line 48
    move-object v3, v0

    .line 49
    move-object v0, v2

    .line 50
    move-object/from16 v2, p1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iget-object v0, v8, Lw9/b0;->c:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, v8, Lw9/b0;->b:Ljava/lang/Long;

    .line 56
    .line 57
    iget-object v6, v8, Lw9/b0;->a:Ly9/h;

    .line 58
    .line 59
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    move-object v10, v3

    .line 63
    move-object/from16 v3, p1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, v5, Lw9/Q;->k:Lx9/D;

    .line 70
    .line 71
    if-eqz v0, :cond_7

    .line 72
    .line 73
    invoke-static {}, Lw9/Q;->v0()J

    .line 74
    .line 75
    .line 76
    move-result-wide v6

    .line 77
    new-instance v10, Ljava/lang/Long;

    .line 78
    .line 79
    invoke-direct {v10, v6, v7}, Ljava/lang/Long;-><init>(J)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v5}, Lw9/Q;->E0()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    iput-object v0, v8, Lw9/b0;->a:Ly9/h;

    .line 87
    .line 88
    iput-object v10, v8, Lw9/b0;->b:Ljava/lang/Long;

    .line 89
    .line 90
    iput-object v6, v8, Lw9/b0;->c:Ljava/lang/String;

    .line 91
    .line 92
    iput v3, v8, Lw9/b0;->e:I

    .line 93
    .line 94
    invoke-virtual {v5, v8}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    if-ne v3, v9, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    move-object/from16 v17, v6

    .line 102
    .line 103
    move-object v6, v0

    .line 104
    move-object/from16 v0, v17

    .line 105
    .line 106
    :goto_0
    check-cast v3, Ljava/lang/String;

    .line 107
    .line 108
    iput-object v6, v8, Lw9/b0;->a:Ly9/h;

    .line 109
    .line 110
    iput-object v10, v8, Lw9/b0;->b:Ljava/lang/Long;

    .line 111
    .line 112
    iput-object v0, v8, Lw9/b0;->c:Ljava/lang/String;

    .line 113
    .line 114
    iput-object v3, v8, Lw9/b0;->d:Ljava/lang/String;

    .line 115
    .line 116
    iput v2, v8, Lw9/b0;->e:I

    .line 117
    .line 118
    invoke-virtual {v5, v8}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    if-ne v2, v9, :cond_5

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    :goto_1
    check-cast v2, Ljava/lang/String;

    .line 126
    .line 127
    iget-object v7, v8, Lw9/b0;->h:Ljava/util/List;

    .line 128
    .line 129
    move-object v11, v7

    .line 130
    check-cast v11, Ljava/lang/Iterable;

    .line 131
    .line 132
    const/4 v14, 0x0

    .line 133
    const/4 v15, 0x0

    .line 134
    const-string v12, ","

    .line 135
    .line 136
    const/4 v13, 0x0

    .line 137
    const/16 v16, 0x3e

    .line 138
    .line 139
    invoke-static/range {v11 .. v16}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    sget-object v11, Lw9/Q;->x:Lgk/r;

    .line 144
    .line 145
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    iget-object v5, v8, Lw9/b0;->j:Ljava/util/Map;

    .line 149
    .line 150
    invoke-static {v5}, Lw9/Q;->q0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    iput-object v4, v8, Lw9/b0;->a:Ly9/h;

    .line 155
    .line 156
    iput-object v4, v8, Lw9/b0;->b:Ljava/lang/Long;

    .line 157
    .line 158
    iput-object v4, v8, Lw9/b0;->c:Ljava/lang/String;

    .line 159
    .line 160
    iput-object v4, v8, Lw9/b0;->d:Ljava/lang/String;

    .line 161
    .line 162
    iput v1, v8, Lw9/b0;->e:I

    .line 163
    .line 164
    move-object v4, v2

    .line 165
    move-object v2, v0

    .line 166
    move-object v0, v6

    .line 167
    move-object v6, v7

    .line 168
    move-object v7, v5

    .line 169
    iget-object v5, v8, Lw9/b0;->g:Ljava/lang/String;

    .line 170
    .line 171
    move-object v1, v10

    .line 172
    invoke-interface/range {v0 .. v8}, Ly9/h;->c(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    if-ne v0, v9, :cond_6

    .line 177
    .line 178
    :goto_2
    return-object v9

    .line 179
    :cond_6
    :goto_3
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 180
    .line 181
    return-object v0

    .line 182
    :cond_7
    return-object v4
.end method
