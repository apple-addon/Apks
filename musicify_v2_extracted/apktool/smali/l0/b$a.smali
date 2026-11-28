.class public final Ll0/b$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll0/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "*>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1"
    f = "LegacyPlatformTextInputServiceAdapter.android.kt"
    l = {
        0x95
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lp1/U0;

.field public final synthetic d:Ll0/a;

.field public final synthetic e:Ll0/c;

.field public final synthetic f:Ll0/w0;


# direct methods
.method public constructor <init>(Lp1/U0;Ll0/a;Ll0/c;Ll0/w0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll0/b$a;->c:Lp1/U0;

    .line 2
    .line 3
    iput-object p2, p0, Ll0/b$a;->d:Ll0/a;

    .line 4
    .line 5
    iput-object p3, p0, Ll0/b$a;->e:Ll0/c;

    .line 6
    .line 7
    iput-object p4, p0, Ll0/b$a;->f:Ll0/w0;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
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
    new-instance v0, Ll0/b$a;

    .line 2
    .line 3
    iget-object v1, p0, Ll0/b$a;->c:Lp1/U0;

    .line 4
    .line 5
    iget-object v2, p0, Ll0/b$a;->d:Ll0/a;

    .line 6
    .line 7
    iget-object v3, p0, Ll0/b$a;->e:Ll0/c;

    .line 8
    .line 9
    iget-object v4, p0, Ll0/b$a;->f:Ll0/w0;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Ll0/b$a;-><init>(Lp1/U0;Ll0/a;Ll0/c;Ll0/w0;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Ll0/b$a;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Ll0/b$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ll0/b$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ll0/b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Ll0/b$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, Ll0/b$a;->e:Ll0/c;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-eq v1, v3, :cond_0

    .line 12
    .line 13
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0

    .line 21
    :cond_0
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Ll0/b$a;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, LNj/G;

    .line 33
    .line 34
    sget-object v1, Ll0/B0;->a:Ll0/B0$a;

    .line 35
    .line 36
    iget-object v5, p0, Ll0/b$a;->c:Lp1/U0;

    .line 37
    .line 38
    invoke-interface {v5}, Lp1/U0;->getView()Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    new-instance v1, Ll0/t0;

    .line 46
    .line 47
    invoke-direct {v1, v6}, Ll0/t0;-><init>(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    new-instance v6, Ll0/C0;

    .line 51
    .line 52
    invoke-interface {v5}, Lp1/U0;->getView()Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    new-instance v8, Ll0/b$a$b;

    .line 57
    .line 58
    iget-object v9, p0, Ll0/b$a;->f:Ll0/w0;

    .line 59
    .line 60
    invoke-direct {v8, v9}, Ll0/b$a$b;-><init>(Ll0/w0;)V

    .line 61
    .line 62
    .line 63
    invoke-direct {v6, v7, v8, v1}, Ll0/C0;-><init>(Landroid/view/View;Ll0/b$a$b;Ll0/t0;)V

    .line 64
    .line 65
    .line 66
    sget-boolean v7, Lj0/d;->a:Z

    .line 67
    .line 68
    if-eqz v7, :cond_2

    .line 69
    .line 70
    new-instance v7, Ll0/b$a$a;

    .line 71
    .line 72
    invoke-direct {v7, v4, v1, v2}, Ll0/b$a$a;-><init>(Ll0/c;Ll0/t0;Lkotlin/coroutines/Continuation;)V

    .line 73
    .line 74
    .line 75
    const/4 v1, 0x3

    .line 76
    invoke-static {p1, v2, v2, v7, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 77
    .line 78
    .line 79
    :cond_2
    iget-object p1, p0, Ll0/b$a;->d:Ll0/a;

    .line 80
    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    invoke-virtual {p1, v6}, Ll0/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    :cond_3
    iput-object v6, v4, Ll0/c;->c:Ll0/C0;

    .line 87
    .line 88
    :try_start_1
    iput v3, p0, Ll0/b$a;->a:I

    .line 89
    .line 90
    invoke-interface {v5, v6, p0}, Lp1/U0;->a(Lp1/P0;Lgi/c;)Lfi/a;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-ne p0, v0, :cond_4

    .line 95
    .line 96
    return-object v0

    .line 97
    :cond_4
    :goto_0
    new-instance p0, Lai/h;

    .line 98
    .line 99
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 100
    .line 101
    .line 102
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    :goto_1
    iput-object v2, v4, Ll0/c;->c:Ll0/C0;

    .line 104
    .line 105
    throw p0
.end method
