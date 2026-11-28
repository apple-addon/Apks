.class public final LE7/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/l;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/h;


# direct methods
.method public constructor <init>(LQj/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE7/k;->a:LQj/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, LE7/k$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LE7/k$a;

    .line 7
    .line 8
    iget v1, v0, LE7/k$a;->b:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LE7/k$a;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LE7/k$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LE7/k$a;-><init>(LE7/k;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LE7/k$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LE7/k$a;->b:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    check-cast p1, Landroidx/paging/W;

    .line 52
    .line 53
    new-instance p2, LE7/n;

    .line 54
    .line 55
    const/4 v2, 0x2

    .line 56
    const/4 v4, 0x0

    .line 57
    invoke-direct {p2, v2, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 58
    .line 59
    .line 60
    const-string v2, "<this>"

    .line 61
    .line 62
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance v2, LT4/e0;

    .line 66
    .line 67
    iget-object v5, p1, Landroidx/paging/W;->a:LQj/g;

    .line 68
    .line 69
    invoke-direct {v2, v5, p2}, LT4/e0;-><init>(LQj/g;LE7/n;)V

    .line 70
    .line 71
    .line 72
    iget-object p2, p1, Landroidx/paging/W;->b:Landroidx/paging/F$c;

    .line 73
    .line 74
    const-string v5, "uiReceiver"

    .line 75
    .line 76
    invoke-static {p2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p1, Landroidx/paging/W;->c:Landroidx/paging/F$b;

    .line 80
    .line 81
    const-string v5, "hintReceiver"

    .line 82
    .line 83
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string v5, "cachedPageEvent"

    .line 87
    .line 88
    sget-object v6, LT4/c0;->a:LT4/c0;

    .line 89
    .line 90
    invoke-static {v6, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v5, LE7/o;

    .line 94
    .line 95
    const/4 v7, 0x3

    .line 96
    invoke-direct {v5, v7, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 97
    .line 98
    .line 99
    sget-object v7, LT4/y0;->FULLY_COMPLETE:LT4/y0;

    .line 100
    .line 101
    const-string v8, "terminalSeparatorType"

    .line 102
    .line 103
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    new-instance v8, Landroidx/paging/W;

    .line 107
    .line 108
    new-instance v9, Landroidx/paging/i0;

    .line 109
    .line 110
    new-instance v10, LT4/m0;

    .line 111
    .line 112
    invoke-direct {v10, v5, v4}, LT4/m0;-><init>(LE7/o;Lkotlin/coroutines/Continuation;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {v9, v7, v10}, Landroidx/paging/i0;-><init>(LT4/y0;LT4/m0;)V

    .line 116
    .line 117
    .line 118
    new-instance v4, LT4/l0;

    .line 119
    .line 120
    invoke-direct {v4, v2, v9}, LT4/l0;-><init>(LQj/g;Landroidx/paging/i0;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {v8, v4, p2, p1, v6}, Landroidx/paging/W;-><init>(LQj/g;Landroidx/paging/F$c;Landroidx/paging/F$b;Loi/a;)V

    .line 124
    .line 125
    .line 126
    iput v3, v0, LE7/k$a;->b:I

    .line 127
    .line 128
    iget-object p0, p0, LE7/k;->a:LQj/h;

    .line 129
    .line 130
    invoke-interface {p0, v8, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-ne p0, v1, :cond_3

    .line 135
    .line 136
    return-object v1

    .line 137
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0
.end method
