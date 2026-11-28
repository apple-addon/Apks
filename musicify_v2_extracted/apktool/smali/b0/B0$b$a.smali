.class public final Lb0/B0$b$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb0/B0$b;->invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1"
    f = "CoreTextField.kt"
    l = {}
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Li1/E;

.field public final synthetic c:Lb0/m1;

.field public final synthetic d:Lp0/p0;


# direct methods
.method public constructor <init>(Li1/E;Lb0/m1;Lp0/p0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/E;",
            "Lb0/m1;",
            "Lp0/p0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lb0/B0$b$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb0/B0$b$a;->b:Li1/E;

    .line 2
    .line 3
    iput-object p2, p0, Lb0/B0$b$a;->c:Lb0/m1;

    .line 4
    .line 5
    iput-object p3, p0, Lb0/B0$b$a;->d:Lp0/p0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lb0/B0$b$a;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/B0$b$a;->c:Lb0/m1;

    .line 4
    .line 5
    iget-object v2, p0, Lb0/B0$b$a;->d:Lp0/p0;

    .line 6
    .line 7
    iget-object p0, p0, Lb0/B0$b$a;->b:Li1/E;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lb0/B0$b$a;-><init>(Li1/E;Lb0/m1;Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lb0/B0$b$a;->a:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lb0/B0$b$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lb0/B0$b$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lb0/B0$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Lb0/B0$b$a;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 11
    .line 12
    new-instance v1, Lb0/B0$b$a$a;

    .line 13
    .line 14
    iget-object v2, p0, Lb0/B0$b$a;->b:Li1/E;

    .line 15
    .line 16
    iget-object v3, p0, Lb0/B0$b$a;->c:Lb0/m1;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v1, v2, v3, v4}, Lb0/B0$b$a$a;-><init>(Li1/E;Lb0/m1;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    invoke-static {p1, v4, v0, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    new-instance v1, Lb0/B0$b$a$b;

    .line 27
    .line 28
    iget-object p0, p0, Lb0/B0$b$a;->d:Lp0/p0;

    .line 29
    .line 30
    invoke-direct {v1, v2, p0, v4}, Lb0/B0$b$a$b;-><init>(Li1/E;Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1, v4, v0, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
