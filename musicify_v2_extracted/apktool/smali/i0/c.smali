.class public final Li0/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Li0/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li0/c$a;
    }
.end annotation


# instance fields
.field public final a:LH0/h;

.field public final b:LK/Q0;

.field public final c:Lz0/C0;


# direct methods
.method public constructor <init>(LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li0/c;->a:LH0/h;

    .line 5
    .line 6
    new-instance p1, LK/Q0;

    .line 7
    .line 8
    invoke-direct {p1}, LK/Q0;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Li0/c;->b:LK/Q0;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Li0/c;->c:Lz0/C0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(Li0/h;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Li0/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Li0/c$a;-><init>(Li0/h;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Li0/d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p1, p0, v0, v1}, Li0/d;-><init>(Li0/c;Li0/c$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, LK/O0;->Default:LK/O0;

    .line 13
    .line 14
    iget-object p0, p0, Li0/c;->b:LK/Q0;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v2, LK/R0;

    .line 20
    .line 21
    invoke-direct {v2, v0, p0, p1, v1}, LK/R0;-><init>(LK/O0;LK/Q0;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v2, p2}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 29
    .line 30
    if-ne p0, p1, :cond_0

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method

.method public final b(Loi/a;Lz0/n;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+",
            "Lm1/A;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x2b25d11e

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    const/16 p2, 0x20

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 p2, 0x10

    .line 18
    .line 19
    :goto_0
    or-int/2addr p2, p3

    .line 20
    and-int/lit8 v0, p2, 0x13

    .line 21
    .line 22
    const/16 v1, 0x12

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    move v0, v2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_1
    and-int/2addr p2, v2

    .line 31
    invoke-virtual {v5, p2, v0}, Lz0/q;->s(IZ)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    iget-object p2, p0, Li0/c;->c:Lz0/C0;

    .line 38
    .line 39
    invoke-virtual {p2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    move-object v2, p2

    .line 44
    check-cast v2, Li0/c$a;

    .line 45
    .line 46
    if-nez v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-eqz p2, :cond_4

    .line 53
    .line 54
    new-instance v0, Li0/a;

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-direct {v0, p0, p1, p3, v1}, Li0/a;-><init>(Ljava/lang/Object;Lai/f;II)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    const/16 p2, 0x180

    .line 64
    .line 65
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    iget-object v1, p0, Li0/c;->a:LH0/h;

    .line 70
    .line 71
    iget-object v3, v2, Li0/c$a;->a:Li0/h;

    .line 72
    .line 73
    move-object v4, p1

    .line 74
    invoke-virtual/range {v1 .. v6}, LH0/h;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    move-object v4, p1

    .line 79
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 80
    .line 81
    .line 82
    :goto_2
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    new-instance p2, Li0/b;

    .line 89
    .line 90
    const/4 v0, 0x0

    .line 91
    invoke-direct {p2, p3, v0, p0, v4}, Li0/b;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iput-object p2, p1, Lz0/S0;->d:Loi/p;

    .line 95
    .line 96
    :cond_4
    return-void
.end method
