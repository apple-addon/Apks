.class public final LY5/i$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY5/i;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    iput-object p1, p0, LY5/i$a;->a:LQj/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p2, LY5/i$a$a;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    move-object v1, p2

    .line 7
    check-cast v1, LY5/i$a$a;

    .line 8
    .line 9
    iget v2, v1, LY5/i$a$a;->b:I

    .line 10
    .line 11
    const/high16 v3, -0x80000000

    .line 12
    .line 13
    and-int v4, v2, v3

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    sub-int/2addr v2, v3

    .line 18
    iput v2, v1, LY5/i$a$a;->b:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v1, LY5/i$a$a;

    .line 22
    .line 23
    invoke-direct {v1, p0, p2}, LY5/i$a$a;-><init>(LY5/i$a;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p2, v1, LY5/i$a$a;->a:Ljava/lang/Object;

    .line 27
    .line 28
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 29
    .line 30
    iget v3, v1, LY5/i$a$a;->b:I

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    if-ne v3, v0, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_5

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
    check-cast p1, LO1/a;

    .line 53
    .line 54
    iget-wide p1, p1, LO1/a;->a:J

    .line 55
    .line 56
    sget-object v3, LY5/w;->b:Lj6/d;

    .line 57
    .line 58
    const-wide/16 v3, 0x3

    .line 59
    .line 60
    and-long/2addr v3, p1

    .line 61
    long-to-int v3, v3

    .line 62
    and-int/lit8 v4, v3, 0x1

    .line 63
    .line 64
    shl-int/2addr v4, v0

    .line 65
    and-int/lit8 v3, v3, 0x2

    .line 66
    .line 67
    shr-int/2addr v3, v0

    .line 68
    mul-int/lit8 v3, v3, 0x3

    .line 69
    .line 70
    add-int/2addr v3, v4

    .line 71
    const/16 v4, 0x21

    .line 72
    .line 73
    shr-long v4, p1, v4

    .line 74
    .line 75
    long-to-int v4, v4

    .line 76
    add-int/lit8 v5, v3, 0xd

    .line 77
    .line 78
    shl-int v5, v0, v5

    .line 79
    .line 80
    sub-int/2addr v5, v0

    .line 81
    and-int/2addr v4, v5

    .line 82
    sub-int/2addr v4, v0

    .line 83
    add-int/lit8 v5, v3, 0x2e

    .line 84
    .line 85
    shr-long v5, p1, v5

    .line 86
    .line 87
    long-to-int v5, v5

    .line 88
    rsub-int/lit8 v3, v3, 0x12

    .line 89
    .line 90
    shl-int v3, v0, v3

    .line 91
    .line 92
    sub-int/2addr v3, v0

    .line 93
    and-int/2addr v3, v5

    .line 94
    sub-int/2addr v3, v0

    .line 95
    const/4 v5, 0x0

    .line 96
    if-nez v4, :cond_3

    .line 97
    .line 98
    move v4, v0

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    move v4, v5

    .line 101
    :goto_1
    if-nez v3, :cond_4

    .line 102
    .line 103
    move v5, v0

    .line 104
    :cond_4
    or-int v3, v4, v5

    .line 105
    .line 106
    if-eqz v3, :cond_5

    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    goto :goto_4

    .line 110
    :cond_5
    invoke-static {p1, p2}, LO1/a;->d(J)Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_6

    .line 115
    .line 116
    invoke-static {p1, p2}, LO1/a;->h(J)I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    new-instance v4, Lj6/a$a;

    .line 121
    .line 122
    invoke-direct {v4, v3}, Lj6/a$a;-><init>(I)V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    sget-object v4, Lj6/a$b;->a:Lj6/a$b;

    .line 127
    .line 128
    :goto_2
    invoke-static {p1, p2}, LO1/a;->c(J)Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_7

    .line 133
    .line 134
    invoke-static {p1, p2}, LO1/a;->g(J)I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    new-instance p2, Lj6/a$a;

    .line 139
    .line 140
    invoke-direct {p2, p1}, Lj6/a$a;-><init>(I)V

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_7
    sget-object p2, Lj6/a$b;->a:Lj6/a$b;

    .line 145
    .line 146
    :goto_3
    new-instance p1, Lj6/g;

    .line 147
    .line 148
    invoke-direct {p1, v4, p2}, Lj6/g;-><init>(Lj6/a;Lj6/a;)V

    .line 149
    .line 150
    .line 151
    :goto_4
    if-eqz p1, :cond_8

    .line 152
    .line 153
    iput v0, v1, LY5/i$a$a;->b:I

    .line 154
    .line 155
    iget-object p0, p0, LY5/i$a;->a:LQj/h;

    .line 156
    .line 157
    invoke-interface {p0, p1, v1}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    if-ne p0, v2, :cond_8

    .line 162
    .line 163
    return-object v2

    .line 164
    :cond_8
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0
.end method
