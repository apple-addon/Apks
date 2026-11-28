.class public final Lp0/o0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1"
    f = "TextFieldSelectionManager.kt"
    l = {
        0x237
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lp0/s;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:J

.field public final synthetic e:Lz1/W;

.field public final synthetic f:Lp0/p0;

.field public final synthetic g:LE1/B;


# direct methods
.method public constructor <init>(Lp0/s;Ljava/lang/String;JLz1/W;Lp0/p0;LE1/B;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/s;",
            "Ljava/lang/String;",
            "J",
            "Lz1/W;",
            "Lp0/p0;",
            "LE1/B;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lp0/o0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp0/o0;->b:Lp0/s;

    .line 2
    .line 3
    iput-object p2, p0, Lp0/o0;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-wide p3, p0, Lp0/o0;->d:J

    .line 6
    .line 7
    iput-object p5, p0, Lp0/o0;->e:Lz1/W;

    .line 8
    .line 9
    iput-object p6, p0, Lp0/o0;->f:Lp0/p0;

    .line 10
    .line 11
    iput-object p7, p0, Lp0/o0;->g:LE1/B;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lp0/o0;

    .line 2
    .line 3
    iget-object v6, p0, Lp0/o0;->f:Lp0/p0;

    .line 4
    .line 5
    iget-object v7, p0, Lp0/o0;->g:LE1/B;

    .line 6
    .line 7
    iget-object v1, p0, Lp0/o0;->b:Lp0/s;

    .line 8
    .line 9
    iget-object v2, p0, Lp0/o0;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v3, p0, Lp0/o0;->d:J

    .line 12
    .line 13
    iget-object v5, p0, Lp0/o0;->e:Lz1/W;

    .line 14
    .line 15
    move-object v8, p2

    .line 16
    invoke-direct/range {v0 .. v8}, Lp0/o0;-><init>(Lp0/s;Ljava/lang/String;JLz1/W;Lp0/p0;LE1/B;Lkotlin/coroutines/Continuation;)V

    .line 17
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
    invoke-virtual {p0, p1, p2}, Lp0/o0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp0/o0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp0/o0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lp0/o0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lp0/o0;->c:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iput v3, p0, Lp0/o0;->a:I

    .line 28
    .line 29
    iget-object p1, p0, Lp0/o0;->b:Lp0/s;

    .line 30
    .line 31
    iget-wide v3, p0, Lp0/o0;->d:J

    .line 32
    .line 33
    invoke-interface {p1, v2, v3, v4, p0}, Lp0/s;->b(Ljava/lang/CharSequence;JLgi/i;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Lz1/W;

    .line 41
    .line 42
    if-eqz p1, :cond_4

    .line 43
    .line 44
    iget-wide v0, p1, Lz1/W;->a:J

    .line 45
    .line 46
    const/16 p1, 0x20

    .line 47
    .line 48
    shr-long v3, v0, p1

    .line 49
    .line 50
    long-to-int p1, v3

    .line 51
    iget-object v3, p0, Lp0/o0;->g:LE1/B;

    .line 52
    .line 53
    invoke-interface {v3, p1}, LE1/B;->a(I)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    const-wide v4, 0xffffffffL

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    and-long/2addr v0, v4

    .line 63
    long-to-int v0, v0

    .line 64
    invoke-interface {v3, v0}, LE1/B;->a(I)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-static {p1, v0}, LNj/u0;->d(II)J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    iget-object p1, p0, Lp0/o0;->e:Lz1/W;

    .line 73
    .line 74
    invoke-static {v0, v1, p1}, Lz1/W;->b(JLjava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_3

    .line 79
    .line 80
    iget-object p0, p0, Lp0/o0;->f:Lp0/p0;

    .line 81
    .line 82
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-object p1, p1, LE1/L;->a:Lz1/c;

    .line 87
    .line 88
    iget-object p1, p1, Lz1/c;->b:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_3

    .line 95
    .line 96
    iget-object p1, p0, Lp0/p0;->b:LE1/B;

    .line 97
    .line 98
    if-ne v3, p1, :cond_3

    .line 99
    .line 100
    iget-object p1, p0, Lp0/p0;->c:Loi/l;

    .line 101
    .line 102
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    iget-object v2, v2, LE1/L;->a:Lz1/c;

    .line 107
    .line 108
    invoke-static {v2, v0, v1}, Lp0/p0;->e(Lz1/c;J)LE1/L;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-interface {p1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    new-instance p1, Lz1/W;

    .line 116
    .line 117
    invoke-direct {p1, v0, v1}, Lz1/W;-><init>(J)V

    .line 118
    .line 119
    .line 120
    iput-object p1, p0, Lp0/p0;->x:Lz1/W;

    .line 121
    .line 122
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0
.end method
