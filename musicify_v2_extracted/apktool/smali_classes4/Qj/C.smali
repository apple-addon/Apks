.class public final LQj/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/g;

.field public final synthetic b:Lgi/i;


# direct methods
.method public constructor <init>(LQj/g;Loi/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQj/C;->a:LQj/g;

    .line 5
    .line 6
    check-cast p2, Lgi/i;

    .line 7
    .line 8
    iput-object p2, p0, LQj/C;->b:Lgi/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/h<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, LQj/C$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LQj/C$a;

    .line 7
    .line 8
    iget v1, v0, LQj/C$a;->b:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LQj/C$a;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LQj/C$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LQj/C$a;-><init>(LQj/C;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LQj/C$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LQj/C$a;->b:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-wide p0, v0, LQj/C$a;->g:J

    .line 40
    .line 41
    iget-object v2, v0, LQj/C$a;->f:Ljava/lang/Throwable;

    .line 42
    .line 43
    iget-object v5, v0, LQj/C$a;->e:LQj/h;

    .line 44
    .line 45
    iget-object v6, v0, LQj/C$a;->d:LQj/C;

    .line 46
    .line 47
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    iget-wide p0, v0, LQj/C$a;->g:J

    .line 60
    .line 61
    iget-object v2, v0, LQj/C$a;->e:LQj/h;

    .line 62
    .line 63
    iget-object v5, v0, LQj/C$a;->d:LQj/C;

    .line 64
    .line 65
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object v6, v5

    .line 69
    move-object v5, v2

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const-wide/16 v5, 0x0

    .line 75
    .line 76
    :cond_4
    iget-object p2, p0, LQj/C;->a:LQj/g;

    .line 77
    .line 78
    iput-object p0, v0, LQj/C$a;->d:LQj/C;

    .line 79
    .line 80
    iput-object p1, v0, LQj/C$a;->e:LQj/h;

    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    iput-object v2, v0, LQj/C$a;->f:Ljava/lang/Throwable;

    .line 84
    .line 85
    iput-wide v5, v0, LQj/C$a;->g:J

    .line 86
    .line 87
    iput v4, v0, LQj/C$a;->b:I

    .line 88
    .line 89
    invoke-static {p2, p1, v0}, Lcom/apple/android/music/library3/Q0;->i(LQj/g;LQj/h;Lgi/c;)Ljava/io/Serializable;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-ne p2, v1, :cond_5

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    move-wide v9, v5

    .line 97
    move-object v6, p0

    .line 98
    move-object v5, p1

    .line 99
    move-wide p0, v9

    .line 100
    :goto_1
    move-object v2, p2

    .line 101
    check-cast v2, Ljava/lang/Throwable;

    .line 102
    .line 103
    if-eqz v2, :cond_8

    .line 104
    .line 105
    iget-object p2, v6, LQj/C;->b:Lgi/i;

    .line 106
    .line 107
    new-instance v7, Ljava/lang/Long;

    .line 108
    .line 109
    invoke-direct {v7, p0, p1}, Ljava/lang/Long;-><init>(J)V

    .line 110
    .line 111
    .line 112
    iput-object v6, v0, LQj/C$a;->d:LQj/C;

    .line 113
    .line 114
    iput-object v5, v0, LQj/C$a;->e:LQj/h;

    .line 115
    .line 116
    iput-object v2, v0, LQj/C$a;->f:Ljava/lang/Throwable;

    .line 117
    .line 118
    iput-wide p0, v0, LQj/C$a;->g:J

    .line 119
    .line 120
    iput v3, v0, LQj/C$a;->b:I

    .line 121
    .line 122
    invoke-interface {p2, v5, v2, v7, v0}, Loi/r;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    if-ne p2, v1, :cond_6

    .line 127
    .line 128
    :goto_2
    return-object v1

    .line 129
    :cond_6
    :goto_3
    check-cast p2, Ljava/lang/Boolean;

    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    if-eqz p2, :cond_7

    .line 136
    .line 137
    const-wide/16 v7, 0x1

    .line 138
    .line 139
    add-long/2addr p0, v7

    .line 140
    move p2, v4

    .line 141
    :goto_4
    move-wide v9, p0

    .line 142
    move-object p1, v5

    .line 143
    move-object p0, v6

    .line 144
    move-wide v5, v9

    .line 145
    goto :goto_5

    .line 146
    :cond_7
    throw v2

    .line 147
    :cond_8
    const/4 p2, 0x0

    .line 148
    goto :goto_4

    .line 149
    :goto_5
    if-nez p2, :cond_4

    .line 150
    .line 151
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0
.end method
