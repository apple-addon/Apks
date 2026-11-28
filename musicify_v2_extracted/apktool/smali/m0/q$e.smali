.class public final Lm0/q$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm0/q;->r()V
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$maybeSuggestSelectionRange$1"
    f = "TextFieldSelectionState.kt"
    l = {
        0x447
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lp0/s;

.field public final synthetic c:Ljava/lang/CharSequence;

.field public final synthetic d:J

.field public final synthetic e:Lm0/q;


# direct methods
.method public constructor <init>(Lp0/s;Ljava/lang/CharSequence;JLm0/q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/s;",
            "Ljava/lang/CharSequence;",
            "J",
            "Lm0/q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lm0/q$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm0/q$e;->b:Lp0/s;

    .line 2
    .line 3
    iput-object p2, p0, Lm0/q$e;->c:Ljava/lang/CharSequence;

    .line 4
    .line 5
    iput-wide p3, p0, Lm0/q$e;->d:J

    .line 6
    .line 7
    iput-object p5, p0, Lm0/q$e;->e:Lm0/q;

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
    new-instance v0, Lm0/q$e;

    .line 2
    .line 3
    iget-wide v3, p0, Lm0/q$e;->d:J

    .line 4
    .line 5
    iget-object v5, p0, Lm0/q$e;->e:Lm0/q;

    .line 6
    .line 7
    iget-object v1, p0, Lm0/q$e;->b:Lp0/s;

    .line 8
    .line 9
    iget-object v2, p0, Lm0/q$e;->c:Ljava/lang/CharSequence;

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Lm0/q$e;-><init>(Lp0/s;Ljava/lang/CharSequence;JLm0/q;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lm0/q$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lm0/q$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lm0/q$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lm0/q$e;->a:I

    .line 4
    .line 5
    iget-wide v2, p0, Lm0/q$e;->d:J

    .line 6
    .line 7
    iget-object v4, p0, Lm0/q$e;->c:Ljava/lang/CharSequence;

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v5, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput v5, p0, Lm0/q$e;->a:I

    .line 30
    .line 31
    iget-object p1, p0, Lm0/q$e;->b:Lp0/s;

    .line 32
    .line 33
    invoke-interface {p1, v4, v2, v3, p0}, Lp0/s;->b(Ljava/lang/CharSequence;JLgi/i;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Lz1/W;

    .line 41
    .line 42
    iget-object p0, p0, Lm0/q$e;->e:Lm0/q;

    .line 43
    .line 44
    iget-boolean v0, p0, Lm0/q;->e:Z

    .line 45
    .line 46
    if-nez v0, :cond_3

    .line 47
    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    iget-object p0, p0, Lm0/q;->a:Ll0/m1;

    .line 51
    .line 52
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object v0, v0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 57
    .line 58
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget-wide v0, v0, Lk0/b;->d:J

    .line 69
    .line 70
    invoke-static {v0, v1, v2, v3}, Lz1/W;->c(JJ)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-wide v0, v0, Lk0/b;->d:J

    .line 81
    .line 82
    iget-wide v2, p1, Lz1/W;->a:J

    .line 83
    .line 84
    invoke-static {v2, v3, v0, v1}, Lz1/W;->c(JJ)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-nez p1, :cond_3

    .line 89
    .line 90
    invoke-virtual {p0, v2, v3}, Ll0/m1;->j(J)V

    .line 91
    .line 92
    .line 93
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
