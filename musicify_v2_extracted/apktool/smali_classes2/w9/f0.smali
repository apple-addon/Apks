.class public final Lw9/f0;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEntity$5"
    f = "MediaApiImpl.kt"
    l = {
        0x179,
        0x17a,
        0x176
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

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/util/Map;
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
.method public constructor <init>(Lw9/Q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw9/Q;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/f0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/f0;->f:Lw9/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/f0;->g:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/f0;->h:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lw9/f0;->j:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lw9/f0;->k:Ljava/util/Map;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lw9/f0;

    .line 2
    .line 3
    iget-object v4, p0, Lw9/f0;->j:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v5, p0, Lw9/f0;->k:Ljava/util/Map;

    .line 6
    .line 7
    iget-object v1, p0, Lw9/f0;->f:Lw9/Q;

    .line 8
    .line 9
    iget-object v2, p0, Lw9/f0;->g:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lw9/f0;->h:Ljava/lang/String;

    .line 12
    .line 13
    move-object v6, p1

    .line 14
    invoke-direct/range {v0 .. v6}, Lw9/f0;-><init>(Lw9/Q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/f0;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/f0;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/f0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v10, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lw9/f0;->e:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    iget-object v5, p0, Lw9/f0;->f:Lw9/Q;

    .line 10
    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    if-eq v0, v3, :cond_2

    .line 14
    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    move-object v0, p1

    .line 23
    goto/16 :goto_3

    .line 24
    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_1
    iget-object v0, p0, Lw9/f0;->d:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p0, Lw9/f0;->c:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p0, Lw9/f0;->b:Ljava/lang/Long;

    .line 38
    .line 39
    iget-object v6, p0, Lw9/f0;->a:Ly9/h;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    move-object v8, v3

    .line 45
    move-object v3, v0

    .line 46
    move-object v0, v2

    .line 47
    move-object v2, p1

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    iget-object v0, p0, Lw9/f0;->c:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v3, p0, Lw9/f0;->b:Ljava/lang/Long;

    .line 52
    .line 53
    iget-object v6, p0, Lw9/f0;->a:Ly9/h;

    .line 54
    .line 55
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    move-object v8, v3

    .line 59
    move-object v3, p1

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, v5, Lw9/Q;->k:Lx9/D;

    .line 65
    .line 66
    if-eqz v0, :cond_7

    .line 67
    .line 68
    invoke-static {}, Lw9/Q;->v0()J

    .line 69
    .line 70
    .line 71
    move-result-wide v6

    .line 72
    new-instance v8, Ljava/lang/Long;

    .line 73
    .line 74
    invoke-direct {v8, v6, v7}, Ljava/lang/Long;-><init>(J)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5}, Lw9/Q;->E0()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    iput-object v0, p0, Lw9/f0;->a:Ly9/h;

    .line 82
    .line 83
    iput-object v8, p0, Lw9/f0;->b:Ljava/lang/Long;

    .line 84
    .line 85
    iput-object v6, p0, Lw9/f0;->c:Ljava/lang/String;

    .line 86
    .line 87
    iput v3, p0, Lw9/f0;->e:I

    .line 88
    .line 89
    invoke-virtual {v5, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    if-ne v3, v10, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    move-object v11, v6

    .line 97
    move-object v6, v0

    .line 98
    move-object v0, v11

    .line 99
    :goto_0
    check-cast v3, Ljava/lang/String;

    .line 100
    .line 101
    iput-object v6, p0, Lw9/f0;->a:Ly9/h;

    .line 102
    .line 103
    iput-object v8, p0, Lw9/f0;->b:Ljava/lang/Long;

    .line 104
    .line 105
    iput-object v0, p0, Lw9/f0;->c:Ljava/lang/String;

    .line 106
    .line 107
    iput-object v3, p0, Lw9/f0;->d:Ljava/lang/String;

    .line 108
    .line 109
    iput v2, p0, Lw9/f0;->e:I

    .line 110
    .line 111
    invoke-virtual {v5, p0}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    if-ne v2, v10, :cond_5

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_5
    :goto_1
    check-cast v2, Ljava/lang/String;

    .line 119
    .line 120
    sget-object v7, Lw9/Q;->x:Lgk/r;

    .line 121
    .line 122
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    iget-object v5, p0, Lw9/f0;->k:Ljava/util/Map;

    .line 126
    .line 127
    invoke-static {v5}, Lw9/Q;->q0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    iput-object v4, p0, Lw9/f0;->a:Ly9/h;

    .line 132
    .line 133
    iput-object v4, p0, Lw9/f0;->b:Ljava/lang/Long;

    .line 134
    .line 135
    iput-object v4, p0, Lw9/f0;->c:Ljava/lang/String;

    .line 136
    .line 137
    iput-object v4, p0, Lw9/f0;->d:Ljava/lang/String;

    .line 138
    .line 139
    iput v1, p0, Lw9/f0;->e:I

    .line 140
    .line 141
    move-object v4, v2

    .line 142
    move-object v2, v0

    .line 143
    move-object v0, v6

    .line 144
    iget-object v6, p0, Lw9/f0;->h:Ljava/lang/String;

    .line 145
    .line 146
    iget-object v7, p0, Lw9/f0;->j:Ljava/lang/String;

    .line 147
    .line 148
    move-object v1, v8

    .line 149
    move-object v8, v5

    .line 150
    iget-object v5, p0, Lw9/f0;->g:Ljava/lang/String;

    .line 151
    .line 152
    move-object v9, p0

    .line 153
    invoke-interface/range {v0 .. v9}, Ly9/h;->d(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    if-ne v0, v10, :cond_6

    .line 158
    .line 159
    :goto_2
    return-object v10

    .line 160
    :cond_6
    :goto_3
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 161
    .line 162
    return-object v0

    .line 163
    :cond_7
    return-object v4
.end method
