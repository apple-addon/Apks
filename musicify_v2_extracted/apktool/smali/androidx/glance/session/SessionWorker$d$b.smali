.class public final Landroidx/glance/session/SessionWorker$d$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/glance/session/SessionWorker$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/work/c$a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.glance.session.SessionWorker$doWork$result$1$2"
    f = "SessionWorker.kt"
    l = {
        0x85
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lj3/G;

.field public final synthetic c:Landroidx/glance/session/SessionWorker;

.field public final synthetic d:Lj3/j;


# direct methods
.method public constructor <init>(Lj3/G;Landroidx/glance/session/SessionWorker;Lj3/j;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj3/G;",
            "Landroidx/glance/session/SessionWorker;",
            "Lj3/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/glance/session/SessionWorker$d$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/glance/session/SessionWorker$d$b;->b:Lj3/G;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/glance/session/SessionWorker$d$b;->c:Landroidx/glance/session/SessionWorker;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/glance/session/SessionWorker$d$b;->d:Lj3/j;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/glance/session/SessionWorker$d$b;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/glance/session/SessionWorker$d$b;->c:Landroidx/glance/session/SessionWorker;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/glance/session/SessionWorker$d$b;->d:Lj3/j;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/glance/session/SessionWorker$d$b;->b:Lj3/G;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p1}, Landroidx/glance/session/SessionWorker$d$b;-><init>(Lj3/G;Landroidx/glance/session/SessionWorker;Lj3/j;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/glance/session/SessionWorker$d$b;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/glance/session/SessionWorker$d$b;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/glance/session/SessionWorker$d$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/glance/session/SessionWorker$d$b;->a:I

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
    iget-object p1, p0, Landroidx/glance/session/SessionWorker$d$b;->c:Landroidx/glance/session/SessionWorker;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    new-instance v7, LN5/Y;

    .line 32
    .line 33
    const/4 v1, 0x6

    .line 34
    invoke-direct {v7, p1, v1}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    iput v2, p0, Landroidx/glance/session/SessionWorker$d$b;->a:I

    .line 38
    .line 39
    iget-object v5, p0, Landroidx/glance/session/SessionWorker$d$b;->d:Lj3/j;

    .line 40
    .line 41
    iget-object v3, p0, Landroidx/glance/session/SessionWorker$d$b;->b:Lj3/G;

    .line 42
    .line 43
    iget-object v6, p1, Landroidx/glance/session/SessionWorker;->c:Lj3/F;

    .line 44
    .line 45
    move-object v8, p0

    .line 46
    invoke-static/range {v3 .. v8}, Lj3/C;->a(Lj3/G;Landroid/content/Context;Lj3/j;Lj3/F;LN5/Y;Lgi/c;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-ne p0, v0, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    :goto_0
    new-instance p0, Landroidx/work/c$a$c;

    .line 54
    .line 55
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 56
    .line 57
    .line 58
    return-object p0
.end method
