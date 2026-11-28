.class public final LKc/u$B;
.super Lmc/k;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LKc/u;->o3(LKc/m;Lyc/p;)LKc/m;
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
    c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2"
    f = "_Sequences.kt"
    i = {
        0x0,
        0x0,
        0x0
    }
    l = {
        0xb27
    }
    m = "invokeSuspend"
    n = {
        "$this$result",
        "iterator",
        "next"
    }
    s = {
        "L$0",
        "L$1",
        "L$2"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LKc/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/m<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic f:Lyc/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/p<",
            "TT;TT;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKc/m;Lyc/p;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/m<",
            "+TT;>;",
            "Lyc/p<",
            "-TT;-TT;+TR;>;",
            "Ljc/d<",
            "-",
            "LKc/u$B;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LKc/u$B;->e:LKc/m;

    .line 2
    .line 3
    iput-object p2, p0, LKc/u$B;->f:Lyc/p;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lmc/k;-><init>(ILjc/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Ljc/d;)Ljc/d;
    .locals 3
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
    new-instance v0, LKc/u$B;

    .line 2
    .line 3
    iget-object v1, p0, LKc/u$B;->e:LKc/m;

    .line 4
    .line 5
    iget-object v2, p0, LKc/u$B;->f:Lyc/p;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LKc/u$B;-><init>(LKc/m;Lyc/p;Ljc/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LKc/u$B;->d:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LKc/u$B;->create(Ljava/lang/Object;Ljc/d;)Ljc/d;

    move-result-object p1

    check-cast p1, LKc/u$B;

    sget-object p2, Lac/T0;->a:Lac/T0;

    invoke-virtual {p1, p2}, LKc/u$B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LKc/o;

    check-cast p2, Ljc/d;

    invoke-virtual {p0, p1, p2}, LKc/u$B;->invoke(LKc/o;Ljc/d;)Ljava/lang/Object;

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
    iget v1, p0, LKc/u$B;->c:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-ne v1, v2, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, LKc/u$B;->b:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v3, p0, LKc/u$B;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Ljava/util/Iterator;

    .line 17
    .line 18
    iget-object v4, p0, LKc/u$B;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, LKc/o;

    .line 21
    .line 22
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    move-object p1, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_2
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LKc/u$B;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LKc/o;

    .line 41
    .line 42
    iget-object v1, p0, LKc/u$B;->e:LKc/m;

    .line 43
    .line 44
    invoke-interface {v1}, LKc/m;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_3

    .line 53
    .line 54
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    move-object v4, p1

    .line 62
    move-object p1, v3

    .line 63
    move-object v3, v1

    .line 64
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget-object v5, p0, LKc/u$B;->f:Lyc/p;

    .line 75
    .line 76
    invoke-interface {v5, p1, v1}, Lyc/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object v4, p0, LKc/u$B;->d:Ljava/lang/Object;

    .line 81
    .line 82
    iput-object v3, p0, LKc/u$B;->a:Ljava/lang/Object;

    .line 83
    .line 84
    iput-object v1, p0, LKc/u$B;->b:Ljava/lang/Object;

    .line 85
    .line 86
    iput v2, p0, LKc/u$B;->c:I

    .line 87
    .line 88
    invoke-virtual {v4, p1, p0}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-ne p1, v0, :cond_0

    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_4
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 96
    .line 97
    return-object p1
.end method
