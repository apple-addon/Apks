.class public final Lm0/E;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LO/E0;",
        "LU0/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2"
    f = "TextFieldSelectionState.kt"
    l = {
        0x703
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LO/E0;

.field public synthetic c:J

.field public final synthetic d:LQ/k;

.field public final synthetic e:Lm0/q;


# direct methods
.method public constructor <init>(LQ/k;Lm0/q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ/k;",
            "Lm0/q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lm0/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm0/E;->d:LQ/k;

    .line 2
    .line 3
    iput-object p2, p0, Lm0/E;->e:Lm0/q;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LO/E0;

    .line 2
    .line 3
    check-cast p2, LU0/c;

    .line 4
    .line 5
    iget-wide v0, p2, LU0/c;->a:J

    .line 6
    .line 7
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    new-instance p2, Lm0/E;

    .line 10
    .line 11
    iget-object v2, p0, Lm0/E;->d:LQ/k;

    .line 12
    .line 13
    iget-object p0, p0, Lm0/E;->e:Lm0/q;

    .line 14
    .line 15
    invoke-direct {p2, v2, p0, p3}, Lm0/E;-><init>(LQ/k;Lm0/q;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p2, Lm0/E;->b:LO/E0;

    .line 19
    .line 20
    iput-wide v0, p2, Lm0/E;->c:J

    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    invoke-virtual {p2, p0}, Lm0/E;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lm0/E;->a:I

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
    iget-object v4, p0, Lm0/E;->b:LO/E0;

    .line 26
    .line 27
    iget-wide v6, p0, Lm0/E;->c:J

    .line 28
    .line 29
    iget-object v8, p0, Lm0/E;->d:LQ/k;

    .line 30
    .line 31
    if-eqz v8, :cond_2

    .line 32
    .line 33
    new-instance v3, Lm0/E$a;

    .line 34
    .line 35
    const/4 v9, 0x0

    .line 36
    iget-object v5, p0, Lm0/E;->e:Lm0/q;

    .line 37
    .line 38
    invoke-direct/range {v3 .. v9}, Lm0/E$a;-><init>(LO/E0;Lm0/q;JLQ/k;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    iput v2, p0, Lm0/E;->a:I

    .line 42
    .line 43
    invoke-static {v3, p0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-ne p0, v0, :cond_2

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method
