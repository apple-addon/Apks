.class public final Lq0/d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq0/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
            "LNj/r0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LNj/G;

.field public final synthetic c:Lgi/i;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;LNj/G;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "LNj/r0;",
            ">;",
            "LNj/G;",
            "Loi/p<",
            "Ljava/lang/Object;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/d$a;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/d$a;->b:LNj/G;

    .line 7
    .line 8
    check-cast p3, Lgi/i;

    .line 9
    .line 10
    iput-object p3, p0, Lq0/d$a;->c:Lgi/i;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lq0/d$a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lq0/d$a$b;

    .line 7
    .line 8
    iget v1, v0, Lq0/d$a$b;->e:I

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
    iput v1, v0, Lq0/d$a$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lq0/d$a$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lq0/d$a$b;-><init>(Lq0/d$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lq0/d$a$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lq0/d$a$b;->e:I

    .line 30
    .line 31
    iget-object v3, p0, Lq0/d$a;->a:Lkotlin/jvm/internal/F;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v4, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, Lq0/d$a$b;->a:Ljava/lang/Object;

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
    iget-object p2, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p2, LNj/r0;

    .line 58
    .line 59
    if-eqz p2, :cond_3

    .line 60
    .line 61
    new-instance v2, Lq0/a;

    .line 62
    .line 63
    invoke-direct {v2}, Lq0/a;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-interface {p2, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 67
    .line 68
    .line 69
    iput-object p1, v0, Lq0/d$a$b;->a:Ljava/lang/Object;

    .line 70
    .line 71
    iput-object p2, v0, Lq0/d$a$b;->b:LNj/r0;

    .line 72
    .line 73
    iput v4, v0, Lq0/d$a$b;->e:I

    .line 74
    .line 75
    invoke-interface {p2, v0}, LNj/r0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-ne p2, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    :goto_1
    sget-object p2, LNj/I;->UNDISPATCHED:LNj/I;

    .line 83
    .line 84
    new-instance v0, Lq0/d$a$a;

    .line 85
    .line 86
    iget-object v1, p0, Lq0/d$a;->c:Lgi/i;

    .line 87
    .line 88
    iget-object p0, p0, Lq0/d$a;->b:LNj/G;

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-direct {v0, v1, p1, p0, v2}, Lq0/d$a$a;-><init>(Loi/p;Ljava/lang/Object;LNj/G;Lkotlin/coroutines/Continuation;)V

    .line 92
    .line 93
    .line 94
    invoke-static {p0, v2, p2, v0, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    iput-object p0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0
.end method
