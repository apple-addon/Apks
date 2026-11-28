.class public final LKc/u$t;
.super Lmc/k;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LKc/u;->w2(LKc/m;Ljava/lang/Object;Lyc/p;)LKc/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lmc/k;",
        "Lyc/p<",
        "LKc/o<",
        "-TR;>;",
        "Ljc/d<",
        "-",
        "Lac/T0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lmc/f;
    c = "kotlin.sequences.SequencesKt___SequencesKt$runningFold$1"
    f = "_Sequences.kt"
    i = {
        0x0,
        0x1,
        0x1
    }
    l = {
        0x8f2,
        0x8f6
    }
    m = "invokeSuspend"
    n = {
        "$this$sequence",
        "$this$sequence",
        "accumulator"
    }
    s = {
        "L$0",
        "L$0",
        "L$1"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation
.end field

.field public final synthetic f:LKc/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/m<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic g:Lyc/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/p<",
            "TR;TT;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;LKc/m;Lyc/p;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;",
            "LKc/m<",
            "+TT;>;",
            "Lyc/p<",
            "-TR;-TT;+TR;>;",
            "Ljc/d<",
            "-",
            "LKc/u$t;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LKc/u$t;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LKc/u$t;->f:LKc/m;

    .line 4
    .line 5
    iput-object p3, p0, LKc/u$t;->g:Lyc/p;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lmc/k;-><init>(ILjc/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Ljc/d;)Ljc/d;
    .locals 4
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
    new-instance v0, LKc/u$t;

    .line 2
    .line 3
    iget-object v1, p0, LKc/u$t;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LKc/u$t;->f:LKc/m;

    .line 6
    .line 7
    iget-object v3, p0, LKc/u$t;->g:Lyc/p;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, LKc/u$t;-><init>(Ljava/lang/Object;LKc/m;Lyc/p;Ljc/d;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LKc/u$t;->d:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(LKc/o;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p1    # LKc/o;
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
            "LKc/o<",
            "-TR;>;",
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
    invoke-virtual {p0, p1, p2}, LKc/u$t;->create(Ljava/lang/Object;Ljc/d;)Ljc/d;

    move-result-object p1

    check-cast p1, LKc/u$t;

    sget-object p2, Lac/T0;->a:Lac/T0;

    invoke-virtual {p1, p2}, LKc/u$t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LKc/o;

    check-cast p2, Ljc/d;

    invoke-virtual {p0, p1, p2}, LKc/u$t;->invoke(LKc/o;Ljc/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6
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
    iget v1, p0, LKc/u$t;->c:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v3, :cond_2

    .line 12
    .line 13
    if-ne v1, v2, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, LKc/u$t;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Ljava/util/Iterator;

    .line 18
    .line 19
    iget-object v3, p0, LKc/u$t;->a:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v4, p0, LKc/u$t;->d:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v4, LKc/o;

    .line 24
    .line 25
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    move-object p1, v3

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    .line 34
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_2
    iget-object v1, p0, LKc/u$t;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, LKc/o;

    .line 41
    .line 42
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LKc/u$t;->d:Ljava/lang/Object;

    .line 50
    .line 51
    move-object v1, p1

    .line 52
    check-cast v1, LKc/o;

    .line 53
    .line 54
    iget-object p1, p0, LKc/u$t;->e:Ljava/lang/Object;

    .line 55
    .line 56
    iput-object v1, p0, LKc/u$t;->d:Ljava/lang/Object;

    .line 57
    .line 58
    iput v3, p0, LKc/u$t;->c:I

    .line 59
    .line 60
    invoke-virtual {v1, p1, p0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v0, :cond_4

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_4
    :goto_0
    iget-object p1, p0, LKc/u$t;->e:Ljava/lang/Object;

    .line 68
    .line 69
    iget-object v3, p0, LKc/u$t;->f:LKc/m;

    .line 70
    .line 71
    invoke-interface {v3}, LKc/m;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    move-object v4, v1

    .line 76
    move-object v1, v3

    .line 77
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_5

    .line 82
    .line 83
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    iget-object v5, p0, LKc/u$t;->g:Lyc/p;

    .line 88
    .line 89
    invoke-interface {v5, p1, v3}, Lyc/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    iput-object v4, p0, LKc/u$t;->d:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object v3, p0, LKc/u$t;->a:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object v1, p0, LKc/u$t;->b:Ljava/lang/Object;

    .line 98
    .line 99
    iput v2, p0, LKc/u$t;->c:I

    .line 100
    .line 101
    invoke-virtual {v4, v3, p0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-ne p1, v0, :cond_0

    .line 106
    .line 107
    return-object v0

    .line 108
    :cond_5
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 109
    .line 110
    return-object p1
.end method
