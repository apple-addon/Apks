.class public final Lm0/i$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm0/i$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lm0/i;

.field public final synthetic b:LNj/G;


# direct methods
.method public constructor <init>(Lm0/i;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/i$a$a;->a:Lm0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/i$a$a;->b:LNj/G;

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
    iget-object p1, p0, Lm0/i$a$a;->a:Lm0/i;

    .line 6
    .line 7
    iget-object v2, p1, Lm0/i;->X:LI/c;

    .line 8
    .line 9
    invoke-virtual {v2}, LI/c;->d()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, LU0/c;

    .line 14
    .line 15
    iget-wide v2, v2, LU0/c;->a:J

    .line 16
    .line 17
    const-wide v4, 0x7fffffff7fffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v2, v4

    .line 23
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    cmp-long v2, v2, v6

    .line 29
    .line 30
    iget-object v3, p1, Lm0/i;->X:LI/c;

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    and-long/2addr v4, v0

    .line 35
    cmp-long v2, v4, v6

    .line 36
    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    invoke-virtual {v3}, LI/c;->d()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, LU0/c;

    .line 44
    .line 45
    iget-wide v4, v2, LU0/c;->a:J

    .line 46
    .line 47
    const-wide v6, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    and-long/2addr v4, v6

    .line 53
    long-to-int v2, v4

    .line 54
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    and-long v4, v0, v6

    .line 59
    .line 60
    long-to-int v4, v4

    .line 61
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    cmpg-float v2, v2, v4

    .line 66
    .line 67
    if-nez v2, :cond_0

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    new-instance p2, Lm0/h;

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-direct {p2, p1, v0, v1, v2}, Lm0/h;-><init>(Lm0/i;JLkotlin/coroutines/Continuation;)V

    .line 74
    .line 75
    .line 76
    iget-object p0, p0, Lm0/i$a$a;->b:LNj/G;

    .line 77
    .line 78
    const/4 p1, 0x3

    .line 79
    invoke-static {p0, v2, v2, p2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 80
    .line 81
    .line 82
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_1
    :goto_0
    new-instance p0, LU0/c;

    .line 86
    .line 87
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, p0, p2}, LI/c;->e(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 95
    .line 96
    if-ne p0, p1, :cond_2

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
