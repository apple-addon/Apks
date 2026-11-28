.class public final Ld6/d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ld6/a$a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "coil.intercept.EngineInterceptor$execute$executeResult$1"
    f = "EngineInterceptor.kt"
    l = {
        0x83
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ld6/a;

.field public final synthetic c:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lc6/g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "LX5/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Li6/g;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Li6/k;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:LX5/c;


# direct methods
.method public constructor <init>(Ld6/a;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Li6/g;Ljava/lang/Object;Lkotlin/jvm/internal/F;LX5/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld6/a;",
            "Lkotlin/jvm/internal/F<",
            "Lc6/g;",
            ">;",
            "Lkotlin/jvm/internal/F<",
            "LX5/b;",
            ">;",
            "Li6/g;",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/internal/F<",
            "Li6/k;",
            ">;",
            "LX5/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ld6/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ld6/d;->b:Ld6/a;

    .line 2
    .line 3
    iput-object p2, p0, Ld6/d;->c:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, Ld6/d;->d:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iput-object p4, p0, Ld6/d;->e:Li6/g;

    .line 8
    .line 9
    iput-object p5, p0, Ld6/d;->f:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p6, p0, Ld6/d;->g:Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    iput-object p7, p0, Ld6/d;->h:LX5/c;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Ld6/d;

    .line 2
    .line 3
    iget-object v6, p0, Ld6/d;->g:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iget-object v7, p0, Ld6/d;->h:LX5/c;

    .line 6
    .line 7
    iget-object v1, p0, Ld6/d;->b:Ld6/a;

    .line 8
    .line 9
    iget-object v2, p0, Ld6/d;->c:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iget-object v3, p0, Ld6/d;->d:Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    iget-object v4, p0, Ld6/d;->e:Li6/g;

    .line 14
    .line 15
    iget-object v5, p0, Ld6/d;->f:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Ld6/d;-><init>(Ld6/a;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Li6/g;Ljava/lang/Object;Lkotlin/jvm/internal/F;LX5/c;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Ld6/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ld6/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ld6/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Ld6/d;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Ld6/d;->c:Lkotlin/jvm/internal/F;

    .line 26
    .line 27
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    check-cast v4, Lc6/m;

    .line 31
    .line 32
    iget-object p1, p0, Ld6/d;->d:Lkotlin/jvm/internal/F;

    .line 33
    .line 34
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v5, p1

    .line 37
    check-cast v5, LX5/b;

    .line 38
    .line 39
    iget-object p1, p0, Ld6/d;->g:Lkotlin/jvm/internal/F;

    .line 40
    .line 41
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 42
    .line 43
    move-object v8, p1

    .line 44
    check-cast v8, Li6/k;

    .line 45
    .line 46
    iput v2, p0, Ld6/d;->a:I

    .line 47
    .line 48
    iget-object v6, p0, Ld6/d;->e:Li6/g;

    .line 49
    .line 50
    iget-object v7, p0, Ld6/d;->f:Ljava/lang/Object;

    .line 51
    .line 52
    iget-object v9, p0, Ld6/d;->h:LX5/c;

    .line 53
    .line 54
    iget-object v3, p0, Ld6/d;->b:Ld6/a;

    .line 55
    .line 56
    move-object v10, p0

    .line 57
    invoke-static/range {v3 .. v10}, Ld6/a;->b(Ld6/a;Lc6/m;LX5/b;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lgi/c;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-ne p0, v0, :cond_2

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_2
    return-object p0
.end method
