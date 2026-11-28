.class public final LO/n1$c$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO/n1$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1"
    f = "TapGestureDetector.kt"
    l = {
        0xfb,
        0x101
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LNj/J0;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LNj/G;

.field public final synthetic e:Lgi/i;

.field public final synthetic f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:LO/H0;


# direct methods
.method public constructor <init>(LNj/G;Loi/q;Loi/l;LO/H0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Loi/q<",
            "-",
            "LO/E0;",
            "-",
            "LU0/c;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/l<",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "LO/H0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/n1$c$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/n1$c$a;->d:LNj/G;

    .line 2
    .line 3
    check-cast p2, Lgi/i;

    .line 4
    .line 5
    iput-object p2, p0, LO/n1$c$a;->e:Lgi/i;

    .line 6
    .line 7
    iput-object p3, p0, LO/n1$c$a;->f:Loi/l;

    .line 8
    .line 9
    iput-object p4, p0, LO/n1$c$a;->g:LO/H0;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p5}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LO/n1$c$a;

    .line 2
    .line 3
    iget-object v3, p0, LO/n1$c$a;->f:Loi/l;

    .line 4
    .line 5
    iget-object v4, p0, LO/n1$c$a;->g:LO/H0;

    .line 6
    .line 7
    iget-object v2, p0, LO/n1$c$a;->e:Lgi/i;

    .line 8
    .line 9
    iget-object v1, p0, LO/n1$c$a;->d:LNj/G;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LO/n1$c$a;-><init>(LNj/G;Loi/q;Loi/l;LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LO/n1$c$a;->c:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LO/n1$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/n1$c$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/n1$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/n1$c$a;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LO/n1$c$a;->g:LO/H0;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    iget-object v5, p0, LO/n1$c$a;->d:LNj/G;

    .line 10
    .line 11
    const/4 v6, 0x2

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-eq v1, v3, :cond_1

    .line 15
    .line 16
    if-ne v1, v6, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, LO/n1$c$a;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LNj/r0;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    iget-object v1, p0, LO/n1$c$a;->a:LNj/J0;

    .line 35
    .line 36
    iget-object v3, p0, LO/n1$c$a;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v3, Li1/c;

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
    iget-object p1, p0, LO/n1$c$a;->c:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Li1/c;

    .line 50
    .line 51
    sget-object v1, LO/n1;->a:LO/n1$a;

    .line 52
    .line 53
    sget-object v1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 54
    .line 55
    new-instance v7, LO/n1$c$a$d;

    .line 56
    .line 57
    invoke-direct {v7, v2, v4}, LO/n1$c$a$d;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v5, v4, v1, v7, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iput-object p1, p0, LO/n1$c$a;->c:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object v1, p0, LO/n1$c$a;->a:LNj/J0;

    .line 67
    .line 68
    iput v3, p0, LO/n1$c$a;->b:I

    .line 69
    .line 70
    const/4 v3, 0x3

    .line 71
    invoke-static {p1, v4, p0, v3}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    if-ne v3, v0, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    move-object v9, v3

    .line 79
    move-object v3, p1

    .line 80
    move-object p1, v9

    .line 81
    :goto_0
    check-cast p1, Li1/x;

    .line 82
    .line 83
    invoke-virtual {p1}, Li1/x;->a()V

    .line 84
    .line 85
    .line 86
    sget-object v7, LO/n1;->a:LO/n1$a;

    .line 87
    .line 88
    iget-object v8, p0, LO/n1$c$a;->e:Lgi/i;

    .line 89
    .line 90
    if-eq v8, v7, :cond_4

    .line 91
    .line 92
    new-instance v7, LO/n1$c$a$a;

    .line 93
    .line 94
    invoke-direct {v7, v8, v2, p1, v4}, LO/n1$c$a$a;-><init>(Loi/q;LO/H0;Li1/x;Lkotlin/coroutines/Continuation;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v5, v1, v7}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 98
    .line 99
    .line 100
    :cond_4
    iput-object v1, p0, LO/n1$c$a;->c:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object v4, p0, LO/n1$c$a;->a:LNj/J0;

    .line 103
    .line 104
    iput v6, p0, LO/n1$c$a;->b:I

    .line 105
    .line 106
    sget-object p1, Li1/p;->Main:Li1/p;

    .line 107
    .line 108
    invoke-static {v3, p1, p0}, LO/n1;->i(Li1/c;Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-ne p1, v0, :cond_5

    .line 113
    .line 114
    :goto_1
    return-object v0

    .line 115
    :cond_5
    move-object v0, v1

    .line 116
    :goto_2
    check-cast p1, Li1/x;

    .line 117
    .line 118
    if-nez p1, :cond_6

    .line 119
    .line 120
    new-instance p0, LO/n1$c$a$b;

    .line 121
    .line 122
    invoke-direct {p0, v2, v4}, LO/n1$c$a$b;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v5, v0, p0}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    invoke-virtual {p1}, Li1/x;->a()V

    .line 130
    .line 131
    .line 132
    new-instance v1, LO/n1$c$a$c;

    .line 133
    .line 134
    invoke-direct {v1, v2, v4}, LO/n1$c$a$c;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v5, v0, v1}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 138
    .line 139
    .line 140
    iget-object p0, p0, LO/n1$c$a;->f:Loi/l;

    .line 141
    .line 142
    new-instance v0, LU0/c;

    .line 143
    .line 144
    iget-wide v1, p1, Li1/x;->c:J

    .line 145
    .line 146
    invoke-direct {v0, v1, v2}, LU0/c;-><init>(J)V

    .line 147
    .line 148
    .line 149
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    .line 154
    return-object p0
.end method
