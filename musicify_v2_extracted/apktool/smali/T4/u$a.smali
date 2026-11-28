.class public final LT4/u$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT4/u;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lgi/i;

.field public final synthetic c:LQj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/h<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Loi/q;LQj/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/Object;",
            ">;",
            "Loi/q<",
            "-TT;-TT;-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "LQj/h<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT4/u$a;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    check-cast p2, Lgi/i;

    .line 7
    .line 8
    iput-object p2, p0, LT4/u$a;->b:Lgi/i;

    .line 9
    .line 10
    iput-object p3, p0, LT4/u$a;->c:LQj/h;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, LT4/u$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LT4/u$a$a;

    .line 7
    .line 8
    iget v1, v0, LT4/u$a$a;->e:I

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
    iput v1, v0, LT4/u$a$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LT4/u$a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LT4/u$a$a;-><init>(LT4/u$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LT4/u$a$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LT4/u$a$a;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_4

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p0, v0, LT4/u$a$a;->b:Lkotlin/jvm/internal/F;

    .line 52
    .line 53
    iget-object p1, v0, LT4/u$a$a;->a:LT4/u$a;

    .line 54
    .line 55
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p2, p0, LT4/u$a;->a:Lkotlin/jvm/internal/F;

    .line 63
    .line 64
    iget-object v2, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 65
    .line 66
    sget-object v5, LT4/x;->a:Ljava/lang/Object;

    .line 67
    .line 68
    if-ne v2, v5, :cond_4

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    iput-object p0, v0, LT4/u$a$a;->a:LT4/u$a;

    .line 72
    .line 73
    iput-object p2, v0, LT4/u$a$a;->b:Lkotlin/jvm/internal/F;

    .line 74
    .line 75
    iput v4, v0, LT4/u$a$a;->e:I

    .line 76
    .line 77
    iget-object v4, p0, LT4/u$a;->b:Lgi/i;

    .line 78
    .line 79
    invoke-interface {v4, v2, p1, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-ne p1, v1, :cond_5

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_5
    move-object v6, p1

    .line 87
    move-object p1, p0

    .line 88
    move-object p0, p2

    .line 89
    move-object p2, v6

    .line 90
    :goto_1
    move-object v6, p2

    .line 91
    move-object p2, p0

    .line 92
    move-object p0, p1

    .line 93
    move-object p1, v6

    .line 94
    :goto_2
    iput-object p1, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 95
    .line 96
    iget-object p1, p0, LT4/u$a;->c:LQj/h;

    .line 97
    .line 98
    iget-object p0, p0, LT4/u$a;->a:Lkotlin/jvm/internal/F;

    .line 99
    .line 100
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 101
    .line 102
    const/4 p2, 0x0

    .line 103
    iput-object p2, v0, LT4/u$a$a;->a:LT4/u$a;

    .line 104
    .line 105
    iput-object p2, v0, LT4/u$a$a;->b:Lkotlin/jvm/internal/F;

    .line 106
    .line 107
    iput v3, v0, LT4/u$a$a;->e:I

    .line 108
    .line 109
    invoke-interface {p1, p0, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    if-ne p0, v1, :cond_6

    .line 114
    .line 115
    :goto_3
    return-object v1

    .line 116
    :cond_6
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0
.end method
