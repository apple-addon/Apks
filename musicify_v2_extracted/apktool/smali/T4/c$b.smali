.class public final LT4/c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT4/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lkotlin/jvm/internal/D;

.field public final synthetic b:LQj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/h<",
            "Landroidx/paging/C<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQj/h;Lkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LT4/c$b;->a:Lkotlin/jvm/internal/D;

    .line 5
    .line 6
    iput-object p1, p0, LT4/c$b;->b:LQj/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lbi/A;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lbi/A<",
            "+",
            "Landroidx/paging/C<",
            "TT;>;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, LT4/c$b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LT4/c$b$a;

    .line 7
    .line 8
    iget v1, v0, LT4/c$b$a;->e:I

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
    iput v1, v0, LT4/c$b$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LT4/c$b$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LT4/c$b$a;-><init>(LT4/c$b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LT4/c$b$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LT4/c$b$a;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, LT4/c$b$a;->b:Lbi/A;

    .line 37
    .line 38
    iget-object p0, v0, LT4/c$b$a;->a:LT4/c$b;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p2, p0, LT4/c$b;->a:Lkotlin/jvm/internal/D;

    .line 59
    .line 60
    iget p2, p2, Lkotlin/jvm/internal/D;->a:I

    .line 61
    .line 62
    iget v2, p1, Lbi/A;->a:I

    .line 63
    .line 64
    if-le v2, p2, :cond_4

    .line 65
    .line 66
    iput-object p0, v0, LT4/c$b$a;->a:LT4/c$b;

    .line 67
    .line 68
    iput-object p1, v0, LT4/c$b$a;->b:Lbi/A;

    .line 69
    .line 70
    iput v3, v0, LT4/c$b$a;->e:I

    .line 71
    .line 72
    iget-object p2, p0, LT4/c$b;->b:LQj/h;

    .line 73
    .line 74
    iget-object v2, p1, Lbi/A;->b:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-interface {p2, v2, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    if-ne p2, v1, :cond_3

    .line 81
    .line 82
    return-object v1

    .line 83
    :cond_3
    :goto_1
    iget-object p0, p0, LT4/c$b;->a:Lkotlin/jvm/internal/D;

    .line 84
    .line 85
    iget p1, p1, Lbi/A;->a:I

    .line 86
    .line 87
    iput p1, p0, Lkotlin/jvm/internal/D;->a:I

    .line 88
    .line 89
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lbi/A;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LT4/c$b;->c(Lbi/A;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
