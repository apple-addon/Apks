.class public final LX/h$a$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX/h$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "Li1/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1"
    f = "LazyLayoutPager.kt"
    l = {
        0x11f,
        0x123
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Li1/x;

.field public b:Li1/x;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LX/d;


# direct methods
.method public constructor <init>(LX/d;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX/h$a$a;->e:LX/d;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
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
    new-instance v0, LX/h$a$a;

    .line 2
    .line 3
    iget-object p0, p0, LX/h$a$a;->e:LX/d;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LX/h$a$a;-><init>(LX/d;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LX/h$a$a;->d:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/c;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LX/h$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LX/h$a$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LX/h$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LX/h$a$a;->c:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, LX/h$a$a;->e:LX/d;

    .line 7
    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v2, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, LX/h$a$a;->b:Li1/x;

    .line 17
    .line 18
    iget-object v2, p0, LX/h$a$a;->a:Li1/x;

    .line 19
    .line 20
    iget-object v6, p0, LX/h$a$a;->d:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v6, Li1/c;

    .line 23
    .line 24
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_3

    .line 28
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    iget-object v1, p0, LX/h$a$a;->d:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Li1/c;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, LX/h$a$a;->d:Ljava/lang/Object;

    .line 48
    .line 49
    move-object v1, p1

    .line 50
    check-cast v1, Li1/c;

    .line 51
    .line 52
    sget-object p1, Li1/p;->Initial:Li1/p;

    .line 53
    .line 54
    iput-object v1, p0, LX/h$a$a;->d:Ljava/lang/Object;

    .line 55
    .line 56
    iput v2, p0, LX/h$a$a;->c:I

    .line 57
    .line 58
    invoke-static {v1, v5, p1, p0}, LO/n1;->b(Li1/c;ZLi1/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v0, :cond_3

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    :goto_0
    check-cast p1, Li1/x;

    .line 66
    .line 67
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    new-instance v2, LU0/c;

    .line 71
    .line 72
    const-wide/16 v6, 0x0

    .line 73
    .line 74
    invoke-direct {v2, v6, v7}, LU0/c;-><init>(J)V

    .line 75
    .line 76
    .line 77
    iget-object v6, v3, LX/U;->c:Lz0/C0;

    .line 78
    .line 79
    invoke-virtual {v6, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    move-object v6, v1

    .line 84
    move-object v1, v2

    .line 85
    move-object v2, p1

    .line 86
    :goto_1
    if-nez v1, :cond_7

    .line 87
    .line 88
    sget-object p1, Li1/p;->Initial:Li1/p;

    .line 89
    .line 90
    iput-object v6, p0, LX/h$a$a;->d:Ljava/lang/Object;

    .line 91
    .line 92
    iput-object v2, p0, LX/h$a$a;->a:Li1/x;

    .line 93
    .line 94
    iput-object v1, p0, LX/h$a$a;->b:Li1/x;

    .line 95
    .line 96
    iput v4, p0, LX/h$a$a;->c:I

    .line 97
    .line 98
    invoke-interface {v6, p1, p0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    if-ne p1, v0, :cond_4

    .line 103
    .line 104
    :goto_2
    return-object v0

    .line 105
    :cond_4
    :goto_3
    check-cast p1, Li1/o;

    .line 106
    .line 107
    iget-object v7, p1, Li1/o;->a:Ljava/lang/Object;

    .line 108
    .line 109
    move-object v8, v7

    .line 110
    check-cast v8, Ljava/util/Collection;

    .line 111
    .line 112
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    move v9, v5

    .line 117
    :goto_4
    if-ge v9, v8, :cond_6

    .line 118
    .line 119
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v10

    .line 123
    check-cast v10, Li1/x;

    .line 124
    .line 125
    invoke-static {v10}, LOc/c;->f(Li1/x;)Z

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    if-nez v10, :cond_5

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_6
    iget-object p1, p1, Li1/o;->a:Ljava/lang/Object;

    .line 136
    .line 137
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    move-object v1, p1

    .line 142
    check-cast v1, Li1/x;

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_7
    iget-wide p0, v2, Li1/x;->c:J

    .line 146
    .line 147
    iget-wide v0, v1, Li1/x;->c:J

    .line 148
    .line 149
    invoke-static {v0, v1, p0, p1}, LU0/c;->e(JJ)J

    .line 150
    .line 151
    .line 152
    move-result-wide p0

    .line 153
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    new-instance v0, LU0/c;

    .line 157
    .line 158
    invoke-direct {v0, p0, p1}, LU0/c;-><init>(J)V

    .line 159
    .line 160
    .line 161
    iget-object p0, v3, LX/U;->c:Lz0/C0;

    .line 162
    .line 163
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0
.end method
