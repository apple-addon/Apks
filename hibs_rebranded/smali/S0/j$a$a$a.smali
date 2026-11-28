.class public final LS0/j$a$a$a;
.super Lmc/o;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/j$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lmc/o;",
        "Lyc/p<",
        "LRc/T;",
        "Ljc/d<",
        "-",
        "Lac/T0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lmc/f;
    c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1"
    f = "CoroutinesRoom.kt"
    i = {}
    l = {
        0x88
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Z

.field public final synthetic e:LS0/B0;

.field public final synthetic f:LWc/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/j<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic g:[Ljava/lang/String;

.field public final synthetic h:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLS0/B0;LWc/j;[Ljava/lang/String;Ljava/util/concurrent/Callable;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LS0/B0;",
            "LWc/j<",
            "TR;>;[",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Ljc/d<",
            "-",
            "LS0/j$a$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LS0/j$a$a$a;->d:Z

    .line 2
    .line 3
    iput-object p2, p0, LS0/j$a$a$a;->e:LS0/B0;

    .line 4
    .line 5
    iput-object p3, p0, LS0/j$a$a$a;->f:LWc/j;

    .line 6
    .line 7
    iput-object p4, p0, LS0/j$a$a$a;->g:[Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LS0/j$a$a$a;->h:Ljava/util/concurrent/Callable;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lmc/o;-><init>(ILjc/d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Ljc/d;)Ljc/d;
    .locals 8
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljc/d<",
            "*>;)",
            "Ljc/d<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v7, LS0/j$a$a$a;

    .line 2
    .line 3
    iget-boolean v1, p0, LS0/j$a$a$a;->d:Z

    .line 4
    .line 5
    iget-object v2, p0, LS0/j$a$a$a;->e:LS0/B0;

    .line 6
    .line 7
    iget-object v3, p0, LS0/j$a$a$a;->f:LWc/j;

    .line 8
    .line 9
    iget-object v4, p0, LS0/j$a$a$a;->g:[Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, LS0/j$a$a$a;->h:Ljava/util/concurrent/Callable;

    .line 12
    .line 13
    move-object v0, v7

    .line 14
    move-object v6, p2

    .line 15
    invoke-direct/range {v0 .. v6}, LS0/j$a$a$a;-><init>(ZLS0/B0;LWc/j;[Ljava/lang/String;Ljava/util/concurrent/Callable;Ljc/d;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, v7, LS0/j$a$a$a;->c:Ljava/lang/Object;

    .line 19
    .line 20
    return-object v7
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LRc/T;

    .line 2
    .line 3
    check-cast p2, Ljc/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LS0/j$a$a$a;->p(LRc/T;Ljc/d;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LS0/j$a$a$a;->b:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LS0/j$a$a$a;->c:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v3, p1

    .line 30
    check-cast v3, LRc/T;

    .line 31
    .line 32
    const/4 p1, -0x1

    .line 33
    const/4 v1, 0x6

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-static {p1, v4, v4, v1, v4}, LTc/o;->d(ILTc/i;Lyc/l;ILjava/lang/Object;)LTc/l;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    new-instance v7, LS0/j$a$a$a$b;

    .line 40
    .line 41
    iget-object p1, p0, LS0/j$a$a$a;->g:[Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {v7, p1, v8}, LS0/j$a$a$a$b;-><init>([Ljava/lang/String;LTc/l;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 47
    .line 48
    invoke-interface {v8, p1}, LTc/G;->q(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    invoke-interface {v3}, LRc/T;->G()Ljc/g;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    sget-object v1, LS0/P0;->d:LS0/P0$a;

    .line 56
    .line 57
    invoke-interface {p1, v1}, Ljc/g;->g(Ljc/g$c;)Ljc/g$b;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, LS0/P0;

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p1}, LS0/P0;->b()Ljc/e;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-nez p1, :cond_4

    .line 70
    .line 71
    :cond_2
    iget-boolean p1, p0, LS0/j$a$a$a;->d:Z

    .line 72
    .line 73
    if-eqz p1, :cond_3

    .line 74
    .line 75
    iget-object p1, p0, LS0/j$a$a$a;->e:LS0/B0;

    .line 76
    .line 77
    invoke-static {p1}, LS0/k;->b(LS0/B0;)LRc/N;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    goto :goto_0

    .line 82
    :cond_3
    iget-object p1, p0, LS0/j$a$a$a;->e:LS0/B0;

    .line 83
    .line 84
    invoke-static {p1}, LS0/k;->a(LS0/B0;)LRc/N;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :cond_4
    :goto_0
    const/4 v1, 0x0

    .line 89
    const/4 v5, 0x7

    .line 90
    invoke-static {v1, v4, v4, v5, v4}, LTc/o;->d(ILTc/i;Lyc/l;ILjava/lang/Object;)LTc/l;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v12, LS0/j$a$a$a$a;

    .line 95
    .line 96
    iget-object v6, p0, LS0/j$a$a$a;->e:LS0/B0;

    .line 97
    .line 98
    iget-object v9, p0, LS0/j$a$a$a;->h:Ljava/util/concurrent/Callable;

    .line 99
    .line 100
    const/4 v11, 0x0

    .line 101
    move-object v5, v12

    .line 102
    move-object v10, v1

    .line 103
    invoke-direct/range {v5 .. v11}, LS0/j$a$a$a$a;-><init>(LS0/B0;LS0/j$a$a$a$b;LTc/l;Ljava/util/concurrent/Callable;LTc/l;Ljc/d;)V

    .line 104
    .line 105
    .line 106
    const/4 v7, 0x2

    .line 107
    const/4 v8, 0x0

    .line 108
    const/4 v5, 0x0

    .line 109
    move-object v4, p1

    .line 110
    move-object v6, v12

    .line 111
    invoke-static/range {v3 .. v8}, LRc/i;->e(LRc/T;Ljc/g;LRc/V;Lyc/p;ILjava/lang/Object;)LRc/M0;

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, LS0/j$a$a$a;->f:LWc/j;

    .line 115
    .line 116
    iput v2, p0, LS0/j$a$a$a;->b:I

    .line 117
    .line 118
    invoke-static {p1, v1, p0}, LWc/k;->l0(LWc/j;LTc/F;Ljc/d;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-ne p1, v0, :cond_5

    .line 123
    .line 124
    return-object v0

    .line 125
    :cond_5
    :goto_1
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 126
    .line 127
    return-object p1
.end method

.method public final p(LRc/T;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p1    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/T;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LS0/j$a$a$a;->create(Ljava/lang/Object;Ljc/d;)Ljc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LS0/j$a$a$a;

    .line 6
    .line 7
    sget-object p2, Lac/T0;->a:Lac/T0;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LS0/j$a$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
