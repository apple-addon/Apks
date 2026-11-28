.class public final LWb/y$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWb/y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState$animateTo$2$job$1"
    f = "SwipeActionsState.kt"
    l = {
        0x1aa,
        0x1ac
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LWb/A;

.field public final synthetic c:F

.field public final synthetic d:F


# direct methods
.method public constructor <init>(LWb/A;FFLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWb/A;",
            "FF",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LWb/y$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWb/y$a;->b:LWb/A;

    .line 2
    .line 3
    iput p2, p0, LWb/y$a;->c:F

    .line 4
    .line 5
    iput p3, p0, LWb/y$a;->d:F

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
    new-instance p1, LWb/y$a;

    .line 2
    .line 3
    iget v0, p0, LWb/y$a;->c:F

    .line 4
    .line 5
    iget v1, p0, LWb/y$a;->d:F

    .line 6
    .line 7
    iget-object p0, p0, LWb/y$a;->b:LWb/A;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LWb/y$a;-><init>(LWb/A;FFLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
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
    invoke-virtual {p0, p1, p2}, LWb/y$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LWb/y$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LWb/y$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LWb/y$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, LWb/y$a;->b:LWb/A;

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, v4, LWb/A;->l:LI/c;

    .line 35
    .line 36
    iget-object v1, v4, LWb/A;->e:Lz0/z0;

    .line 37
    .line 38
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    new-instance v5, Ljava/lang/Float;

    .line 43
    .line 44
    invoke-direct {v5, v1}, Ljava/lang/Float;-><init>(F)V

    .line 45
    .line 46
    .line 47
    iput v3, p0, LWb/y$a;->a:I

    .line 48
    .line 49
    invoke-virtual {p1, v5, p0}, LI/c;->e(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    :goto_0
    iget-object v5, v4, LWb/A;->l:LI/c;

    .line 57
    .line 58
    new-instance v6, Ljava/lang/Float;

    .line 59
    .line 60
    iget p1, p0, LWb/y$a;->c:F

    .line 61
    .line 62
    invoke-direct {v6, p1}, Ljava/lang/Float;-><init>(F)V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    const/4 v1, 0x0

    .line 67
    iget v3, p0, LWb/y$a;->d:F

    .line 68
    .line 69
    const/4 v7, 0x5

    .line 70
    invoke-static {p1, v3, v1, v7}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    new-instance v8, LG7/f;

    .line 75
    .line 76
    const/4 p1, 0x1

    .line 77
    invoke-direct {v8, v4, p1}, LG7/f;-><init>(Ljava/lang/Object;I)V

    .line 78
    .line 79
    .line 80
    iput v2, p0, LWb/y$a;->a:I

    .line 81
    .line 82
    const/4 v10, 0x4

    .line 83
    move-object v9, p0

    .line 84
    invoke-static/range {v5 .. v10}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    if-ne p0, v0, :cond_4

    .line 89
    .line 90
    :goto_1
    return-object v0

    .line 91
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0
.end method
