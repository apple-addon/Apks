.class public final Lp0/W$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp0/W;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "LU0/c;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LNj/G;


# direct methods
.method public constructor <init>(LI/c;LNj/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/c<",
            "LU0/c;",
            "LI/p;",
            ">;",
            "LNj/G;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/W$a;->a:LI/c;

    .line 5
    .line 6
    iput-object p2, p0, Lp0/W$a;->b:LNj/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LU0/c;

    .line 2
    .line 3
    iget-wide v0, p1, LU0/c;->a:J

    .line 4
    .line 5
    iget-object p1, p0, Lp0/W$a;->a:LI/c;

    .line 6
    .line 7
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, LU0/c;

    .line 12
    .line 13
    iget-wide v2, v2, LU0/c;->a:J

    .line 14
    .line 15
    const-wide v4, 0x7fffffff7fffffffL

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    and-long/2addr v2, v4

    .line 21
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    cmp-long v2, v2, v6

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    and-long v2, v0, v4

    .line 31
    .line 32
    cmp-long v2, v2, v6

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, LU0/c;

    .line 41
    .line 42
    iget-wide v2, v2, LU0/c;->a:J

    .line 43
    .line 44
    const-wide v4, 0xffffffffL

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    and-long/2addr v2, v4

    .line 50
    long-to-int v2, v2

    .line 51
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    and-long v3, v0, v4

    .line 56
    .line 57
    long-to-int v3, v3

    .line 58
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    cmpg-float v2, v2, v3

    .line 63
    .line 64
    if-nez v2, :cond_0

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    new-instance p2, Lp0/V;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    invoke-direct {p2, p1, v0, v1, v2}, Lp0/V;-><init>(LI/c;JLkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, p0, Lp0/W$a;->b:LNj/G;

    .line 74
    .line 75
    const/4 p1, 0x3

    .line 76
    invoke-static {p0, v2, v2, p2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 77
    .line 78
    .line 79
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    :cond_1
    :goto_0
    new-instance p0, LU0/c;

    .line 83
    .line 84
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p0, p2}, LI/c;->e(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 92
    .line 93
    if-ne p0, p1, :cond_2

    .line 94
    .line 95
    return-object p0

    .line 96
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0
.end method
