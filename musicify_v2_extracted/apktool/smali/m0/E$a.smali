.class public final Lm0/E$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm0/E;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1"
    f = "TextFieldSelectionState.kt"
    l = {
        0x710,
        0x718
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LO/E0;

.field public final synthetic d:Lm0/q;

.field public final synthetic e:J

.field public final synthetic f:LQ/k;


# direct methods
.method public constructor <init>(LO/E0;Lm0/q;JLQ/k;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/E0;",
            "Lm0/q;",
            "J",
            "LQ/k;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lm0/E$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm0/E$a;->c:LO/E0;

    .line 2
    .line 3
    iput-object p2, p0, Lm0/E$a;->d:Lm0/q;

    .line 4
    .line 5
    iput-wide p3, p0, Lm0/E$a;->e:J

    .line 6
    .line 7
    iput-object p5, p0, Lm0/E$a;->f:LQ/k;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lm0/E$a;

    .line 2
    .line 3
    iget-wide v3, p0, Lm0/E$a;->e:J

    .line 4
    .line 5
    iget-object v5, p0, Lm0/E$a;->f:LQ/k;

    .line 6
    .line 7
    iget-object v1, p0, Lm0/E$a;->c:LO/E0;

    .line 8
    .line 9
    iget-object v2, p0, Lm0/E$a;->d:Lm0/q;

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Lm0/E$a;-><init>(LO/E0;Lm0/q;JLQ/k;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lm0/E$a;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lm0/E$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lm0/E$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lm0/E$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lm0/E$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lm0/E$a;->d:Lm0/q;

    .line 7
    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lm0/E$a;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, LNj/G;

    .line 38
    .line 39
    new-instance v6, Lm0/E$a$a;

    .line 40
    .line 41
    iget-object v7, p0, Lm0/E$a;->d:Lm0/q;

    .line 42
    .line 43
    iget-wide v8, p0, Lm0/E$a;->e:J

    .line 44
    .line 45
    iget-object v10, p0, Lm0/E$a;->f:LQ/k;

    .line 46
    .line 47
    const/4 v11, 0x0

    .line 48
    invoke-direct/range {v6 .. v11}, Lm0/E$a$a;-><init>(Lm0/q;JLQ/k;Lkotlin/coroutines/Continuation;)V

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x3

    .line 52
    invoke-static {p1, v2, v2, v6, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    iput v5, p0, Lm0/E$a;->a:I

    .line 56
    .line 57
    iget-object p1, p0, Lm0/E$a;->c:LO/E0;

    .line 58
    .line 59
    invoke-interface {p1, p0}, LO/E0;->m0(Lgi/c;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-ne p1, v0, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iget-object v1, v3, Lm0/q;->x:LQ/m$b;

    .line 73
    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    new-instance p1, LQ/m$c;

    .line 79
    .line 80
    invoke-direct {p1, v1}, LQ/m$c;-><init>(LQ/m$b;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_4
    new-instance p1, LQ/m$a;

    .line 85
    .line 86
    invoke-direct {p1, v1}, LQ/m$a;-><init>(LQ/m$b;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    iput v4, p0, Lm0/E$a;->a:I

    .line 90
    .line 91
    iget-object v1, p0, Lm0/E$a;->f:LQ/k;

    .line 92
    .line 93
    invoke-interface {v1, p1, p0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-ne p0, v0, :cond_5

    .line 98
    .line 99
    :goto_2
    return-object v0

    .line 100
    :cond_5
    :goto_3
    iput-object v2, v3, Lm0/q;->x:LQ/m$b;

    .line 101
    .line 102
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0
.end method
