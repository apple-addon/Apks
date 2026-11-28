.class public final Ll0/b1$e$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll0/b1$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lp1/V0;",
        "Lkotlin/coroutines/Continuation<",
        "*>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1"
    f = "TextFieldDecoratorModifier.kt"
    l = {
        0x32b
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ll0/b1;

.field public final synthetic d:LM/a;


# direct methods
.method public constructor <init>(Ll0/b1;LM/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll0/b1;",
            "LM/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ll0/b1$e$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ll0/b1$e$a;->c:Ll0/b1;

    .line 2
    .line 3
    iput-object p2, p0, Ll0/b1$e$a;->d:LM/a;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Ll0/b1$e$a;

    .line 2
    .line 3
    iget-object v1, p0, Ll0/b1$e$a;->c:Ll0/b1;

    .line 4
    .line 5
    iget-object p0, p0, Ll0/b1$e$a;->d:LM/a;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Ll0/b1$e$a;-><init>(Ll0/b1;LM/a;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Ll0/b1$e$a;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lp1/V0;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Ll0/b1$e$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ll0/b1$e$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ll0/b1$e$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Ll0/b1$e$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :cond_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Ll0/b1$e$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v3, p1

    .line 28
    check-cast v3, Lp1/V0;

    .line 29
    .line 30
    iget-object p1, p0, Ll0/b1$e$a;->c:Ll0/b1;

    .line 31
    .line 32
    iget-object v4, p1, Ll0/b1;->Q:Ll0/m1;

    .line 33
    .line 34
    iget-object v5, p1, Ll0/b1;->T:Ll0/l1;

    .line 35
    .line 36
    iget-object v1, p1, Ll0/b1;->X:Lb0/T0;

    .line 37
    .line 38
    iget-boolean v6, p1, Ll0/b1;->Y:Z

    .line 39
    .line 40
    invoke-virtual {v1, v6}, Lb0/T0;->c(Z)LE1/q;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    new-instance v7, Ll0/b1$e$a$a;

    .line 45
    .line 46
    const-string v12, "onImeActionPerformed-KlQnJC8(I)Z"

    .line 47
    .line 48
    const/16 v13, 0x8

    .line 49
    .line 50
    const/4 v8, 0x1

    .line 51
    iget-object v9, p0, Ll0/b1$e$a;->c:Ll0/b1;

    .line 52
    .line 53
    const-class v10, Ll0/b1;

    .line 54
    .line 55
    const-string v11, "onImeActionPerformed"

    .line 56
    .line 57
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/a;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    move-object v1, v9

    .line 61
    new-instance v9, LBa/i;

    .line 62
    .line 63
    const/16 v8, 0x8

    .line 64
    .line 65
    invoke-direct {v9, v1, v8}, LBa/i;-><init>(Ljava/lang/Object;I)V

    .line 66
    .line 67
    .line 68
    iget-object v10, v1, Ll0/b1;->b0:LQj/i0;

    .line 69
    .line 70
    sget-object v8, Lp1/o0;->s:Lz0/E1;

    .line 71
    .line 72
    invoke-static {v1, v8}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    move-object v11, v1

    .line 77
    check-cast v11, Lp1/p1;

    .line 78
    .line 79
    new-instance v12, LS/g0;

    .line 80
    .line 81
    const/4 v1, 0x6

    .line 82
    invoke-direct {v12, p1, v1}, LS/g0;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    iput v2, p0, Ll0/b1$e$a;->a:I

    .line 86
    .line 87
    move-object v8, v7

    .line 88
    iget-object v7, p0, Ll0/b1$e$a;->d:LM/a;

    .line 89
    .line 90
    move-object v13, p0

    .line 91
    invoke-static/range {v3 .. v13}, Ll0/j;->a(Lp1/U0;Ll0/m1;Ll0/l1;LE1/q;LM/a;Ll0/b1$e$a$a;LBa/i;LQj/i0;Lp1/p1;LS/g0;Lgi/c;)Lfi/a;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-ne p0, v0, :cond_2

    .line 96
    .line 97
    return-object v0

    .line 98
    :cond_2
    :goto_0
    new-instance p0, Lai/h;

    .line 99
    .line 100
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 101
    .line 102
    .line 103
    throw p0
.end method
