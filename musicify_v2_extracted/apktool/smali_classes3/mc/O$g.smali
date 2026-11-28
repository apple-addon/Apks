.class public final Lmc/O$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lmc/O;->p(Landroid/content/Context;)V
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
    c = "com.apple.android.music.widget.WidgetHelper$resetWidgetCaches$1"
    f = "WidgetHelper.kt"
    l = {
        0x13d,
        0x13f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/util/Iterator;

.field public c:Ljava/util/Iterator;

.field public d:I

.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "LZ2/f0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic f:Landroid/content/Context;


# direct methods
.method public constructor <init>(Ljava/util/List;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Class<",
            "+",
            "LZ2/f0;",
            ">;>;",
            "Landroid/content/Context;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lmc/O$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lmc/O$g;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lmc/O$g;->f:Landroid/content/Context;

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
    .locals 1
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
    new-instance p1, Lmc/O$g;

    .line 2
    .line 3
    iget-object v0, p0, Lmc/O$g;->e:Ljava/util/List;

    .line 4
    .line 5
    iget-object p0, p0, Lmc/O$g;->f:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lmc/O$g;-><init>(Ljava/util/List;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lmc/O$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmc/O$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmc/O$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lmc/O$g;->d:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x2

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v3, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lmc/O$g;->c:Ljava/util/Iterator;

    .line 15
    .line 16
    iget-object v5, p0, Lmc/O$g;->b:Ljava/util/Iterator;

    .line 17
    .line 18
    iget-object v6, p0, Lmc/O$g;->a:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    move-object p1, v5

    .line 24
    move-object v5, v6

    .line 25
    goto :goto_1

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
    iget-object v1, p0, Lmc/O$g;->b:Ljava/util/Iterator;

    .line 35
    .line 36
    iget-object v5, p0, Lmc/O$g;->a:Landroid/content/Context;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lmc/O$g;->e:Ljava/util/List;

    .line 46
    .line 47
    check-cast p1, Ljava/lang/Iterable;

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget-object v1, p0, Lmc/O$g;->f:Landroid/content/Context;

    .line 54
    .line 55
    move-object v5, v1

    .line 56
    :cond_3
    move-object v1, p1

    .line 57
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_6

    .line 62
    .line 63
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Ljava/lang/Class;

    .line 68
    .line 69
    new-instance v6, LZ2/j0;

    .line 70
    .line 71
    invoke-direct {v6, v5}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 72
    .line 73
    .line 74
    iput-object v5, p0, Lmc/O$g;->a:Landroid/content/Context;

    .line 75
    .line 76
    iput-object v1, p0, Lmc/O$g;->b:Ljava/util/Iterator;

    .line 77
    .line 78
    iput-object v2, p0, Lmc/O$g;->c:Ljava/util/Iterator;

    .line 79
    .line 80
    iput v3, p0, Lmc/O$g;->d:I

    .line 81
    .line 82
    invoke-virtual {v6, p1, p0}, LZ2/j0;->d(Ljava/lang/Class;Lgi/c;)Ljava/io/Serializable;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v0, :cond_4

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 90
    .line 91
    check-cast p1, Ljava/lang/Iterable;

    .line 92
    .line 93
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    move-object v8, v1

    .line 98
    move-object v1, p1

    .line 99
    move-object p1, v8

    .line 100
    :cond_5
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_3

    .line 105
    .line 106
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    check-cast v6, LX2/r;

    .line 111
    .line 112
    new-instance v7, Lmc/O$g$a;

    .line 113
    .line 114
    invoke-direct {v7, v4, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 115
    .line 116
    .line 117
    iput-object v5, p0, Lmc/O$g;->a:Landroid/content/Context;

    .line 118
    .line 119
    iput-object p1, p0, Lmc/O$g;->b:Ljava/util/Iterator;

    .line 120
    .line 121
    iput-object v1, p0, Lmc/O$g;->c:Ljava/util/Iterator;

    .line 122
    .line 123
    iput v4, p0, Lmc/O$g;->d:I

    .line 124
    .line 125
    invoke-static {v5, v6, v7, p0}, Lni/a;->l(Landroid/content/Context;LX2/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    if-ne v6, v0, :cond_5

    .line 130
    .line 131
    :goto_2
    return-object v0

    .line 132
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0
.end method
