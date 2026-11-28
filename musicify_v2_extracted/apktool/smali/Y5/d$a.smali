.class public final LY5/d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY5/d;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/h;


# direct methods
.method public constructor <init>(LQj/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY5/d$a;->a:LQj/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LY5/d$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LY5/d$a$a;

    .line 7
    .line 8
    iget v1, v0, LY5/d$a$a;->b:I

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
    iput v1, v0, LY5/d$a$a;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LY5/d$a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LY5/d$a$a;-><init>(LY5/d$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LY5/d$a$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LY5/d$a$a;->b:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_4

    .line 40
    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    check-cast p1, LU0/f;

    .line 53
    .line 54
    iget-wide p1, p1, LU0/f;->a:J

    .line 55
    .line 56
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    cmp-long v2, p1, v4

    .line 62
    .line 63
    if-nez v2, :cond_3

    .line 64
    .line 65
    sget-object p1, Lj6/g;->c:Lj6/g;

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    sget-object v2, LY5/w;->b:Lj6/d;

    .line 69
    .line 70
    invoke-static {p1, p2}, LU0/f;->d(J)F

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    float-to-double v4, v2

    .line 75
    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    .line 76
    .line 77
    cmpl-double v2, v4, v6

    .line 78
    .line 79
    if-ltz v2, :cond_6

    .line 80
    .line 81
    invoke-static {p1, p2}, LU0/f;->b(J)F

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    float-to-double v4, v2

    .line 86
    cmpl-double v2, v4, v6

    .line 87
    .line 88
    if-ltz v2, :cond_6

    .line 89
    .line 90
    new-instance v2, Lj6/g;

    .line 91
    .line 92
    invoke-static {p1, p2}, LU0/f;->d(J)F

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-nez v5, :cond_4

    .line 101
    .line 102
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_4

    .line 107
    .line 108
    invoke-static {p1, p2}, LU0/f;->d(J)F

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    new-instance v5, Lj6/a$a;

    .line 117
    .line 118
    invoke-direct {v5, v4}, Lj6/a$a;-><init>(I)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    sget-object v5, Lj6/a$b;->a:Lj6/a$b;

    .line 123
    .line 124
    :goto_1
    invoke-static {p1, p2}, LU0/f;->b(J)F

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    if-nez v6, :cond_5

    .line 133
    .line 134
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-nez v4, :cond_5

    .line 139
    .line 140
    invoke-static {p1, p2}, LU0/f;->b(J)F

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    new-instance p2, Lj6/a$a;

    .line 149
    .line 150
    invoke-direct {p2, p1}, Lj6/a$a;-><init>(I)V

    .line 151
    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_5
    sget-object p2, Lj6/a$b;->a:Lj6/a$b;

    .line 155
    .line 156
    :goto_2
    invoke-direct {v2, v5, p2}, Lj6/g;-><init>(Lj6/a;Lj6/a;)V

    .line 157
    .line 158
    .line 159
    move-object p1, v2

    .line 160
    goto :goto_3

    .line 161
    :cond_6
    const/4 p1, 0x0

    .line 162
    :goto_3
    if-eqz p1, :cond_7

    .line 163
    .line 164
    iput v3, v0, LY5/d$a$a;->b:I

    .line 165
    .line 166
    iget-object p0, p0, LY5/d$a;->a:LQj/h;

    .line 167
    .line 168
    invoke-interface {p0, p1, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    if-ne p0, v1, :cond_7

    .line 173
    .line 174
    return-object v1

    .line 175
    :cond_7
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0
.end method
