.class public final Lׅ/kw;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final B:Lׅ/jq;


# direct methods
.method public constructor <init>(Lׅ/jq;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/kw;->B:Lׅ/jq;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/kw;->B:Lׅ/jq;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/jq;->Х()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Lׅ/jq;->х(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/kw;->B:Lׅ/jq;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/jq;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
