.class public final Lm0/E$a$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm0/E$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1$1"
    f = "TextFieldSelectionState.kt"
    l = {
        0x708,
        0x70d
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:I

.field public final synthetic c:Lm0/q;

.field public final synthetic d:J

.field public final synthetic e:LQ/k;


# direct methods
.method public constructor <init>(Lm0/q;JLQ/k;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm0/q;",
            "J",
            "LQ/k;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lm0/E$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm0/E$a$a;->c:Lm0/q;

    .line 2
    .line 3
    iput-wide p2, p0, Lm0/E$a$a;->d:J

    .line 4
    .line 5
    iput-object p4, p0, Lm0/E$a$a;->e:LQ/k;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance v0, Lm0/E$a$a;

    .line 2
    .line 3
    iget-wide v2, p0, Lm0/E$a$a;->d:J

    .line 4
    .line 5
    iget-object v4, p0, Lm0/E$a$a;->e:LQ/k;

    .line 6
    .line 7
    iget-object v1, p0, Lm0/E$a$a;->c:Lm0/q;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lm0/E$a$a;-><init>(Lm0/q;JLQ/k;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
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
    invoke-virtual {p0, p1, p2}, Lm0/E$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lm0/E$a$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lm0/E$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lm0/E$a$a;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lm0/E$a$a;->e:LQ/k;

    .line 6
    .line 7
    iget-object v3, p0, Lm0/E$a$a;->c:Lm0/q;

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v5, :cond_1

    .line 14
    .line 15
    if-ne v1, v4, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lm0/E$a$a;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LQ/m$b;

    .line 20
    .line 21
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    iget-object v1, p0, Lm0/E$a$a;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Lm0/q;

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, v3, Lm0/q;->x:LQ/m$b;

    .line 45
    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    new-instance v1, LQ/m$a;

    .line 49
    .line 50
    invoke-direct {v1, p1}, LQ/m$a;-><init>(LQ/m$b;)V

    .line 51
    .line 52
    .line 53
    iput-object v3, p0, Lm0/E$a$a;->a:Ljava/lang/Object;

    .line 54
    .line 55
    iput v5, p0, Lm0/E$a$a;->b:I

    .line 56
    .line 57
    invoke-interface {v2, v1, p0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_3

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move-object v1, v3

    .line 65
    :goto_0
    const/4 p1, 0x0

    .line 66
    iput-object p1, v1, Lm0/q;->x:LQ/m$b;

    .line 67
    .line 68
    :cond_4
    new-instance p1, LQ/m$b;

    .line 69
    .line 70
    iget-wide v5, p0, Lm0/E$a$a;->d:J

    .line 71
    .line 72
    invoke-direct {p1, v5, v6}, LQ/m$b;-><init>(J)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lm0/E$a$a;->a:Ljava/lang/Object;

    .line 76
    .line 77
    iput v4, p0, Lm0/E$a$a;->b:I

    .line 78
    .line 79
    invoke-interface {v2, p1, p0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    if-ne p0, v0, :cond_5

    .line 84
    .line 85
    :goto_1
    return-object v0

    .line 86
    :cond_5
    move-object p0, p1

    .line 87
    :goto_2
    iput-object p0, v3, Lm0/q;->x:LQ/m$b;

    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method
