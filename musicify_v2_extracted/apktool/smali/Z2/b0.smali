.class public final LZ2/b0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lj3/t;",
        "Lkotlin/coroutines/Continuation<",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.glance.appwidget.GlanceAppWidget$getOrCreateAppWidgetSession$2"
    f = "GlanceAppWidget.kt"
    l = {
        0xee,
        0xf0,
        0xf3
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Z

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Landroid/content/Context;

.field public final synthetic e:LZ2/i;

.field public final synthetic f:LZ2/f0;

.field public final synthetic g:Landroid/os/Bundle;

.field public final synthetic h:Lgi/i;


# direct methods
.method public constructor <init>(Landroid/content/Context;LZ2/i;LZ2/f0;Landroid/os/Bundle;Loi/r;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LZ2/i;",
            "LZ2/f0;",
            "Landroid/os/Bundle;",
            "Loi/r<",
            "-",
            "Lj3/t;",
            "-",
            "LZ2/l;",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LZ2/b0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ2/b0;->d:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, LZ2/b0;->e:LZ2/i;

    .line 4
    .line 5
    iput-object p3, p0, LZ2/b0;->f:LZ2/f0;

    .line 6
    .line 7
    iput-object p4, p0, LZ2/b0;->g:Landroid/os/Bundle;

    .line 8
    .line 9
    check-cast p5, Lgi/i;

    .line 10
    .line 11
    iput-object p5, p0, LZ2/b0;->h:Lgi/i;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    new-instance v0, LZ2/b0;

    .line 2
    .line 3
    iget-object v5, p0, LZ2/b0;->h:Lgi/i;

    .line 4
    .line 5
    iget-object v2, p0, LZ2/b0;->e:LZ2/i;

    .line 6
    .line 7
    iget-object v3, p0, LZ2/b0;->f:LZ2/f0;

    .line 8
    .line 9
    iget-object v1, p0, LZ2/b0;->d:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v4, p0, LZ2/b0;->g:Landroid/os/Bundle;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LZ2/b0;-><init>(Landroid/content/Context;LZ2/i;LZ2/f0;Landroid/os/Bundle;Loi/r;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, LZ2/b0;->c:Ljava/lang/Object;

    .line 18
    .line 19
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lj3/t;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LZ2/b0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LZ2/b0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LZ2/b0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LZ2/b0;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LZ2/b0;->e:LZ2/i;

    .line 6
    .line 7
    iget-object v3, p0, LZ2/b0;->d:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x2

    .line 11
    const/4 v6, 0x1

    .line 12
    if-eqz v1, :cond_3

    .line 13
    .line 14
    if-eq v1, v6, :cond_2

    .line 15
    .line 16
    if-eq v1, v5, :cond_1

    .line 17
    .line 18
    if-ne v1, v4, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    iget-boolean v1, p0, LZ2/b0;->a:Z

    .line 33
    .line 34
    iget-object v3, p0, LZ2/b0;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Lj3/t;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    iget-object v1, p0, LZ2/b0;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Lj3/t;

    .line 45
    .line 46
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, LZ2/b0;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Lj3/t;

    .line 56
    .line 57
    iget v1, v2, LZ2/i;->a:I

    .line 58
    .line 59
    invoke-static {v1}, LZ2/u;->a(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-object p1, p0, LZ2/b0;->c:Ljava/lang/Object;

    .line 64
    .line 65
    iput v6, p0, LZ2/b0;->b:I

    .line 66
    .line 67
    invoke-interface {p1, v3, v1, p0}, Lj3/t;->c(Landroid/content/Context;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-ne v1, v0, :cond_4

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    move-object v9, v1

    .line 75
    move-object v1, p1

    .line 76
    move-object p1, v9

    .line 77
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-nez p1, :cond_6

    .line 84
    .line 85
    iget-object v6, p0, LZ2/b0;->f:LZ2/f0;

    .line 86
    .line 87
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    new-instance v7, LZ2/l;

    .line 91
    .line 92
    iget-object v8, p0, LZ2/b0;->g:Landroid/os/Bundle;

    .line 93
    .line 94
    invoke-direct {v7, v6, v2, v8}, LZ2/l;-><init>(LZ2/f0;LZ2/i;Landroid/os/Bundle;)V

    .line 95
    .line 96
    .line 97
    iput-object v1, p0, LZ2/b0;->c:Ljava/lang/Object;

    .line 98
    .line 99
    iput-boolean p1, p0, LZ2/b0;->a:Z

    .line 100
    .line 101
    iput v5, p0, LZ2/b0;->b:I

    .line 102
    .line 103
    invoke-interface {v1, v3, v7, p0}, Lj3/t;->e(Landroid/content/Context;LZ2/l;Lgi/c;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    if-ne v3, v0, :cond_5

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    move-object v3, v1

    .line 111
    move v1, p1

    .line 112
    :goto_1
    move p1, v1

    .line 113
    move-object v1, v3

    .line 114
    :cond_6
    iget v2, v2, LZ2/i;->a:I

    .line 115
    .line 116
    invoke-static {v2}, LZ2/u;->a(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-interface {v1, v2}, Lj3/t;->d(Ljava/lang/String;)Lj3/j;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    const-string v3, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"

    .line 125
    .line 126
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    check-cast v2, LZ2/l;

    .line 130
    .line 131
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    const/4 v3, 0x0

    .line 136
    iput-object v3, p0, LZ2/b0;->c:Ljava/lang/Object;

    .line 137
    .line 138
    iput v4, p0, LZ2/b0;->b:I

    .line 139
    .line 140
    iget-object v3, p0, LZ2/b0;->h:Lgi/i;

    .line 141
    .line 142
    invoke-interface {v3, v1, v2, p1, p0}, Loi/r;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    if-ne p0, v0, :cond_7

    .line 147
    .line 148
    :goto_2
    return-object v0

    .line 149
    :cond_7
    return-object p0
.end method
