.class public final Lm0/r;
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2"
    f = "TextFieldSelectionState.kt"
    l = {}
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lm0/q;

.field public final synthetic c:Li1/E;


# direct methods
.method public constructor <init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lm0/r;->b:Lm0/q;

    .line 2
    .line 3
    iput-object p1, p0, Lm0/r;->c:Li1/E;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, Lm0/r;

    .line 2
    .line 3
    iget-object v1, p0, Lm0/r;->b:Lm0/q;

    .line 4
    .line 5
    iget-object p0, p0, Lm0/r;->c:Li1/E;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2, v1}, Lm0/r;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lm0/r;->a:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lm0/r;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lm0/r;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lm0/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Lm0/r;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 11
    .line 12
    new-instance v1, Lm0/r$a;

    .line 13
    .line 14
    iget-object v2, p0, Lm0/r;->b:Lm0/q;

    .line 15
    .line 16
    iget-object p0, p0, Lm0/r;->c:Li1/E;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v1, p0, v3, v2}, Lm0/r$a;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;)V

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    invoke-static {p1, v3, v0, v1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    new-instance v1, Lm0/r$b;

    .line 27
    .line 28
    invoke-direct {v1, p0, v3, v2}, Lm0/r$b;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, v3, v0, v1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    new-instance v1, Lm0/r$c;

    .line 35
    .line 36
    invoke-direct {v1, p0, v3, v2}, Lm0/r$c;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1, v3, v0, v1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
