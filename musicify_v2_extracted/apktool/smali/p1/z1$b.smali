.class public final Lp1/z1$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp1/z1;->i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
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
    c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1"
    f = "WindowRecomposer.android.kt"
    l = {
        0x185
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lp1/K0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/U0;

.field public final synthetic e:Landroidx/lifecycle/C;

.field public final synthetic f:Lp1/z1;

.field public final synthetic g:Landroid/view/View;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lz0/U0;Landroidx/lifecycle/C;Lp1/z1;Landroid/view/View;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Lp1/K0;",
            ">;",
            "Lz0/U0;",
            "Landroidx/lifecycle/C;",
            "Lp1/z1;",
            "Landroid/view/View;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lp1/z1$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp1/z1$b;->c:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/z1$b;->d:Lz0/U0;

    .line 4
    .line 5
    iput-object p3, p0, Lp1/z1$b;->e:Landroidx/lifecycle/C;

    .line 6
    .line 7
    iput-object p4, p0, Lp1/z1$b;->f:Lp1/z1;

    .line 8
    .line 9
    iput-object p5, p0, Lp1/z1$b;->g:Landroid/view/View;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    new-instance v0, Lp1/z1$b;

    .line 2
    .line 3
    iget-object v4, p0, Lp1/z1$b;->f:Lp1/z1;

    .line 4
    .line 5
    iget-object v5, p0, Lp1/z1$b;->g:Landroid/view/View;

    .line 6
    .line 7
    iget-object v1, p0, Lp1/z1$b;->c:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iget-object v2, p0, Lp1/z1$b;->d:Lz0/U0;

    .line 10
    .line 11
    iget-object v3, p0, Lp1/z1$b;->e:Landroidx/lifecycle/C;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lp1/z1$b;-><init>(Lkotlin/jvm/internal/F;Lz0/U0;Landroidx/lifecycle/C;Lp1/z1;Landroid/view/View;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lp1/z1$b;->b:Ljava/lang/Object;

    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lp1/z1$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp1/z1$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp1/z1$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lp1/z1$b;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lp1/z1$b;->e:Landroidx/lifecycle/C;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, p0, Lp1/z1$b;->f:Lp1/z1;

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v5, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lp1/z1$b;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, LNj/r0;

    .line 18
    .line 19
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_3

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto/16 :goto_5

    .line 25
    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lp1/z1$b;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, LNj/G;

    .line 40
    .line 41
    :try_start_1
    iget-object v1, p0, Lp1/z1$b;->c:Lkotlin/jvm/internal/F;

    .line 42
    .line 43
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, Lp1/K0;

    .line 46
    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    iget-object v6, p0, Lp1/z1$b;->g:Landroid/view/View;

    .line 50
    .line 51
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-static {v6}, Lp1/C1;->a(Landroid/content/Context;)LQj/x0;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-interface {v6}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    check-cast v7, Ljava/lang/Number;

    .line 68
    .line 69
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 70
    .line 71
    .line 72
    move-result v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 73
    :try_start_2
    iget-object v8, v1, Lp1/K0;->a:Lz0/z0;

    .line 74
    .line 75
    invoke-virtual {v8, v7}, Lz0/p1;->o(F)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 76
    .line 77
    .line 78
    :try_start_3
    new-instance v7, Lp1/z1$b$a;

    .line 79
    .line 80
    invoke-direct {v7, v6, v1, v3}, Lp1/z1$b$a;-><init>(LQj/x0;Lp1/K0;Lkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    const/4 v1, 0x3

    .line 84
    invoke-static {p1, v3, v3, v7, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 85
    .line 86
    .line 87
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 88
    goto :goto_2

    .line 89
    :catchall_1
    move-exception p1

    .line 90
    :goto_0
    move-object p0, v3

    .line 91
    goto :goto_5

    .line 92
    :goto_1
    move-object p1, p0

    .line 93
    goto :goto_0

    .line 94
    :catchall_2
    move-exception p0

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move-object p1, v3

    .line 97
    :goto_2
    :try_start_4
    iget-object v1, p0, Lp1/z1$b;->d:Lz0/U0;

    .line 98
    .line 99
    iput-object p1, p0, Lp1/z1$b;->b:Ljava/lang/Object;

    .line 100
    .line 101
    iput v5, p0, Lp1/z1$b;->a:I

    .line 102
    .line 103
    invoke-virtual {v1, p0}, Lz0/U0;->P(Lgi/i;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 107
    if-ne p0, v0, :cond_3

    .line 108
    .line 109
    return-object v0

    .line 110
    :cond_3
    move-object p0, p1

    .line 111
    :goto_3
    if-eqz p0, :cond_4

    .line 112
    .line 113
    invoke-interface {p0, v3}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 114
    .line 115
    .line 116
    :cond_4
    invoke-interface {v2}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {p0, v4}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0

    .line 126
    :goto_4
    move-object v9, p1

    .line 127
    move-object p1, p0

    .line 128
    move-object p0, v9

    .line 129
    goto :goto_5

    .line 130
    :catchall_3
    move-exception p0

    .line 131
    goto :goto_4

    .line 132
    :goto_5
    if-eqz p0, :cond_5

    .line 133
    .line 134
    invoke-interface {p0, v3}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 135
    .line 136
    .line 137
    :cond_5
    invoke-interface {v2}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {p0, v4}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 142
    .line 143
    .line 144
    throw p1
.end method
