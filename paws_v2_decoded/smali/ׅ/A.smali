.class public final Lׅ/A;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public A:Ljava/util/Iterator;

.field public B:Lkotlin/collections/ArrayDeque;

.field public final synthetic H:Z

.field public final synthetic K:Lokio/FileSystem;

.field public X:I

.field public synthetic x:Ljava/lang/Object;

.field public final synthetic y:Lokio/Path;


# direct methods
.method public constructor <init>(Lokio/Path;Lokio/FileSystem;ZLkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/A;->y:Lokio/Path;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/A;->K:Lokio/FileSystem;

    .line 4
    .line 5
    iput-boolean p3, p0, Lׅ/A;->H:Z

    .line 6
    .line 7
    invoke-direct {p0, p4}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4

    .line 1
    new-instance v0, Lׅ/A;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/A;->K:Lokio/FileSystem;

    .line 4
    .line 5
    iget-boolean v2, p0, Lׅ/A;->H:Z

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/A;->y:Lokio/Path;

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2, p2}, Lׅ/A;-><init>(Lokio/Path;Lokio/FileSystem;ZLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lׅ/A;->x:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/A;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lׅ/A;

    .line 10
    .line 11
    sget-object p2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lׅ/A;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/A;->x:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lkotlin/sequences/SequenceScope;

    .line 5
    .line 6
    iget v0, p0, Lׅ/A;->X:I

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/A;->K:Lokio/FileSystem;

    .line 9
    .line 10
    const/4 v8, 0x1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    if-ne v0, v8, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/A;->A:Ljava/util/Iterator;

    .line 16
    .line 17
    iget-object v3, p0, Lׅ/A;->B:Lkotlin/collections/ArrayDeque;

    .line 18
    .line 19
    invoke-static {p1}, Lkotlin/LazyKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_1
    invoke-static {p1}, Lkotlin/LazyKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, Lkotlin/collections/ArrayDeque;

    .line 35
    .line 36
    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lׅ/A;->y:Lokio/Path;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v0}, Lokio/FileSystem;->list(Lokio/Path;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v3, p1

    .line 53
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    move-object v4, p1

    .line 64
    check-cast v4, Lokio/Path;

    .line 65
    .line 66
    iput-object v1, p0, Lׅ/A;->x:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object v3, p0, Lׅ/A;->B:Lkotlin/collections/ArrayDeque;

    .line 69
    .line 70
    iput-object v0, p0, Lׅ/A;->A:Ljava/util/Iterator;

    .line 71
    .line 72
    iput v8, p0, Lׅ/A;->X:I

    .line 73
    .line 74
    iget-boolean v5, p0, Lׅ/A;->H:Z

    .line 75
    .line 76
    const/4 v6, 0x0

    .line 77
    move-object v7, p0

    .line 78
    invoke-static/range {v1 .. v7}, Lׅ/ww0;->А(Lkotlin/sequences/SequenceScope;Lokio/FileSystem;Lkotlin/collections/ArrayDeque;Lokio/Path;ZZLkotlin/coroutines/jvm/internal/BaseContinuationImpl;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    sget-object v4, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 83
    .line 84
    if-ne p1, v4, :cond_2

    .line 85
    .line 86
    return-object v4

    .line 87
    :cond_3
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p1
.end method
