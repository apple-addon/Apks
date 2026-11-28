.class public final LY/h;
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
        "LNj/r0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2"
    f = "BringIntoViewResponder.kt"
    l = {}
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:LY/i;

.field public final synthetic c:Lo1/d0;

.field public final synthetic d:Lt1/b;

.field public final synthetic e:LY/g;


# direct methods
.method public constructor <init>(LY/i;Lo1/d0;Lt1/b;LY/g;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY/h;->b:LY/i;

    .line 2
    .line 3
    iput-object p2, p0, LY/h;->c:Lo1/d0;

    .line 4
    .line 5
    iput-object p3, p0, LY/h;->d:Lt1/b;

    .line 6
    .line 7
    iput-object p4, p0, LY/h;->e:LY/g;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LY/h;

    .line 2
    .line 3
    iget-object v3, p0, LY/h;->d:Lt1/b;

    .line 4
    .line 5
    iget-object v4, p0, LY/h;->e:LY/g;

    .line 6
    .line 7
    iget-object v2, p0, LY/h;->c:Lo1/d0;

    .line 8
    .line 9
    iget-object v1, p0, LY/h;->b:LY/i;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LY/h;-><init>(LY/i;Lo1/d0;Lt1/b;LY/g;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LY/h;->a:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LY/h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY/h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LY/h;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    new-instance v0, LY/h$a;

    .line 11
    .line 12
    iget-object v1, p0, LY/h;->c:Lo1/d0;

    .line 13
    .line 14
    iget-object v2, p0, LY/h;->d:Lt1/b;

    .line 15
    .line 16
    iget-object v3, p0, LY/h;->b:LY/i;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v0, v3, v1, v2, v4}, LY/h$a;-><init>(LY/i;Lo1/d0;Lt1/b;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    invoke-static {p1, v4, v4, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    new-instance v0, LY/h$b;

    .line 27
    .line 28
    iget-object p0, p0, LY/h;->e:LY/g;

    .line 29
    .line 30
    invoke-direct {v0, v3, p0, v4}, LY/h$b;-><init>(LY/i;LY/g;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1, v4, v4, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method
