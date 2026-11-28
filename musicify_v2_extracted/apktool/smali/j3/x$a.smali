.class public final Lj3/x$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj3/x;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj3/x$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lz0/U0$d;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.glance.session.SessionWorkerKt$runSession$4$1"
    f = "SessionWorker.kt"
    l = {
        0xe0,
        0xe7
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lj3/j;

.field public final synthetic d:Lz0/U0;

.field public final synthetic e:Lkotlin/jvm/internal/E;

.field public final synthetic f:LQj/y0;

.field public final synthetic g:Landroid/content/Context;

.field public final synthetic h:LX2/p;

.field public final synthetic j:Lj3/G;

.field public final synthetic k:Lj3/F;

.field public final synthetic l:LNj/G;


# direct methods
.method public constructor <init>(Lj3/j;Lz0/U0;Lkotlin/jvm/internal/E;LQj/y0;Landroid/content/Context;LX2/p;Lj3/G;Lj3/F;LNj/G;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj3/x$a;->c:Lj3/j;

    .line 2
    .line 3
    iput-object p2, p0, Lj3/x$a;->d:Lz0/U0;

    .line 4
    .line 5
    iput-object p3, p0, Lj3/x$a;->e:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    iput-object p4, p0, Lj3/x$a;->f:LQj/y0;

    .line 8
    .line 9
    iput-object p5, p0, Lj3/x$a;->g:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p6, p0, Lj3/x$a;->h:LX2/p;

    .line 12
    .line 13
    iput-object p7, p0, Lj3/x$a;->j:Lj3/G;

    .line 14
    .line 15
    iput-object p8, p0, Lj3/x$a;->k:Lj3/F;

    .line 16
    .line 17
    iput-object p9, p0, Lj3/x$a;->l:LNj/G;

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1, p10}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 11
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
    new-instance v0, Lj3/x$a;

    .line 2
    .line 3
    iget-object v2, p0, Lj3/x$a;->d:Lz0/U0;

    .line 4
    .line 5
    iget-object v3, p0, Lj3/x$a;->e:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    iget-object v4, p0, Lj3/x$a;->f:LQj/y0;

    .line 8
    .line 9
    iget-object v6, p0, Lj3/x$a;->h:LX2/p;

    .line 10
    .line 11
    iget-object v7, p0, Lj3/x$a;->j:Lj3/G;

    .line 12
    .line 13
    iget-object v1, p0, Lj3/x$a;->c:Lj3/j;

    .line 14
    .line 15
    iget-object v5, p0, Lj3/x$a;->g:Landroid/content/Context;

    .line 16
    .line 17
    iget-object v8, p0, Lj3/x$a;->k:Lj3/F;

    .line 18
    .line 19
    iget-object v9, p0, Lj3/x$a;->l:LNj/G;

    .line 20
    .line 21
    move-object v10, p2

    .line 22
    invoke-direct/range {v0 .. v10}, Lj3/x$a;-><init>(Lj3/j;Lz0/U0;Lkotlin/jvm/internal/E;LQj/y0;Landroid/content/Context;LX2/p;Lj3/G;Lj3/F;LNj/G;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, v0, Lj3/x$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/U0$d;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lj3/x$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj3/x$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj3/x$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lj3/x$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lj3/x$a;->e:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    iget-object v3, p0, Lj3/x$a;->d:Lz0/U0;

    .line 8
    .line 9
    iget-object v4, p0, Lj3/x$a;->f:LQj/y0;

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    const/4 v6, 0x1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    if-eq v1, v6, :cond_1

    .line 16
    .line 17
    if-ne v1, v5, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lj3/x$a;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, Lz0/U0$d;

    .line 42
    .line 43
    sget-object v1, Lj3/x$a$a;->a:[I

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    aget p1, v1, p1

    .line 50
    .line 51
    if-eq p1, v6, :cond_4

    .line 52
    .line 53
    if-eq p1, v5, :cond_3

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    const/4 p1, 0x0

    .line 57
    iget-object p0, p0, Lj3/x$a;->l:LNj/G;

    .line 58
    .line 59
    invoke-static {p0, p1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 60
    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    iget-wide v7, v3, Lz0/U0;->a:J

    .line 64
    .line 65
    iget-wide v9, v2, Lkotlin/jvm/internal/E;->a:J

    .line 66
    .line 67
    cmp-long p1, v7, v9

    .line 68
    .line 69
    if-gtz p1, :cond_5

    .line 70
    .line 71
    invoke-virtual {v4}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Ljava/lang/Boolean;

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_8

    .line 82
    .line 83
    :cond_5
    iget-object p1, p0, Lj3/x$a;->h:LX2/p;

    .line 84
    .line 85
    invoke-interface {p1}, LX2/k;->b()LX2/k;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, LX2/p;

    .line 90
    .line 91
    iput v6, p0, Lj3/x$a;->a:I

    .line 92
    .line 93
    iget-object v1, p0, Lj3/x$a;->c:Lj3/j;

    .line 94
    .line 95
    iget-object v6, p0, Lj3/x$a;->g:Landroid/content/Context;

    .line 96
    .line 97
    invoke-virtual {v1, v6, p1, p0}, Lj3/j;->d(Landroid/content/Context;LX2/p;Lj3/x$a;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-ne p1, v0, :cond_6

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_6
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-virtual {v4}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_8

    .line 121
    .line 122
    if-eqz p1, :cond_8

    .line 123
    .line 124
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 125
    .line 126
    iput v5, p0, Lj3/x$a;->a:I

    .line 127
    .line 128
    invoke-virtual {v4, p1}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    if-ne p1, v0, :cond_7

    .line 134
    .line 135
    :goto_1
    return-object v0

    .line 136
    :cond_7
    :goto_2
    iget-object p1, p0, Lj3/x$a;->k:Lj3/F;

    .line 137
    .line 138
    iget-wide v0, p1, Lj3/F;->a:J

    .line 139
    .line 140
    iget-object p0, p0, Lj3/x$a;->j:Lj3/G;

    .line 141
    .line 142
    invoke-interface {p0, v0, v1}, Lj3/G;->n(J)V

    .line 143
    .line 144
    .line 145
    :cond_8
    iget-wide p0, v3, Lz0/U0;->a:J

    .line 146
    .line 147
    iput-wide p0, v2, Lkotlin/jvm/internal/E;->a:J

    .line 148
    .line 149
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0
.end method
