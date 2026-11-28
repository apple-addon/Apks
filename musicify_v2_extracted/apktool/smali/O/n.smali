.class public final LO/n;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4"
    f = "AnchoredDraggable.kt"
    l = {
        0x497
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LO/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO/p<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Object;"
        }
    .end annotation
.end field

.field public final synthetic d:Lgi/i;


# direct methods
.method public constructor <init>(LO/p;Ljava/lang/Object;Loi/r;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/p<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "Loi/r<",
            "-",
            "LO/b;",
            "-",
            "LO/Y<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/n;->b:LO/p;

    .line 2
    .line 3
    iput-object p2, p0, LO/n;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, Lgi/i;

    .line 6
    .line 7
    iput-object p3, p0, LO/n;->d:Lgi/i;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LO/n;

    .line 2
    .line 3
    iget-object v1, p0, LO/n;->d:Lgi/i;

    .line 4
    .line 5
    iget-object v2, p0, LO/n;->b:LO/p;

    .line 6
    .line 7
    iget-object p0, p0, LO/n;->c:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v0, v2, p0, v1, p1}, LO/n;-><init>(LO/p;Ljava/lang/Object;Loi/r;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO/n;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO/n;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LO/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/n;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, LO/n;->c:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object v4, p0, LO/n;->b:LO/p;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, v4, LO/p;->l:Lz0/C0;

    .line 30
    .line 31
    invoke-virtual {p1, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, LCk/e0;

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-direct {p1, v4, v1}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    new-instance v1, LO/n$a;

    .line 41
    .line 42
    iget-object v5, p0, LO/n;->d:Lgi/i;

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    invoke-direct {v1, v5, v4, v6}, LO/n$a;-><init>(Loi/r;LO/p;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    iput v2, p0, LO/n;->a:I

    .line 49
    .line 50
    invoke-static {p1, v1, p0}, LO/k;->b(LCk/e0;LO/n$a;Lgi/c;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-ne p0, v0, :cond_2

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_0
    iget-object p0, v4, LO/p;->a:Loi/l;

    .line 58
    .line 59
    invoke-interface {p0, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_3

    .line 70
    .line 71
    invoke-virtual {v4}, LO/p;->c()LO/Y;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p0, v3}, LO/Y;->c(Ljava/lang/Object;)F

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    iget-object p1, v4, LO/p;->k:Lz0/z0;

    .line 80
    .line 81
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    iget-object v0, v4, LO/p;->n:LO/o;

    .line 86
    .line 87
    invoke-virtual {v0, p0, p1}, LO/o;->a(FF)V

    .line 88
    .line 89
    .line 90
    iget-object p0, v4, LO/p;->h:Lz0/C0;

    .line 91
    .line 92
    invoke-virtual {p0, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object p0, v4, LO/p;->g:Lz0/C0;

    .line 96
    .line 97
    invoke-virtual {p0, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0
.end method
