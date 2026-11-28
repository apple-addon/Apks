.class public final LO/e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/r<",
        "LO/b;",
        "LO/Y<",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4"
    f = "AnchoredDraggable.kt"
    l = {
        0x543
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LO/b;

.field public synthetic c:LO/Y;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LO/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO/p<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LI/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LO/p;LI/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/p<",
            "Ljava/lang/Object;",
            ">;",
            "LI/l<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/e;->e:LO/p;

    .line 2
    .line 3
    iput-object p2, p0, LO/e;->f:LI/l;

    .line 4
    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LO/b;

    .line 2
    .line 3
    check-cast p2, LO/Y;

    .line 4
    .line 5
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance v0, LO/e;

    .line 8
    .line 9
    iget-object v1, p0, LO/e;->e:LO/p;

    .line 10
    .line 11
    iget-object p0, p0, LO/e;->f:LI/l;

    .line 12
    .line 13
    invoke-direct {v0, v1, p0, p4}, LO/e;-><init>(LO/p;LI/l;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v0, LO/e;->b:LO/b;

    .line 17
    .line 18
    iput-object p2, v0, LO/e;->c:LO/Y;

    .line 19
    .line 20
    iput-object p3, v0, LO/e;->d:Ljava/lang/Object;

    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, LO/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/e;->a:I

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
    iget-object v3, p0, LO/e;->b:LO/b;

    .line 26
    .line 27
    iget-object v4, p0, LO/e;->c:LO/Y;

    .line 28
    .line 29
    iget-object v5, p0, LO/e;->d:Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v1, p0, LO/e;->e:LO/p;

    .line 32
    .line 33
    iget-object p1, v1, LO/p;->k:Lz0/z0;

    .line 34
    .line 35
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/4 v6, 0x0

    .line 40
    iput-object v6, p0, LO/e;->b:LO/b;

    .line 41
    .line 42
    iput-object v6, p0, LO/e;->c:LO/Y;

    .line 43
    .line 44
    iput v2, p0, LO/e;->a:I

    .line 45
    .line 46
    iget-object v6, p0, LO/e;->f:LI/l;

    .line 47
    .line 48
    move-object v7, p0

    .line 49
    move v2, p1

    .line 50
    invoke-static/range {v1 .. v7}, LO/k;->a(LO/p;FLO/b;LO/Y;Ljava/lang/Object;LI/l;Lgi/i;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-ne p0, v0, :cond_2

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0
.end method
