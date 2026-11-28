.class public final Lw9/T;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEditorialEntities$2"
    f = "MediaApiImpl.kt"
    l = {
        0x1ce,
        0x1cf,
        0x1cb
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

.field public final synthetic g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Ljava/util/Map;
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
.method public constructor <init>(Lw9/Q;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw9/Q;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/T;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/T;->f:Lw9/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/T;->g:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/T;->h:Ljava/util/Map;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lw9/T;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/T;->g:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lw9/T;->h:Ljava/util/Map;

    .line 6
    .line 7
    iget-object p0, p0, Lw9/T;->f:Lw9/Q;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p1}, Lw9/T;-><init>(Lw9/Q;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/T;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/T;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/T;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lw9/T;->e:I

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
    iget-object v5, p0, Lw9/T;->f:Lw9/Q;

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
    iget-object v0, p0, Lw9/T;->d:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p0, Lw9/T;->c:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p0, Lw9/T;->b:Ljava/lang/Long;

    .line 38
    .line 39
    iget-object v6, p0, Lw9/T;->a:Ly9/h;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    move-object v9, v6

    .line 45
    move-object v6, v3

    .line 46
    move-object v3, v0

    .line 47
    move-object v0, v2

    .line 48
    move-object v2, p1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    iget-object v0, p0, Lw9/T;->c:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v3, p0, Lw9/T;->b:Ljava/lang/Long;

    .line 53
    .line 54
    iget-object v6, p0, Lw9/T;->a:Ly9/h;

    .line 55
    .line 56
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    move-object v9, v6

    .line 60
    move-object v6, v3

    .line 61
    move-object v3, p1

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, v5, Lw9/Q;->k:Lx9/D;

    .line 67
    .line 68
    if-eqz v0, :cond_7

    .line 69
    .line 70
    invoke-static {}, Lw9/Q;->v0()J

    .line 71
    .line 72
    .line 73
    move-result-wide v9

    .line 74
    new-instance v6, Ljava/lang/Long;

    .line 75
    .line 76
    invoke-direct {v6, v9, v10}, Ljava/lang/Long;-><init>(J)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v5}, Lw9/Q;->E0()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v9

    .line 83
    iput-object v0, p0, Lw9/T;->a:Ly9/h;

    .line 84
    .line 85
    iput-object v6, p0, Lw9/T;->b:Ljava/lang/Long;

    .line 86
    .line 87
    iput-object v9, p0, Lw9/T;->c:Ljava/lang/String;

    .line 88
    .line 89
    iput v3, p0, Lw9/T;->e:I

    .line 90
    .line 91
    invoke-virtual {v5, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    if-ne v3, v8, :cond_4

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    move-object v11, v9

    .line 99
    move-object v9, v0

    .line 100
    move-object v0, v11

    .line 101
    :goto_0
    check-cast v3, Ljava/lang/String;

    .line 102
    .line 103
    iput-object v9, p0, Lw9/T;->a:Ly9/h;

    .line 104
    .line 105
    iput-object v6, p0, Lw9/T;->b:Ljava/lang/Long;

    .line 106
    .line 107
    iput-object v0, p0, Lw9/T;->c:Ljava/lang/String;

    .line 108
    .line 109
    iput-object v3, p0, Lw9/T;->d:Ljava/lang/String;

    .line 110
    .line 111
    iput v2, p0, Lw9/T;->e:I

    .line 112
    .line 113
    invoke-virtual {v5, p0}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    if-ne v2, v8, :cond_5

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_5
    :goto_1
    check-cast v2, Ljava/lang/String;

    .line 121
    .line 122
    sget-object v10, Lw9/Q;->x:Lgk/r;

    .line 123
    .line 124
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    iget-object v5, p0, Lw9/T;->h:Ljava/util/Map;

    .line 128
    .line 129
    invoke-static {v5}, Lw9/Q;->q0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    iput-object v4, p0, Lw9/T;->a:Ly9/h;

    .line 134
    .line 135
    iput-object v4, p0, Lw9/T;->b:Ljava/lang/Long;

    .line 136
    .line 137
    iput-object v4, p0, Lw9/T;->c:Ljava/lang/String;

    .line 138
    .line 139
    iput-object v4, p0, Lw9/T;->d:Ljava/lang/String;

    .line 140
    .line 141
    iput v1, p0, Lw9/T;->e:I

    .line 142
    .line 143
    move-object v1, v6

    .line 144
    move-object v6, v5

    .line 145
    iget-object v5, p0, Lw9/T;->g:Ljava/util/List;

    .line 146
    .line 147
    move-object v7, p0

    .line 148
    move-object v4, v2

    .line 149
    move-object v2, v0

    .line 150
    move-object v0, v9

    .line 151
    invoke-interface/range {v0 .. v7}, Ly9/h;->a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-ne v0, v8, :cond_6

    .line 156
    .line 157
    :goto_2
    return-object v8

    .line 158
    :cond_6
    :goto_3
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 159
    .line 160
    return-object v0

    .line 161
    :cond_7
    return-object v4
.end method
