.class public final LX/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/f0;


# instance fields
.field public final a:LO/v1;

.field public final b:LX/d;


# direct methods
.method public constructor <init>(LO/v1;LX/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/Z;->a:LO/v1;

    .line 5
    .line 6
    iput-object p2, p0, LX/Z;->b:LX/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LO/i1$a;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, LX/Y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LX/Y;

    .line 7
    .line 8
    iget v1, v0, LX/Y;->c:I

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
    iput v1, v0, LX/Y;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LX/Y;

    .line 21
    .line 22
    check-cast p3, Lgi/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p3}, LX/Y;-><init>(LX/Z;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p3, v0, LX/Y;->a:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v2, v0, LX/Y;->c:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p3, LBa/W;

    .line 54
    .line 55
    invoke-direct {p3, p0, p1}, LBa/W;-><init>(LX/Z;LO/i1$a;)V

    .line 56
    .line 57
    .line 58
    iput v3, v0, LX/Y;->c:I

    .line 59
    .line 60
    iget-object v2, p0, LX/Z;->a:LO/v1;

    .line 61
    .line 62
    invoke-interface {v2, p1, p2, p3, v0}, LO/v1;->b(LO/i1$a;FLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    if-ne p3, v1, :cond_3

    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/Number;

    .line 70
    .line 71
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iget-object p0, p0, LX/Z;->b:LX/d;

    .line 76
    .line 77
    invoke-virtual {p0}, LX/U;->m()F

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    const/4 p3, 0x0

    .line 82
    cmpg-float p2, p2, p3

    .line 83
    .line 84
    if-nez p2, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    invoke-virtual {p0}, LX/U;->m()F

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    float-to-double v0, p2

    .line 96
    const-wide v2, 0x3f50624dd2f1a9fcL    # 0.001

    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    cmpg-double p2, v0, v2

    .line 102
    .line 103
    if-gez p2, :cond_6

    .line 104
    .line 105
    invoke-virtual {p0}, LX/U;->l()I

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    iget-object v0, p0, LX/U;->k:LO/D;

    .line 110
    .line 111
    invoke-virtual {v0}, LO/D;->b()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_5

    .line 116
    .line 117
    iget-object v0, p0, LX/U;->p:Lz0/C0;

    .line 118
    .line 119
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, LX/J;

    .line 124
    .line 125
    iget-object v0, v0, LX/J;->s:LNj/G;

    .line 126
    .line 127
    new-instance v1, LX/T;

    .line 128
    .line 129
    const/4 v2, 0x0

    .line 130
    invoke-direct {v1, p0, v2}, LX/T;-><init>(LX/d;Lkotlin/coroutines/Continuation;)V

    .line 131
    .line 132
    .line 133
    const/4 v3, 0x3

    .line 134
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 135
    .line 136
    .line 137
    :cond_5
    const/4 v0, 0x0

    .line 138
    invoke-virtual {p0, p3, p2, v0}, LX/U;->v(FIZ)V

    .line 139
    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_6
    :goto_2
    invoke-virtual {p0}, LX/U;->m()F

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    new-instance p2, Ljava/lang/Float;

    .line 147
    .line 148
    invoke-direct {p2, p0}, Ljava/lang/Float;-><init>(F)V

    .line 149
    .line 150
    .line 151
    :goto_3
    new-instance p0, Ljava/lang/Float;

    .line 152
    .line 153
    invoke-direct {p0, p1}, Ljava/lang/Float;-><init>(F)V

    .line 154
    .line 155
    .line 156
    return-object p0
.end method
