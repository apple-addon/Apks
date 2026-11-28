.class public final LO/g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/r<",
        "LO/b;",
        "LO/Y<",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2"
    f = "AnchoredDraggable.kt"
    l = {
        0x572,
        0x584,
        0x59c
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LO/b;

.field public synthetic c:LO/Y;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LO/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO/p<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LI/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lkotlin/jvm/internal/C;

.field public final synthetic h:LI/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/y<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LO/p;LI/l;Lkotlin/jvm/internal/C;LI/y;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO/g;->e:LO/p;

    .line 2
    .line 3
    iput-object p2, p0, LO/g;->f:LI/l;

    .line 4
    .line 5
    iput-object p3, p0, LO/g;->g:Lkotlin/jvm/internal/C;

    .line 6
    .line 7
    iput-object p4, p0, LO/g;->h:LI/y;

    .line 8
    .line 9
    const/4 p1, 0x4

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LO/b;

    .line 2
    .line 3
    check-cast p2, LO/Y;

    .line 4
    .line 5
    move-object v5, p4

    .line 6
    check-cast v5, Lkotlin/coroutines/Continuation;

    .line 7
    .line 8
    new-instance v0, LO/g;

    .line 9
    .line 10
    iget-object v3, p0, LO/g;->g:Lkotlin/jvm/internal/C;

    .line 11
    .line 12
    iget-object v4, p0, LO/g;->h:LI/y;

    .line 13
    .line 14
    iget-object v1, p0, LO/g;->e:LO/p;

    .line 15
    .line 16
    iget-object v2, p0, LO/g;->f:LI/l;

    .line 17
    .line 18
    invoke-direct/range {v0 .. v5}, LO/g;-><init>(LO/p;LI/l;Lkotlin/jvm/internal/C;LI/y;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, LO/g;->b:LO/b;

    .line 22
    .line 23
    iput-object p2, v0, LO/g;->c:LO/Y;

    .line 24
    .line 25
    iput-object p3, v0, LO/g;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, LO/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/g;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LO/g;->g:Lkotlin/jvm/internal/C;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v3, :cond_2

    .line 12
    .line 13
    const/4 p0, 0x2

    .line 14
    if-eq v1, p0, :cond_1

    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    if-ne v1, p0, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput v4, v2, Lkotlin/jvm/internal/C;->a:F

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v7, p0, LO/g;->b:LO/b;

    .line 45
    .line 46
    iget-object v8, p0, LO/g;->c:LO/Y;

    .line 47
    .line 48
    iget-object v9, p0, LO/g;->d:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-interface {v8, v9}, LO/Y;->c(Ljava/lang/Object;)F

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_7

    .line 59
    .line 60
    new-instance v1, Lkotlin/jvm/internal/C;

    .line 61
    .line 62
    invoke-direct {v1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 63
    .line 64
    .line 65
    iget-object v5, p0, LO/g;->e:LO/p;

    .line 66
    .line 67
    iget-object v6, v5, LO/p;->j:Lz0/z0;

    .line 68
    .line 69
    invoke-virtual {v6}, Lz0/p1;->a()F

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-eqz v6, :cond_4

    .line 78
    .line 79
    move v5, v4

    .line 80
    goto :goto_0

    .line 81
    :cond_4
    iget-object v5, v5, LO/p;->j:Lz0/z0;

    .line 82
    .line 83
    invoke-virtual {v5}, Lz0/p1;->a()F

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    :goto_0
    iput v5, v1, Lkotlin/jvm/internal/C;->a:F

    .line 88
    .line 89
    cmpg-float p1, v5, p1

    .line 90
    .line 91
    if-nez p1, :cond_5

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    const/4 v6, 0x0

    .line 95
    const/4 p1, 0x0

    .line 96
    iput-object p1, p0, LO/g;->b:LO/b;

    .line 97
    .line 98
    iput-object p1, p0, LO/g;->c:LO/Y;

    .line 99
    .line 100
    iput v3, p0, LO/g;->a:I

    .line 101
    .line 102
    iget-object v5, p0, LO/g;->e:LO/p;

    .line 103
    .line 104
    iget-object v10, p0, LO/g;->f:LI/l;

    .line 105
    .line 106
    move-object v11, p0

    .line 107
    invoke-static/range {v5 .. v11}, LO/k;->a(LO/p;FLO/b;LO/Y;Ljava/lang/Object;LI/l;Lgi/i;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    if-ne p0, v0, :cond_6

    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_6
    :goto_1
    iput v4, v2, Lkotlin/jvm/internal/C;->a:F

    .line 115
    .line 116
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0
.end method
