.class public final LF/U$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF/U;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "LFj/k<",
        "-TE;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.collection.OrderedSetWrapper$iterator$1"
    f = "OrderedScatterSet.kt"
    l = {
        0x5ae
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:[Ljava/lang/Object;

.field public b:[J

.field public c:I

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LF/U;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/U<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LF/U;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/U<",
            "TE;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LF/U$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF/U$a;->f:LF/U;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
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
    new-instance v0, LF/U$a;

    .line 2
    .line 3
    iget-object p0, p0, LF/U$a;->f:LF/U;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LF/U$a;-><init>(LF/U;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LF/U$a;->e:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LFj/k;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LF/U$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LF/U$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LF/U$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LF/U$a;->d:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget v1, p0, LF/U$a;->c:I

    .line 11
    .line 12
    iget-object v3, p0, LF/U$a;->b:[J

    .line 13
    .line 14
    iget-object v4, p0, LF/U$a;->a:[Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v5, p0, LF/U$a;->e:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v5, LFj/k;

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LF/U$a;->e:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, LFj/k;

    .line 38
    .line 39
    iget-object v1, p0, LF/U$a;->f:LF/U;

    .line 40
    .line 41
    iget-object v1, v1, LF/U;->a:LF/I;

    .line 42
    .line 43
    iget-object v3, v1, LF/S;->b:[Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v4, v1, LF/S;->c:[J

    .line 46
    .line 47
    iget v1, v1, LF/S;->e:I

    .line 48
    .line 49
    move-object v5, v4

    .line 50
    move-object v4, v3

    .line 51
    move-object v3, v5

    .line 52
    move-object v5, p1

    .line 53
    :goto_0
    const p1, 0x7fffffff

    .line 54
    .line 55
    .line 56
    if-eq v1, p1, :cond_3

    .line 57
    .line 58
    aget-wide v6, v3, v1

    .line 59
    .line 60
    const/16 p1, 0x1f

    .line 61
    .line 62
    shr-long/2addr v6, p1

    .line 63
    const-wide/32 v8, 0x7fffffff

    .line 64
    .line 65
    .line 66
    and-long/2addr v6, v8

    .line 67
    long-to-int p1, v6

    .line 68
    aget-object v1, v4, v1

    .line 69
    .line 70
    iput-object v5, p0, LF/U$a;->e:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object v4, p0, LF/U$a;->a:[Ljava/lang/Object;

    .line 73
    .line 74
    iput-object v3, p0, LF/U$a;->b:[J

    .line 75
    .line 76
    iput p1, p0, LF/U$a;->c:I

    .line 77
    .line 78
    iput v2, p0, LF/U$a;->d:I

    .line 79
    .line 80
    invoke-virtual {v5, v1, p0}, LFj/k;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-ne v1, v0, :cond_2

    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_2
    move v1, p1

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method
