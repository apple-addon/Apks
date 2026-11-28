.class public final Lxh/h$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxh/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    iput-object p1, p0, Lxh/h$a;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, Lxh/h$a;->b:LNj/G;

    .line 7
    .line 8
    check-cast p3, Lgi/i;

    .line 9
    .line 10
    iput-object p3, p0, Lxh/h$a;->c:Lgi/i;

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
    instance-of v0, p2, Lxh/h$a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lxh/h$a$b;

    .line 7
    .line 8
    iget v1, v0, Lxh/h$a$b;->f:I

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
    iput v1, v0, Lxh/h$a$b;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lxh/h$a$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lxh/h$a$b;-><init>(Lxh/h$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lxh/h$a$b;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lxh/h$a$b;->f:I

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
    iget-object p1, v0, Lxh/h$a$b;->b:Ljava/lang/Object;

    .line 37
    .line 38
    iget-object p0, v0, Lxh/h$a$b;->a:Lxh/h$a;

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
    iget-object p2, p0, Lxh/h$a;->a:Lkotlin/jvm/internal/F;

    .line 56
    .line 57
    iget-object p2, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p2, LNj/r0;

    .line 60
    .line 61
    if-eqz p2, :cond_3

    .line 62
    .line 63
    new-instance v2, Lxh/a;

    .line 64
    .line 65
    invoke-direct {v2}, Ljava/util/concurrent/CancellationException;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-interface {p2, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 69
    .line 70
    .line 71
    iput-object p0, v0, Lxh/h$a$b;->a:Lxh/h$a;

    .line 72
    .line 73
    iput-object p1, v0, Lxh/h$a$b;->b:Ljava/lang/Object;

    .line 74
    .line 75
    iput-object p2, v0, Lxh/h$a$b;->c:LNj/r0;

    .line 76
    .line 77
    iput v3, v0, Lxh/h$a$b;->f:I

    .line 78
    .line 79
    invoke-interface {p2, v0}, LNj/r0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-ne p2, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    :goto_1
    iget-object p2, p0, Lxh/h$a;->a:Lkotlin/jvm/internal/F;

    .line 87
    .line 88
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 89
    .line 90
    new-instance v1, Lxh/h$a$a;

    .line 91
    .line 92
    iget-object v2, p0, Lxh/h$a;->c:Lgi/i;

    .line 93
    .line 94
    iget-object p0, p0, Lxh/h$a;->b:LNj/G;

    .line 95
    .line 96
    const/4 v4, 0x0

    .line 97
    invoke-direct {v1, v2, p1, p0, v4}, Lxh/h$a$a;-><init>(Loi/p;Ljava/lang/Object;LNj/G;Lkotlin/coroutines/Continuation;)V

    .line 98
    .line 99
    .line 100
    invoke-static {p0, v4, v0, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    iput-object p0, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method
