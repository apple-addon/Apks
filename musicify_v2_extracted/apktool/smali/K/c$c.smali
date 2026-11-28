.class public final synthetic LK/c$c;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK/c;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1019
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Ljava/lang/Boolean;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    move-object/from16 v1, p0

    .line 10
    .line 11
    iget-object v1, v1, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, LK/c;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, LK/c;->B2()V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget-object v0, v1, LK/c;->Q:LQ/k;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    iget-object v3, v1, LK/c;->f0:LF/E;

    .line 25
    .line 26
    if-eqz v0, :cond_5

    .line 27
    .line 28
    iget-object v0, v3, LF/q;->c:[Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v4, v3, LF/q;->a:[J

    .line 31
    .line 32
    array-length v5, v4

    .line 33
    add-int/lit8 v5, v5, -0x2

    .line 34
    .line 35
    const/4 v6, 0x3

    .line 36
    if-ltz v5, :cond_4

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    :goto_0
    aget-wide v9, v4, v8

    .line 40
    .line 41
    not-long v11, v9

    .line 42
    const/4 v13, 0x7

    .line 43
    shl-long/2addr v11, v13

    .line 44
    and-long/2addr v11, v9

    .line 45
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    and-long/2addr v11, v13

    .line 51
    cmp-long v11, v11, v13

    .line 52
    .line 53
    if-eqz v11, :cond_3

    .line 54
    .line 55
    sub-int v11, v8, v5

    .line 56
    .line 57
    not-int v11, v11

    .line 58
    ushr-int/lit8 v11, v11, 0x1f

    .line 59
    .line 60
    const/16 v12, 0x8

    .line 61
    .line 62
    rsub-int/lit8 v11, v11, 0x8

    .line 63
    .line 64
    const/4 v13, 0x0

    .line 65
    :goto_1
    if-ge v13, v11, :cond_2

    .line 66
    .line 67
    const-wide/16 v14, 0xff

    .line 68
    .line 69
    and-long/2addr v14, v9

    .line 70
    const-wide/16 v16, 0x80

    .line 71
    .line 72
    cmp-long v14, v14, v16

    .line 73
    .line 74
    if-gez v14, :cond_1

    .line 75
    .line 76
    shl-int/lit8 v14, v8, 0x3

    .line 77
    .line 78
    add-int/2addr v14, v13

    .line 79
    aget-object v14, v0, v14

    .line 80
    .line 81
    check-cast v14, LQ/m$b;

    .line 82
    .line 83
    invoke-virtual {v1}, LO0/i$c;->f2()LNj/G;

    .line 84
    .line 85
    .line 86
    move-result-object v15

    .line 87
    new-instance v7, LK/g;

    .line 88
    .line 89
    invoke-direct {v7, v1, v14, v2}, LK/g;-><init>(LK/c;LQ/m$b;Lkotlin/coroutines/Continuation;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v15, v2, v2, v7, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 93
    .line 94
    .line 95
    :cond_1
    shr-long/2addr v9, v12

    .line 96
    add-int/lit8 v13, v13, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    if-ne v11, v12, :cond_4

    .line 100
    .line 101
    :cond_3
    if-eq v8, v5, :cond_4

    .line 102
    .line 103
    add-int/lit8 v8, v8, 0x1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    iget-object v0, v1, LK/c;->h0:LQ/m$b;

    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    invoke-virtual {v1}, LO0/i$c;->f2()LNj/G;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    new-instance v5, LK/h;

    .line 115
    .line 116
    invoke-direct {v5, v1, v0, v2}, LK/h;-><init>(LK/c;LQ/m$b;Lkotlin/coroutines/Continuation;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v4, v2, v2, v5, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 120
    .line 121
    .line 122
    :cond_5
    invoke-virtual {v3}, LF/E;->c()V

    .line 123
    .line 124
    .line 125
    iput-object v2, v1, LK/c;->h0:LQ/m$b;

    .line 126
    .line 127
    invoke-virtual {v1}, LK/c;->C2()V

    .line 128
    .line 129
    .line 130
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object v0
.end method
