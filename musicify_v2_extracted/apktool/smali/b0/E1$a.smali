.class public final Lb0/E1$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb0/E1;->invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1"
    f = "TextFieldPressGestureFilter.kt"
    l = {
        0x43
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LO/E0;

.field public synthetic c:J

.field public final synthetic d:LNj/G;

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LQ/m$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LQ/k;


# direct methods
.method public constructor <init>(LNj/G;Lz0/t0;LQ/k;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lz0/t0<",
            "LQ/m$b;",
            ">;",
            "LQ/k;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lb0/E1$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb0/E1$a;->d:LNj/G;

    .line 2
    .line 3
    iput-object p2, p0, Lb0/E1$a;->e:Lz0/t0;

    .line 4
    .line 5
    iput-object p3, p0, Lb0/E1$a;->f:LQ/k;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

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
    new-instance p2, Lb0/E1$a;

    .line 10
    .line 11
    iget-object v2, p0, Lb0/E1$a;->d:LNj/G;

    .line 12
    .line 13
    iget-object v3, p0, Lb0/E1$a;->e:Lz0/t0;

    .line 14
    .line 15
    iget-object p0, p0, Lb0/E1$a;->f:LQ/k;

    .line 16
    .line 17
    invoke-direct {p2, v2, v3, p0, p3}, Lb0/E1$a;-><init>(LNj/G;Lz0/t0;LQ/k;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p2, Lb0/E1$a;->b:LO/E0;

    .line 21
    .line 22
    iput-wide v0, p2, Lb0/E1$a;->c:J

    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    invoke-virtual {p2, p0}, Lb0/E1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lb0/E1$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lb0/E1$a;->d:LNj/G;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x0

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
    iget-object p1, p0, Lb0/E1$a;->b:LO/E0;

    .line 30
    .line 31
    iget-wide v8, p0, Lb0/E1$a;->c:J

    .line 32
    .line 33
    new-instance v6, Lb0/E1$a$a;

    .line 34
    .line 35
    const/4 v11, 0x0

    .line 36
    iget-object v7, p0, Lb0/E1$a;->e:Lz0/t0;

    .line 37
    .line 38
    iget-object v10, p0, Lb0/E1$a;->f:LQ/k;

    .line 39
    .line 40
    invoke-direct/range {v6 .. v11}, Lb0/E1$a$a;-><init>(Lz0/t0;JLQ/k;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v4, v4, v6, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    iput v5, p0, Lb0/E1$a;->a:I

    .line 47
    .line 48
    invoke-interface {p1, p0}, LO/E0;->m0(Lgi/c;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-ne p1, v0, :cond_2

    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    new-instance v0, Lb0/E1$a$b;

    .line 62
    .line 63
    iget-object v1, p0, Lb0/E1$a;->f:LQ/k;

    .line 64
    .line 65
    iget-object p0, p0, Lb0/E1$a;->e:Lz0/t0;

    .line 66
    .line 67
    invoke-direct {v0, p0, p1, v1, v4}, Lb0/E1$a$b;-><init>(Lz0/t0;ZLQ/k;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v2, v4, v4, v0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method
