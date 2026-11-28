.class public final Ll0/e1$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll0/e1;->invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1"
    f = "TextFieldDecoratorModifier.kt"
    l = {}
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ll0/b1;

.field public final synthetic c:Li1/E;


# direct methods
.method public constructor <init>(Ll0/b1;Li1/E;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll0/b1;",
            "Li1/E;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ll0/e1$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ll0/e1$a;->b:Ll0/b1;

    .line 2
    .line 3
    iput-object p2, p0, Ll0/e1$a;->c:Li1/E;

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
    new-instance v0, Ll0/e1$a;

    .line 2
    .line 3
    iget-object v1, p0, Ll0/e1$a;->b:Ll0/b1;

    .line 4
    .line 5
    iget-object p0, p0, Ll0/e1$a;->c:Li1/E;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Ll0/e1$a;-><init>(Ll0/b1;Li1/E;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Ll0/e1$a;->a:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Ll0/e1$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ll0/e1$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ll0/e1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Ll0/e1$a;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    iget-object v1, p0, Ll0/e1$a;->b:Ll0/b1;

    .line 11
    .line 12
    iget-object v2, v1, Ll0/b1;->U:Lm0/q;

    .line 13
    .line 14
    new-instance v4, Lb9/i;

    .line 15
    .line 16
    const/4 v0, 0x5

    .line 17
    invoke-direct {v4, v2, v0, v1}, Lb9/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    sget-object v6, LNj/I;->UNDISPATCHED:LNj/I;

    .line 21
    .line 22
    new-instance v0, Ll0/e1$a$a;

    .line 23
    .line 24
    iget-object v3, p0, Ll0/e1$a;->c:Li1/E;

    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    invoke-direct {v0, v3, p0, v2}, Ll0/e1$a$a;-><init>(Li1/E;Lkotlin/coroutines/Continuation;Lm0/q;)V

    .line 28
    .line 29
    .line 30
    const/4 v7, 0x1

    .line 31
    invoke-static {p1, p0, v6, v0, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    new-instance v0, Ll0/e1$a$b;

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    invoke-direct/range {v0 .. v5}, Ll0/e1$a$b;-><init>(Ll0/b1;Lm0/q;Li1/E;Lb9/i;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p1, p0, v6, v0, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 41
    .line 42
    .line 43
    new-instance v0, Ll0/e1$a$c;

    .line 44
    .line 45
    invoke-direct {v0, v2, v3, v4, p0}, Ll0/e1$a$c;-><init>(Lm0/q;Li1/E;Lb9/i;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1, p0, v6, v0, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0
.end method
