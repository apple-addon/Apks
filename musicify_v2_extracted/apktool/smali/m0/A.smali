.class public final Lm0/A;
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2"
    f = "TextFieldSelectionState.kt"
    l = {}
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lm0/q;

.field public final synthetic c:Li1/E;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;Z)V
    .locals 0

    .line 1
    iput-object p3, p0, Lm0/A;->b:Lm0/q;

    .line 2
    .line 3
    iput-object p1, p0, Lm0/A;->c:Li1/E;

    .line 4
    .line 5
    iput-boolean p4, p0, Lm0/A;->d:Z

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lm0/A;

    .line 2
    .line 3
    iget-boolean v1, p0, Lm0/A;->d:Z

    .line 4
    .line 5
    iget-object v2, p0, Lm0/A;->b:Lm0/q;

    .line 6
    .line 7
    iget-object p0, p0, Lm0/A;->c:Li1/E;

    .line 8
    .line 9
    invoke-direct {v0, p0, p2, v2, v1}, Lm0/A;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;Z)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lm0/A;->a:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lm0/A;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lm0/A;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lm0/A;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lm0/A;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 11
    .line 12
    new-instance v1, Lm0/A$a;

    .line 13
    .line 14
    iget-object v2, p0, Lm0/A;->b:Lm0/q;

    .line 15
    .line 16
    iget-object v3, p0, Lm0/A;->c:Li1/E;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v1, v3, v4, v2}, Lm0/A$a;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;)V

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x1

    .line 23
    invoke-static {p1, v4, v0, v1, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    new-instance v1, Lm0/A$b;

    .line 27
    .line 28
    iget-boolean p0, p0, Lm0/A;->d:Z

    .line 29
    .line 30
    invoke-direct {v1, v3, v4, v2, p0}, Lm0/A$b;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;Z)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1, v4, v0, v1, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v6, LAa/a;

    .line 38
    .line 39
    const/16 v7, 0xf

    .line 40
    .line 41
    invoke-direct {v6, v2, v7}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v6}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 45
    .line 46
    .line 47
    new-instance v1, Lm0/A$c;

    .line 48
    .line 49
    invoke-direct {v1, v3, v4, v2, p0}, Lm0/A$c;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;Z)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1, v4, v0, v1, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method
