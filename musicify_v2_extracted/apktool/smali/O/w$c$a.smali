.class public final LO/w$c$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO/w$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LO/B0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1"
    f = "ContentInViewNode.kt"
    l = {
        0x121
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LO/B1;

.field public final synthetic d:LO/w;

.field public final synthetic e:LO/t;

.field public final synthetic f:J

.field public final synthetic g:LNj/r0;


# direct methods
.method public constructor <init>(LO/B1;LO/w;LO/t;JLNj/r0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/B1;",
            "LO/w;",
            "LO/t;",
            "J",
            "LNj/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/w$c$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/w$c$a;->c:LO/B1;

    .line 2
    .line 3
    iput-object p2, p0, LO/w$c$a;->d:LO/w;

    .line 4
    .line 5
    iput-object p3, p0, LO/w$c$a;->e:LO/t;

    .line 6
    .line 7
    iput-wide p4, p0, LO/w$c$a;->f:J

    .line 8
    .line 9
    iput-object p6, p0, LO/w$c$a;->g:LNj/r0;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, LO/w$c$a;

    .line 2
    .line 3
    iget-wide v4, p0, LO/w$c$a;->f:J

    .line 4
    .line 5
    iget-object v6, p0, LO/w$c$a;->g:LNj/r0;

    .line 6
    .line 7
    iget-object v1, p0, LO/w$c$a;->c:LO/B1;

    .line 8
    .line 9
    iget-object v2, p0, LO/w$c$a;->d:LO/w;

    .line 10
    .line 11
    iget-object v3, p0, LO/w$c$a;->e:LO/t;

    .line 12
    .line 13
    move-object v7, p2

    .line 14
    invoke-direct/range {v0 .. v7}, LO/w$c$a;-><init>(LO/B1;LO/w;LO/t;JLNj/r0;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, LO/w$c$a;->b:Ljava/lang/Object;

    .line 18
    .line 19
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO/B0;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO/w$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/w$c$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/w$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/w$c$a;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LO/w$c$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LO/B0;

    .line 28
    .line 29
    iget-object v1, p0, LO/w$c$a;->d:LO/w;

    .line 30
    .line 31
    iget-object v3, p0, LO/w$c$a;->e:LO/t;

    .line 32
    .line 33
    iget-wide v4, p0, LO/w$c$a;->f:J

    .line 34
    .line 35
    invoke-static {v1, v3, v4, v5}, LO/w;->r2(LO/w;LO/t;J)F

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    iget-object v5, p0, LO/w$c$a;->c:LO/B1;

    .line 40
    .line 41
    iput v4, v5, LO/B1;->e:F

    .line 42
    .line 43
    new-instance v4, LO/x;

    .line 44
    .line 45
    iget-object v6, p0, LO/w$c$a;->g:LNj/r0;

    .line 46
    .line 47
    invoke-direct {v4, v1, v5, v6, p1}, LO/x;-><init>(LO/w;LO/B1;LNj/r0;LO/B0;)V

    .line 48
    .line 49
    .line 50
    new-instance p1, LO/y;

    .line 51
    .line 52
    const/4 v6, 0x0

    .line 53
    invoke-direct {p1, v1, v5, v3, v6}, LO/y;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    iput v2, p0, LO/w$c$a;->a:I

    .line 57
    .line 58
    invoke-virtual {v5, v4, p1, p0}, LO/B1;->a(LO/x;LO/y;Lgi/c;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-ne p0, v0, :cond_2

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0
.end method
