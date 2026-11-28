.class public final Lt7/h$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt7/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection2.composables.effects.RowRevealEffectKt$RowRevealEffect$1$1$1"
    f = "RowRevealEffect.kt"
    l = {
        0x45
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LU4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LU4/e<",
            "LD7/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lt7/i;

.field public final synthetic d:I

.field public final synthetic e:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:I

.field public final synthetic g:LU/L;

.field public final synthetic h:Lz0/t0;


# direct methods
.method public constructor <init>(LU4/e;Lt7/i;ILz0/D1;ILU/L;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt7/h$a;->b:LU4/e;

    .line 2
    .line 3
    iput-object p2, p0, Lt7/h$a;->c:Lt7/i;

    .line 4
    .line 5
    iput p3, p0, Lt7/h$a;->d:I

    .line 6
    .line 7
    iput-object p4, p0, Lt7/h$a;->e:Lz0/D1;

    .line 8
    .line 9
    iput p5, p0, Lt7/h$a;->f:I

    .line 10
    .line 11
    iput-object p6, p0, Lt7/h$a;->g:LU/L;

    .line 12
    .line 13
    iput-object p7, p0, Lt7/h$a;->h:Lz0/t0;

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
    new-instance v0, Lt7/h$a;

    .line 2
    .line 3
    iget-object v6, p0, Lt7/h$a;->g:LU/L;

    .line 4
    .line 5
    iget-object v7, p0, Lt7/h$a;->h:Lz0/t0;

    .line 6
    .line 7
    iget-object v2, p0, Lt7/h$a;->c:Lt7/i;

    .line 8
    .line 9
    iget-object v4, p0, Lt7/h$a;->e:Lz0/D1;

    .line 10
    .line 11
    iget v5, p0, Lt7/h$a;->f:I

    .line 12
    .line 13
    iget-object v1, p0, Lt7/h$a;->b:LU4/e;

    .line 14
    .line 15
    iget v3, p0, Lt7/h$a;->d:I

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lt7/h$a;-><init>(LU4/e;Lt7/i;ILz0/D1;ILU/L;Lz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lt7/h$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lt7/h$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lt7/h$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lt7/h$a;->a:I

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
    goto :goto_0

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
    new-instance p1, Lt7/g;

    .line 26
    .line 27
    iget-object v1, p0, Lt7/h$a;->c:Lt7/i;

    .line 28
    .line 29
    iget v3, p0, Lt7/h$a;->d:I

    .line 30
    .line 31
    iget-object v4, p0, Lt7/h$a;->e:Lz0/D1;

    .line 32
    .line 33
    iget-object v5, p0, Lt7/h$a;->b:LU4/e;

    .line 34
    .line 35
    invoke-direct {p1, v5, v1, v3, v4}, Lt7/g;-><init>(LU4/e;Lt7/i;ILz0/D1;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, LC4/f;->l(Loi/a;)LQj/m0;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v1, LQj/a0;

    .line 43
    .line 44
    invoke-direct {v1, p1}, LQj/a0;-><init>(LQj/g;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance v1, Lt7/h$a$a;

    .line 52
    .line 53
    iget-object v3, p0, Lt7/h$a;->g:LU/L;

    .line 54
    .line 55
    iget-object v4, p0, Lt7/h$a;->h:Lz0/t0;

    .line 56
    .line 57
    iget v5, p0, Lt7/h$a;->f:I

    .line 58
    .line 59
    invoke-direct {v1, v5, v3, v4}, Lt7/h$a$a;-><init>(ILU/L;Lz0/t0;)V

    .line 60
    .line 61
    .line 62
    iput v2, p0, Lt7/h$a;->a:I

    .line 63
    .line 64
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-ne p0, v0, :cond_2

    .line 69
    .line 70
    return-object v0

    .line 71
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0
.end method
